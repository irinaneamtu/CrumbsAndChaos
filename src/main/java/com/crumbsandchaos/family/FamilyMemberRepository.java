package com.crumbsandchaos.family;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FamilyMemberRepository extends JpaRepository<FamilyMember, Long> {

    List<FamilyMember> findByUserIdOrderByMemberTypeAscNameAsc(Long userId);

    List<FamilyMember> findByUserIdAndIdIn(Long userId, Collection<Long> ids);

    Optional<FamilyMember> findByIdAndUserId(Long id, Long userId);
}
