package sheduling.campain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sheduling.campain.model.Campaign_model;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface Campaign_repository  extends JpaRepository<Campaign_model,Integer> {
    List<Campaign_model> findByStartTimeBeforeAndEndTimeAfter(LocalDateTime now1, LocalDateTime now2);

    List<Campaign_model> findByEndTimeBefore(LocalDateTime now);



}
