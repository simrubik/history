package com.history.service;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.history.model.TextInfoEntity;
import com.history.repository.TextInfoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerService {

  private final TextInfoRepository repository;
  private final ObjectMapper objectMapper;

  @KafkaListener(topics = "words.processed", groupId = "betvictor-consumer-group")
  public void consume(ConsumerRecord<String, String> record) {
    try {
      TextInfoEntity entity = objectMapper.readValue(record.value(), TextInfoEntity.class);
      TextInfoEntity persistedEntity = repository.save(entity);
      log.info("Persisted message consumed: " + persistedEntity);
    } catch (Exception e) {
      log.error("Kafka message couldn't be consumed: ", e);
    }
  }

}
