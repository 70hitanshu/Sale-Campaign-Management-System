package sheduling.campain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sheduling.campain.controller.product;
import sheduling.campain.model.Campaign_model;
import sheduling.campain.model.PriceHistory;
import sheduling.campain.model.product_model;
import sheduling.campain.repository.Campaign_repository;
import sheduling.campain.repository.price_repository;
import sheduling.campain.repository.product_repository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class PricingService {
    private final product_repository productRepo;
    private final price_repository historyRepo;
    private final Campaign_repository campaignRepo;
    public void processCampaigns() {

        LocalDateTime now = LocalDateTime.now();

        applyActiveCampaigns(now);

        revertExpiredCampaigns(now);
    }

    private void applyActiveCampaigns(LocalDateTime now) {

        List<Campaign_model> campaigns =
                campaignRepo.findByStartTimeBeforeAndEndTimeAfter(now, now);

        if (campaigns.isEmpty()) return;

        Map<Integer, List<Campaign_model>> campaignMap =
                campaigns.stream()
                        .collect(Collectors.groupingBy(Campaign_model::getProductId));

        List<Integer> productIds = new ArrayList<>(campaignMap.keySet());
        List<product_model> products = productRepo.findAllById(productIds);

        int batchSize = 100;

        for (int i = 0; i < products.size(); i += batchSize) {

            List<product_model> batch = products.subList(
                    i,
                    Math.min(i + batchSize, products.size())
            );

            for (product_model product : batch) {
                  try {
                      double finalPrice = product.getBasePrice();
                      List<Campaign_model> productCampaigns =
                              campaignMap.get(product.getId());

                      if (productCampaigns != null) {

                          for (Campaign_model c : productCampaigns) {
                              finalPrice = finalPrice *
                                      (1 - c.getDiscountPercentage() / 100);
                          }
                          saveHistory(product.getId(),
                                  product.getCurrentPrice(),
                                  finalPrice,
                                  "CAMPAIGN_START");

                          product.setCampaignActive(true);
                          product.setCurrentPrice(finalPrice);
                      }
                  }
                  catch (Exception e){
                      System.out.println(e.getMessage());
                  }
            }
            productRepo.saveAll(batch);
        }
    }


    private void revertExpiredCampaigns(LocalDateTime now) {

        List<Campaign_model> expired =
                campaignRepo.findByEndTimeBefore(now);

        if (expired.isEmpty()) return;

        List<Integer> productIds = expired.stream()
                .map(Campaign_model::getProductId)
                .distinct()
                .toList();

        List<product_model> products = productRepo.findAllById(productIds);

        int batchSize = 100;

        for (int i = 0; i < products.size(); i += batchSize) {

            List<product_model> batch = products.subList(
                    i,
                    Math.min(i + batchSize, products.size())
            );

            for (product_model product : batch) {

                Double oldPrice = product.getCurrentPrice();

                product.setCurrentPrice(product.getBasePrice());

                product.setCampaignActive(false);

                saveHistory(product.getId(),
                        oldPrice,
                        product.getBasePrice(),
                        "CAMPAIGN_END");
            }
            productRepo.saveAll(batch);
        }
    }

    private void saveHistory(int productId, Double oldPrice, Double newPrice, String reason) {
        PriceHistory ph = new PriceHistory();
        ph.setProductId(productId);
        ph.setOldPrice(oldPrice);
        ph.setNewPrice(newPrice);
        ph.setReason(reason);
        ph.setChangedAt(LocalDateTime.now());
        historyRepo.save(ph);
    }
}
