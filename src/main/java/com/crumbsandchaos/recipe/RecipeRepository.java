package com.crumbsandchaos.recipe;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    List<Recipe> findByUserIdOrderByCategoryAscNameAsc(Long userId);

    Optional<Recipe> findByIdAndUserId(Long id, Long userId);

    @Query("""
            select r from Recipe r
            where r.userId = :userId
              and (:category is null or r.category = :category)
              and (:q is null or lower(r.name) like lower(concat('%', :q, '%')))
            order by r.name""")
    List<Recipe> search(@Param("userId") Long userId, @Param("category") RecipeCategory category,
                        @Param("q") String q);
}
