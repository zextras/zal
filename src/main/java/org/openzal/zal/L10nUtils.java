package org.openzal.zal;

import com.zimbra.common.util.L10nUtil;
import java.util.Locale;

public class L10nUtils {

  public static String getMessage(String key, Locale lc, Object... args) {
    return L10nUtil.getMessage(key, lc, args);
  }

  /**
   * Class loader that serves the files of the localized messages directory
   * ({@code LC.localized_msgs_directory}, by default /opt/zextras/conf/msgs).
   */
  public static ClassLoader getMsgClassLoader() {
    return L10nUtil.getMsgClassLoader();
  }

}
