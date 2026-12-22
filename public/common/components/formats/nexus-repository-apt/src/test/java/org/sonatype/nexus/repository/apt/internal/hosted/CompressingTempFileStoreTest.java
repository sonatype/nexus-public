/*
 * Sonatype Nexus (TM) Open Source Version
 * Copyright (c) 2008-present Sonatype, Inc.
 * All rights reserved. Includes the third-party code listed at http://links.sonatype.com/products/nexus/oss/attributions.
 *
 * This program and the accompanying materials are made available under the terms of the Eclipse Public License Version 1.0,
 * which accompanies this distribution and is available at http://www.eclipse.org/legal/epl-v10.html.
 *
 * Sonatype Nexus (TM) Professional Version is available from Sonatype, Inc. "Sonatype" and "Sonatype Nexus" are trademarks
 * of Sonatype, Inc. Apache Maven is a trademark of the Apache Software Foundation. M2eclipse is a trademark of the
 * Eclipse Foundation. All other trademarks are the property of their respective owners.
 */
package org.sonatype.nexus.repository.apt.internal.hosted;

import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.nio.file.NoSuchFileException;

import org.sonatype.nexus.repository.apt.internal.hosted.CompressingTempFileStore.FileMetadata;

import org.junit.Test;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertThrows;

/**
 * Test for {@link CompressingTempFileStore}.
 */
public class CompressingTempFileStoreTest
{
  @Test
  public void testClose_DeletesAllTempFiles() throws IOException {
    FileMetadata metadata;
    try (CompressingTempFileStore underTest = new CompressingTempFileStore()) {
      try (Writer writer = underTest.openOutput("amd64")) {
        writer.write("Package: demo");
      }
      metadata = underTest.getFiles().get("amd64");
      try (InputStream plain = metadata.plainSupplier().get()) {
        assertThat(new String(plain.readAllBytes(), UTF_8), is("Package: demo"));
      }
    }

    assertThrows(NoSuchFileException.class, () -> metadata.gzSupplier().get());
    assertThrows(NoSuchFileException.class, () -> metadata.bzSupplier().get());
    assertThrows(NoSuchFileException.class, () -> metadata.plainSupplier().get());
  }
}
