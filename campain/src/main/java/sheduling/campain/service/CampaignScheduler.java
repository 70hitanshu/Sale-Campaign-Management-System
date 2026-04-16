package sheduling.campain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import sheduling.campain.model.Campaign_model;
import sheduling.campain.model.product_model;
import sheduling.campain.repository.Campaign_repository;
import sheduling.campain.repository.product_repository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@EnableScheduling
public class CampaignScheduler {
    private final Campaign_repository campaignRepo;
    private final PricingService pricingService;
     @Autowired
     product_repository productRepo;

    @Scheduled(fixedRate = 6000)
            public void run() {
        pricingService.processCampaigns();
    }
}
