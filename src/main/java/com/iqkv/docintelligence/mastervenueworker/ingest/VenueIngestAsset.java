package com.iqkv.docintelligence.mastervenueworker.ingest;

import java.nio.file.Path;

/**
 * One photo file of an ingest record — a file under the record's {@code assets/} folder that
 * becomes a {@code public.master_venue_asset} row of type {@code PHOTO}.
 *
 * @param fileName     the file name the scrape document names it by, e.g.
 *                     {@code 11896-the-last-talisman-venue.jpg}
 * @param file         absolute path of the downloaded file on the mounted data volume
 * @param sourceUrl    the provider URL the file was downloaded from; nullable when the scrape
 *                     document cited none
 * @param displayOrder zero-based position in the venue gallery, which is the render order
 */
public record VenueIngestAsset(String fileName, Path file, String sourceUrl, int displayOrder) {
}
