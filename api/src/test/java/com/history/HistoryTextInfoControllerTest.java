package com.history;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.history.api.controller.HistoryTextInfoController;
import com.history.repository.TextInfoRepository;
import com.history.service.HistoryTextInfoService;
import com.history.service.TextInfo;
import java.util.List;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@ExtendWith(SpringExtension.class)
@WebMvcTest(HistoryTextInfoController.class)
@ContextConfiguration(classes = TestConfig.class)
class HistoryTextInfoControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private TextInfoRepository textInfoRepository;

  @MockBean
  private HistoryTextInfoService historyTextInfoService;

  @ParameterizedTest
  @ValueSource(strings = {"/api/v1/betvictor/history"})
  void getHistoryTextInfo_successful(String endpoint) throws Exception {
    TextInfo textInfo = new TextInfo("text_message", 1L, 1L, 1L);
    when(historyTextInfoService.getHistoryTextInfo()).thenReturn(List.of(textInfo));

    MvcResult result = mockMvc.perform(get(endpoint)
        .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk()).andReturn();
    String jsonResponse = result.getResponse().getContentAsString();
    assertEquals(jsonResponse,
        "{\"elements\":[{\"freq_word\":\"text_message\",\"avg_paragraph_size\":1,\"avg_paragraph_processing_time\":1,\"total_processing_time\":1}]}");

    verify(historyTextInfoService, times(1)).getHistoryTextInfo();
  }
}
