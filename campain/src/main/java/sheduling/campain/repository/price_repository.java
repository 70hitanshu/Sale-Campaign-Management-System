package sheduling.campain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sheduling.campain.model.PriceHistory;

@Repository
public interface price_repository extends  JpaRepository<PriceHistory,Integer> {
}
