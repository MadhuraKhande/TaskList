package com.Madhu.multiple.db.postgres.repository;

import com.Madhu.multiple.db.postgres.entity.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollegeRepo extends JpaRepository<College,Long> {


}
