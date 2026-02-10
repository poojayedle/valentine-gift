package com.valentine.gift.repo;

import com.valentine.gift.entity.LoveLink;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoveLinkRepository extends JpaRepository<LoveLink, String> {
}
