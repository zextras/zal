package org.openzal.zal.extension;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.ref.WeakReference;
import org.junit.jupiter.api.Test;

class ZalMailboxTest {

  @Test
  void beforeServing_StartsExtension() {
    RecordingExtension extension = new RecordingExtension();

    new ZalMailbox(extension).beforeServing();

    assertEquals(1, extension.startups);
    assertEquals(0, extension.shutdowns);
  }

  @Test
  void beforeShutdown_StopsExtension() {
    RecordingExtension extension = new RecordingExtension();
    ZalMailbox zalMailbox = new ZalMailbox(extension);
    zalMailbox.beforeServing();

    zalMailbox.beforeShutdown();

    assertEquals(1, extension.shutdowns);
  }

  private static class RecordingExtension implements ZalExtension {

    private int startups;
    private int shutdowns;

    @Override
    public String getBuildId() {
      return "test";
    }

    @Override
    public String getName() {
      return "recording";
    }

    @Override
    public void startup(ZalExtensionController extensionController,
        WeakReference<ClassLoader> previousExtension) {
      startups++;
    }

    @Override
    public void shutdown() {
      shutdowns++;
    }
  }
}
