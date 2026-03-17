package androidx.media3.common.util;

import android.media.MediaFormat;
import androidx.media3.common.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaFormatUtil {
    public static void IsEnabledMessage(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i = 0; i < list.size(); i++) {
            StringBuilder sb = new StringBuilder("csd-");
            sb.append(i);
            mediaFormat.setByteBuffer(sb.toString(), ByteBuffer.wrap(list.get(i)));
        }
    }

    public static void FlutterError(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static void IsEnabledMessageCompanion(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    public static void FlutterError(MediaFormat mediaFormat, ColorInfo colorInfo) {
        if (colorInfo != null) {
            int i = colorInfo.WakelockPlusApiCodec;
            if (i != -1) {
                mediaFormat.setInteger("color-transfer", i);
            }
            int i2 = colorInfo.WakelockPlusApiCompanioncodec2;
            if (i2 != -1) {
                mediaFormat.setInteger("color-standard", i2);
            }
            int i3 = colorInfo.ToggleMessageCompanion;
            if (i3 != -1) {
                mediaFormat.setInteger("color-range", i3);
            }
            byte[] bArr = colorInfo.ArtificialStackFrames;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
    }

    public static byte[] IsEnabledMessage(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    private MediaFormatUtil() {
    }

    public static ColorInfo IsEnabledMessageCompanion(MediaFormat mediaFormat) {
        byte[] bArr;
        if (Util.ToggleMessage < 24) {
            return null;
        }
        int integer = mediaFormat.containsKey("color-standard") ? mediaFormat.getInteger("color-standard") : -1;
        int integer2 = mediaFormat.containsKey("color-range") ? mediaFormat.getInteger("color-range") : -1;
        int integer3 = mediaFormat.containsKey("color-transfer") ? mediaFormat.getInteger("color-transfer") : -1;
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        if (byteBuffer != null) {
            bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
        } else {
            bArr = null;
        }
        if (integer != 2 && integer != 1 && integer != 6 && integer != -1) {
            integer = -1;
        }
        if (integer2 != 2 && integer2 != 1 && integer2 != -1) {
            integer2 = -1;
        }
        if (integer3 != 1 && integer3 != 3 && integer3 != 6 && integer3 != 7 && integer3 != -1) {
            integer3 = -1;
        }
        if (integer == -1 && integer2 == -1 && integer3 == -1 && bArr == null) {
            return null;
        }
        ColorInfo.Builder builder = new ColorInfo.Builder();
        builder.ColorUtilsCompanion = integer;
        builder.FlutterError = integer2;
        builder.IsEnabledMessage = integer3;
        builder.IsEnabledMessageCompanion = bArr;
        return builder.IsEnabledMessageCompanion();
    }
}
