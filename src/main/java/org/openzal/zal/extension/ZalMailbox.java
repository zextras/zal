package org.openzal.zal.extension;

import com.zextras.mailbox.Mailbox;
import com.zextras.mailbox.server.MailboxServerHooks;
import com.zimbra.common.util.ZimbraLog;
import java.lang.ref.WeakReference;
import org.openzal.zal.ZalVersion;

public class ZalMailbox implements MailboxServerHooks {

  private final ZalExtension extension;

  public ZalMailbox(ZalExtension extension) {
    this.extension = extension;
  }

  public static void run(String[] args, ZalExtension extension) throws Exception {
    Mailbox.run(args, new ZalMailbox(extension));
  }

  @Override
  public void beforeServing() {
    ZimbraLog.extensions.info("Starting ZAL " + ZalVersion.current + " extension " + extension.getName());
    extension.startup(new StubZalExtensionController(), new WeakReference<>(null));
  }

  @Override
  public void beforeShutdown() {
    ZimbraLog.extensions.info("Stopping ZAL extension " + extension.getName());
    extension.shutdown();
  }
}
