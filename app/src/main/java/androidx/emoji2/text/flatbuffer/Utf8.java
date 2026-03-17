package androidx.emoji2.text.flatbuffer;

import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Utf8 {
    private static Utf8 ColorUtils;

    /* JADX INFO: loaded from: classes6.dex */
    static class UnpairedSurrogateException extends IllegalArgumentException {
    }

    public static Utf8 ColorUtils() {
        if (ColorUtils == null) {
            ColorUtils = new Utf8Safe();
        }
        return ColorUtils;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class DecodeUtil {
        static boolean ColorUtils(byte b) {
            return b < -16;
        }

        static boolean FlutterError(byte b) {
            return b < -32;
        }

        static boolean IsEnabledMessageCompanion(byte b) {
            return b >= 0;
        }

        DecodeUtil() {
        }

        static void ColorUtilsCompanion(byte b, char[] cArr, int i) {
            cArr[i] = (char) b;
        }

        static void IsEnabledMessageCompanion(byte b, byte b2, char[] cArr, int i) throws IllegalArgumentException {
            if (b < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            }
            if (b2 > -65) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
            cArr[i] = (char) (((b & Ascii.US) << 6) | (b2 & 63));
        }

        static void IsEnabledMessage(byte b, byte b2, byte b3, char[] cArr, int i) throws IllegalArgumentException {
            if (b2 > -65 || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || b3 > -65))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i] = (char) (((b & Ascii.SI) << 12) | ((b2 & 63) << 6) | (b3 & 63));
        }

        static void FlutterError(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws IllegalArgumentException {
            if (b2 > -65 || (((b << Ascii.FS) + (b2 + 112)) >> 30) != 0 || b3 > -65 || b4 > -65) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
            cArr[i] = (char) ((i2 >>> 10) + 55232);
            cArr[i + 1] = (char) ((i2 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + GeneratorBase.SURR2_FIRST);
        }
    }
}
