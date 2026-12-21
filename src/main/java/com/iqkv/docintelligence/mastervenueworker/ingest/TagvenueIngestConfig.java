package com.iqkv.docintelligence.mastervenueworker.ingest;

import com.iqkv.docintelligence.mastervenueworker.infrastructure.config.IngestConfigurationProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.json.JsonMapper;

/**
 * Wires the {@code tagvenue} {@link VenueDataProvider} in only while its source is enabled.
 *
 * <p>{@code iqkv.ingest.source.tagvenue.enabled=false} removes the provider bean, so the slice
 * stops reading that source's record folders while the other providers keep running.
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnProperty(name = "iqkv.ingest.source.tagvenue.enabled", havingValue = "true")
class TagvenueIngestConfig {

  @Bean
  VenueDataProvider tagvenueVenueDataProvider(final IngestConfigurationProperties properties,
                                              final JsonMapper jsonMapper) {
    return new TagvenueVenueDataProvider(properties, jsonMapper);
  }
}
