package sheduling.campain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sheduling.campain.model.Campaign_model;
import sheduling.campain.repository.Campaign_repository;

import java.time.LocalDate;

@Service
public class Campaign_service {
    @Autowired
    Campaign_repository CRepository;

    public void save(Campaign_model model) {
        CRepository.save(model);
    }
}
