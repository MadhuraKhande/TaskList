package com.Madhu.multiple.db.mysql.repository;

import com.Madhu.multiple.db.mysql.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Long>{

}
