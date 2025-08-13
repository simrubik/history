package com.history.api.controller;

import com.history.api.dto.HistoryTextInfoResponseDto;
import com.history.api.dto.ListHistoryTextInfoResponseDto;
import com.history.service.TextInfo;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class HistoryTextInfoMapper {

  public HistoryTextInfoResponseDto toHistoryTextInfoResponseDto(TextInfo textInfo) {
    return new HistoryTextInfoResponseDto()
        .freqWord(textInfo.getFrequentWord())
        .avgParagraphSize(textInfo.getAvgParagraphSize())
        .avgParagraphProcessingTime(textInfo.getAvgParagraphProcessingTime())
        .totalProcessingTime(textInfo.getTotalProcessingTime());
  }

  public ListHistoryTextInfoResponseDto toListHistoryTextInfoResponseDto(List<TextInfo> textInfo) {
    return new ListHistoryTextInfoResponseDto()
        .elements(textInfo.stream().map(this::toHistoryTextInfoResponseDto).toList());
  }
}
