package com.stefano.order_management_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stefano.order_management_api.model.entity.RefreshToken;
import com.stefano.order_management_api.model.entity.User;

public interface  RefreshTokenRepository extends JpaRepository<RefreshToken,Long>{
    Optional<RefreshToken> findByToken(String token);
    void deleteByUser(User user);

}
