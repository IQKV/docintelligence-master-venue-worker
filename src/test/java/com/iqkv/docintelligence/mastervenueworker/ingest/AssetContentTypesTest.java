/*
 * Copyright 2026 iQKV Foundation Team.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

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
