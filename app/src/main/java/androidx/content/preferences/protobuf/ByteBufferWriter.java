package androidx.content.preferences.protobuf;

import com.appsflyer.AppsFlyerProperties;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes6.dex */
final class ByteBufferWriter {
    private static final Class<?> ColorUtils;
    private static final ThreadLocal<SoftReference<byte[]>> ColorUtilsCompanion = new ThreadLocal<>();
    private static final long IsEnabledMessage;

    private ByteBufferWriter() {
    }

    static {
        Class<?> clsIsEnabledMessage = IsEnabledMessage("java.io.FileOutputStream");
        ColorUtils = clsIsEnabledMessage;
        IsEnabledMessage = ColorUtilsCompanion(clsIsEnabledMessage);
    }

    private static Class<?> IsEnabledMessage(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private static long ColorUtilsCompanion(Class<?> cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (UnsafeUtil.ColorUtilsCompanion()) {
                return UnsafeUtil.IsEnabledMessage(cls.getDeclaredField(AppsFlyerProperties.CHANNEL));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }
}
