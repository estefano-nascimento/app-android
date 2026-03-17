package org.slf4j;

import java.io.Closeable;
import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticMDCBinder;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes11.dex */
public class MDC {
    static MDCAdapter IsEnabledMessage;

    public static class MDCCloseable implements Closeable {
        private final String IsEnabledMessageCompanion;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            MDC.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        }
    }

    private MDC() {
    }

    private static MDCAdapter FlutterError() throws NoClassDefFoundError {
        try {
            StaticMDCBinder.ColorUtilsCompanion();
            return StaticMDCBinder.ColorUtils();
        } catch (NoSuchMethodError unused) {
            StaticMDCBinder staticMDCBinder = StaticMDCBinder.IsEnabledMessageCompanion;
            return StaticMDCBinder.ColorUtils();
        }
    }

    static {
        try {
            IsEnabledMessage = FlutterError();
        } catch (Exception e) {
            Util.FlutterError("MDC binding unsuccessful.", e);
        } catch (NoClassDefFoundError e2) {
            IsEnabledMessage = new NOPMDCAdapter();
            String message = e2.getMessage();
            if (message != null && message.contains("StaticMDCBinder")) {
                Util.ColorUtilsCompanion("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
                Util.ColorUtilsCompanion("Defaulting to no-operation MDCAdapter implementation.");
                Util.ColorUtilsCompanion("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
                return;
            }
            throw e2;
        }
    }

    public static void IsEnabledMessageCompanion(String str) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        MDCAdapter mDCAdapter = IsEnabledMessage;
        if (mDCAdapter == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        mDCAdapter.ColorUtilsCompanion(str);
    }
}
