package com.valentine.gift.service.serviceImpl;

import com.valentine.gift.entity.LoveLink;
import com.valentine.gift.repo.LoveLinkRepository;
import com.valentine.gift.service.LoveLinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class LoveLinkServiceImpl implements LoveLinkService {
    @Autowired
    private LoveLinkRepository repo;

    @Override
    public LoveLink createLink(String name) {
        LoveLink link = new LoveLink();
        link.setToken(UUID.randomUUID().toString());
        link.setName(name);
        link.setUsed(false);
        return repo.save(link);
    }

    @Override
    public LoveLink validateLink(String token) {
        LoveLink link = repo.findById(token).orElseThrow();
        if (link.isUsed()) {
            throw new RuntimeException("Link already used");
        }
        link.setUsed(true);
        return repo.save(link);
    }
}
