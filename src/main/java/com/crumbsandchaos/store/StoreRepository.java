package com.crumbsandchaos.store;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<Store, Long> {

    List<Store> findByUserIdOrderByNameAsc(Long userId);

    List<Store> findByUserIdAndIdIn(Long userId, Collection<Long> ids);

    Optional<Store> findByIdAndUserId(Long id, Long userId);

    boolean existsByUserIdAndNameIgnoreCase(Long userId, String name);
}
