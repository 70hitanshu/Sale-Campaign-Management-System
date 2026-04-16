package sheduling.campain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sheduling.campain.model.product_model;
import sheduling.campain.repository.product_repository;

import java.util.List;
@Service
public class product_service {

    @Autowired
    product_repository PRepository;

    public void save(List<product_model> model) {
        PRepository.saveAll(model);
    }

    public void saveAll(List<product_model> model) {
        PRepository.saveAll(model);
    }
}
