package sheduling.campain.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sheduling.campain.model.product_model;

@Repository
public interface product_repository extends JpaRepository<product_model,Integer> {
   // @Modifying
    //@Transactional
    //@Query("UPDATE product P SET P.currentPrice=:currentPrice1 WHERE P.id=:id1")
    //void updatePrice(@Param("currentPrice1") Double currentPrice1,@Param("id1") int id1);
}
