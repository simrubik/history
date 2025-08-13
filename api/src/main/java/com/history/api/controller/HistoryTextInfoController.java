package com.history.api.controller;

import com.history.api.dto.ListHistoryTextInfoResponseDto;
import com.history.service.HistoryTextInfoService;
import com.history.service.TextInfo;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/betvictor")
@RequiredArgsConstructor
@Service
public class HistoryTextInfoController implements HistoryApi {

  private final HistoryTextInfoService historyTextInfoService;
  private final HistoryTextInfoMapper historyTextInfoMapper;

  @Override
  public ResponseEntity<ListHistoryTextInfoResponseDto> getHistoryTextInfo() throws Exception {
    List<TextInfo> historyTextInfo = historyTextInfoService.getHistoryTextInfo();
    ListHistoryTextInfoResponseDto responseDto = historyTextInfoMapper
        .toListHistoryTextInfoResponseDto(historyTextInfo);
    return ResponseEntity.ok(responseDto);
  }

}
