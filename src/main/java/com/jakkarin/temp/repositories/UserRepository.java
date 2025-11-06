package com.jakkarin.temp.repositories;


import java.util.Optional; // ห่อหุ้ม
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jakkarin.temp.models.UserModel;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Long> {
     // @Query("SELECT u FROM UserModel u WHERE u.email = :email")
     Optional<UserModel> findByEmail(@Param("email") String email);
}
