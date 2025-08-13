package com.history.repository;

import com.history.model.TextInfoEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TextInfoRepository extends JpaRepository<TextInfoEntity, Long> {

  @Query(value = "SELECT tie FROM TextInfoEntity tie ORDER BY tie.id DESC LIMIT :limit")
  public List<TextInfoEntity> findTopTextInfo(@Param("limit") Integer limit);

}
