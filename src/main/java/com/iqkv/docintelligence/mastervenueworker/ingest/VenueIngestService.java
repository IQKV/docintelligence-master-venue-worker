package com.iqkv.docintelligence.mastervenueworker.ingest;

/**
 * The single entry point into the venue ingest slice, driven by the scheduled poller.
 *
 * <p>One call discovers every record folder ready in the ingest tree, upserts each one into the
 * master catalog, and removes the record once its venue, external identity and assets are all
 * written. A record that fails is left on disk and counted in {@link IngestRunSummary#failed()},
 * so the next cycle retries it.
 */
public interface VenueIngestService {

  /**
   * Ingests every record folder currently ready in the ingest tree.
   *
   * <p>Runs single-threaded and returns only when every discovered record has been ingested or
   * recorded as failed.
   *
   * @return the counts of the cycle; never {@code null}
   */
  IngestRunSummary ingestPending();
}
