package com.iqkv.docintelligence.mastervenueworker.ingest;

import java.nio.file.Path;

/**
 * An opaque handle to one record folder the ingest tree holds — the unit a single ingest cycle
 * reads and, once ingested, removes.
 *
 * @param directory absolute path of the record folder, e.g. {@code /data/mc-ingest/tagvenue-11896}
 */
public record VenueRecordRef(Path directory) {
}
