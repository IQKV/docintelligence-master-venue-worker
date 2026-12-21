package com.iqkv.docintelligence.mastervenueworker.ingest;

/**
 * The outcome of one ingest cycle — what the poller found in the ingest tree and what it managed
 * to write into the master catalog.
 *
 * @param discovered record folders found ready for ingestion
 * @param ingested   records upserted into the master catalog and removed from the ingest tree
 * @param failed     records left on disk for the next cycle: unreadable documents and records
 *                   whose ingestion threw
 */
public record IngestRunSummary(int discovered, int ingested, int failed) {
}
