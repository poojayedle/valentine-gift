package com.valentine.gift.service;

import com.valentine.gift.entity.LoveLink;

public interface LoveLinkService {
    LoveLink createLink(String name);
    LoveLink validateLink(String token);
}
