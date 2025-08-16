package com.SmartCity.Complaint.repository;

import com.SmartCity.Complaint.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint,Long> {
    List<Complaint> findByDeptId(long deptId);
    List<Complaint> findByComplainantId(long complainantId);
}
