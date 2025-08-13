package com.history.service;

import com.history.model.TextInfoEntity;
import org.springframework.stereotype.Component;

@Component
public class TextInfoMapper {

  public TextInfo fromTextInfoEntity(TextInfoEntity entity) {
    return TextInfo.builder()
        .frequentWord(entity.getFrequentWord())
        .avgParagraphSize(entity.getAvgParagraphSize())
        .avgParagraphProcessingTime(entity.getAvgParagraphProcessingTime())
        .totalProcessingTime(entity.getTotalProcessingTime())
        .build();
  }
}
