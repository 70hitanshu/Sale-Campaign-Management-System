package sheduling.campain.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import sheduling.campain.model.Campaign_model;
import sheduling.campain.model.product_model;
import sheduling.campain.repository.product_repository;
import sheduling.campain.service.Campaign_service;
import sheduling.campain.service.product_service;

import java.util.List;

@RestController
@RequestMapping("/product")
public class product {
    private  product_repository repo;
    public product(product_repository repo) {
        this.repo = repo;
    }

    @Autowired
    product_service Pservice;

    @Autowired
    Campaign_service CService;

    @PostMapping("/add")
    public void save(@RequestBody List<product_model> model){
        Pservice.save(model);
    }

    @PostMapping("/saveAll")
    public void saveAll(@RequestBody List<product_model> model){
        Pservice.saveAll(model);
    }

    @PostMapping("/addcampaign")
    public void savecampaign(@RequestBody Campaign_model model){
        CService.save(model);
    }

    @GetMapping("/AllProduct")
    public Page<product_model> getProducts(
            @RequestParam int page,
            @RequestParam int size) {
        Pageable pageable = PageRequest.of(page, size);

        return repo.findAll(pageable);
    }
}
