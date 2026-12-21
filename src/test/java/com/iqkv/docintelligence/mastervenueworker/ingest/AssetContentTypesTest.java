package com.iqkv.docintelligence.mastervenueworker.ingest;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AssetContentTypesTest {

  @Test
  @DisplayName("maps the scraper's photo extensions to their MIME types")
  void shouldMapPhotoExtensions() {
    // Arrange, Act & Assert
    assertThat(AssetContentTypes.of("11896-the-last-talisman-venue.jpg")).isEqualTo("image/jpeg");
    assertThat(AssetContentTypes.of("gallery.jpeg")).isEqualTo("image/jpeg");
    assertThat(AssetContentTypes.of("floorplan.png")).isEqualTo("image/png");
    assertThat(AssetContentTypes.of("hero.webp")).isEqualTo("image/webp");
  }

  @Test
  @DisplayName("falls back to the extensionless MIME type for anything else")
  void shouldFallBackForUnknownExtension() {
    // Arrange, Act & Assert
    assertThat(AssetContentTypes.of("no-extension")).isEqualTo("application/octet-stream");
    assertThat(AssetContentTypes.of("document.pdf")).isEqualTo("application/octet-stream");
  }
}
