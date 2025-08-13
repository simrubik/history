package com.history.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

import com.history.exception.HistoryException;
import com.history.model.TextInfoEntity;
import com.history.repository.TextInfoRepository;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@Import({TextInfoMapper.class, HistoryTextInfoServiceImpl.class})
public class HistoryTextInfoServiceTest {

  @MockBean
  private TextInfoRepository repository;

  @Autowired
  private HistoryTextInfoServiceImpl service;


  @Test
  void getHistoryTextInfo_successfully() {
    TextInfoEntity entity = new TextInfoEntity(1L, "test-message", 1L, 1L, 1L);
    TextInfo textInfo = new TextInfo("test-message", 1L, 1L, 1L);
    when(repository.findTopTextInfo(anyInt())).thenReturn(List.of(entity));

    List<TextInfo> response = service.getHistoryTextInfo();

    Assertions.assertNotNull(response);
    assertEquals("test-message", response.get(0).getFrequentWord());
    assertEquals(1L, response.get(0).getAvgParagraphSize());
    assertEquals(1L, response.get(0).getAvgParagraphProcessingTime());
    assertEquals(1L, response.get(0).getTotalProcessingTime());
  }

  @Test
  void getHistoryTextInfo_exception() {
    when(repository.findTopTextInfo(anyInt())).thenThrow(new RuntimeException(""));

    var exception = assertThrows(HistoryException.class,
        () -> service.getHistoryTextInfo());

    assertThat(exception.getMessage()).isEqualTo("Error when getting history text info");
    assertThat(exception.getErrorCode()).isEqualTo("H1011");
  }
}
