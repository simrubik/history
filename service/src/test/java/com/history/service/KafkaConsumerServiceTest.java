package com.history.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.history.model.TextInfoEntity;
import com.history.repository.TextInfoRepository;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class KafkaConsumerServiceTest {

  @Mock
  private TextInfoRepository repository;

  @Mock
  private ObjectMapper objectMapper;

  @InjectMocks
  private KafkaConsumerService consumerService;

  @Test
  void consumeTest() throws JsonProcessingException {
    ConsumerRecord<String, String> record = new ConsumerRecord<>("words.processed", 0, 1, null,
        "{\"frequentWord\":\"a\",\"avgParagraphSize\":433,\"avgParagraphProcessingTime\":519,\"totalProcessingTime\":2602}");
    TextInfoEntity entity = new TextInfoEntity(1L, "test-message", 1L, 1L, 1L);
    when(repository.save(any())).thenReturn(entity);
    when(objectMapper.readValue(record.value(), TextInfoEntity.class)).thenReturn(entity);

    consumerService.consume(record);

    verify(repository, times(1)).save(entity);
  }
}
