package com.crumbsandchaos.shopping;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShoppingListRepository extends JpaRepository<ShoppingList, Long> {

    /** Newest first. */
    List<ShoppingList> findByUserIdOrderByCreatedAtDescIdDesc(Long userId);

    Optional<ShoppingList> findByIdAndUserId(Long id, Long userId);
}
