package com.example.onlineshopping.repository;

import com.example.onlineshopping.entity.WebUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WebUserRepository extends JpaRepository<WebUserEntity, String> {
}