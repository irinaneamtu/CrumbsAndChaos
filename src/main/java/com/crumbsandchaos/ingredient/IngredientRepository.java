package com.crumbsandchaos.ingredient;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {

    List<Ingredient> findByUserIdOrderByNameAsc(Long userId);

    List<Ingredient> findByUserIdAndIdIn(Long userId, Collection<Long> ids);

    Optional<Ingredient> findByIdAndUserId(Long id, Long userId);

    @Query("""
            select i from Ingredient i
            where i.userId = :userId
              and (:category is null or i.category = :category)
              and (:q is null or lower(i.name) like lower(concat('%', :q, '%'))
                              or lower(i.brand) like lower(concat('%', :q, '%')))
            order by i.name""")
    List<Ingredient> search(@Param("userId") Long userId, @Param("category") IngredientCategory category,
                            @Param("q") String q);

    @Query("select count(ri) > 0 from RecipeIngredient ri where ri.ingredient.id = :ingredientId")
    boolean isUsedInRecipes(@Param("ingredientId") Long ingredientId);
}
