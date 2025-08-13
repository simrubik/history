package com.history.service;

import com.history.exception.HistoryException;
import com.history.model.TextInfoEntity;
import com.history.repository.TextInfoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HistoryTextInfoServiceImpl implements HistoryTextInfoService {

  private static final Integer TEN = 10;
  private static final String HISTORY_ERROR_CODE = "H1011";

  private final TextInfoRepository repository;
  private final TextInfoMapper mapper;

  @Override
  public List<TextInfo> getHistoryTextInfo() {
    try {
      List<TextInfoEntity> topTextInfo = repository.findTopTextInfo(TEN);
      return topTextInfo.stream().map(mapper::fromTextInfoEntity).toList();
    } catch (Exception e) {
      throw new HistoryException("Error when getting history text info", e, HISTORY_ERROR_CODE);
    }
  }
}
