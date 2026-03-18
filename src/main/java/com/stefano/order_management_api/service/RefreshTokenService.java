package com.stefano.order_management_api.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.stefano.order_management_api.model.entity.RefreshToken;
import com.stefano.order_management_api.model.entity.User;
import com.stefano.order_management_api.repository.RefreshTokenRepository;

@Service
public class RefreshTokenService {
    private final RefreshTokenRepository repository;

    public RefreshTokenService (RefreshTokenRepository repository) {
        this.repository = repository;
    }

    public RefreshToken createRefrehToken (User user){
        repository.deleteByUser(user);

        RefreshToken token = new RefreshToken();
        token.setUser(user);
        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(LocalDateTime.now().plusDays(7));

        return repository.save(token);
    }

    public RefreshToken verify(String token){
        RefreshToken refreshToken = repository.findByToken(token)
        .orElseThrow(() -> new RuntimeException("Invalid Refresh Token"));

        if(refreshToken.getExpiryDate().isAfter(LocalDateTime.now())){
            repository.delete(refreshToken);
            throw new RuntimeException("Refresh Token expired");
        }
        return refreshToken;
    }

    public User getUserFromToken(String token){
        return repository.findByToken(token).map(RefreshToken::getUser).orElseThrow();
    }

    public void deleteByUser(User user){
        repository.deleteByUser(user);
    }

}
