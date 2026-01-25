package com.example.LeetcodeCRUD.repository;

import com.example.LeetcodeCRUD.entity.UserDB;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDBRepository extends JpaRepository<UserDB,Long> {

        UserDB findByUsername(String username);
}
