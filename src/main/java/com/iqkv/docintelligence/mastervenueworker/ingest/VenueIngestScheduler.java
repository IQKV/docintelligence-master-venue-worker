package com.iqkv.docintelligence.mastervenueworker.ingest;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Polls the ingest tree on a fixed delay, driving {@link VenueIngestService#ingestPending()},
 * then tops up embeddings for rows that are still missing one via
 * {@link VenueEmbeddingService#backfill()}.
 *
 * <p>The delay is {@code iqkv.ingest.poll-interval} and is a fix delay, so a cycle starts that
 * long after the previous one finished rather than on a fixed wall clock cadence — a slow cycle
 * never overlaps the next one.
 */
@Component
public class VenueIngestScheduler {

  private final VenueIngestService venueIngestService;

  private final VenueEmbeddingService venueEmbeddingService;

  public VenueIngestScheduler(final VenueIngestService venueIngestService,
                              final VenueEmbeddingService venueEmbeddingService) {
    this.venueIngestService = venueIngestService;
    this.venueEmbeddingService = venueEmbeddingService;
  }

  @Scheduled(fixedDelayString = "${iqkv.ingest.poll-interval}")
  void poll() {
    this.venueIngestService.ingestPending();
    this.venueEmbeddingService.backfill();
  }
}
