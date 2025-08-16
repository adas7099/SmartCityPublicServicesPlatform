package com.SmartCity.UtilityBilling.Repository;

import com.SmartCity.UtilityBilling.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface BillRepository extends JpaRepository<Bill,Long> {
    List<Bill> findByCitizenId(long citizenId);
}
