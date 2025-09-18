package com.example.usermanagementapp.repository;
import com.example.usermanagementapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{ 
    User findByEmail(String email); // ఈ కొత్త మెథడ్‌ను యాడ్ చెయ్యి

}
