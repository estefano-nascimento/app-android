package androidx.media3.extractor;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.tencent.could.huiyansdk.overseas.HuiYanResultSender;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class OpusUtil {
    public static boolean FlutterError(long j, long j2) {
        return j - j2 <= 80000;
    }

    private static long IsEnabledMessage(byte b, byte b2) {
        int i;
        int i2 = b & 3;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1 && i2 != 2) {
                i = b2 & 63;
            }
        } else {
            i = 1;
        }
        int i3 = (b & 255) >> 3;
        int i4 = i3 & 3;
        return ((long) i) * ((long) (i3 >= 16 ? 2500 << i4 : i3 >= 12 ? 10000 << (i3 & 1) : i4 == 3 ? HuiYanResultSender.TIMEOUT_MS : 10000 << i4));
    }

    private OpusUtil() {
    }

    public static int IsEnabledMessageCompanion(byte[] bArr) {
        return bArr[9] & 255;
    }

    public static int ColorUtilsCompanion(ByteBuffer byteBuffer) {
        return (int) ((IsEnabledMessage(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    public static long ColorUtils(byte[] bArr) {
        return IsEnabledMessage(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    public static int FlutterError(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    public static List<byte[]> ColorUtilsCompanion(byte[] bArr) {
        long j = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * C.NANOS_PER_SECOND) / 48000;
        long j2 = 3840000000000L / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static int ColorUtils(ByteBuffer byteBuffer) {
        int i;
        if ((byteBuffer.get(5) & 2) == 0) {
            i = 0;
        } else {
            byte b = byteBuffer.get(26);
            int i2 = 28;
            int i3 = 28;
            for (int i4 = 0; i4 < b; i4++) {
                i3 += byteBuffer.get(i4 + 27);
            }
            byte b2 = byteBuffer.get(i3 + 26);
            for (int i5 = 0; i5 < b2; i5++) {
                i2 += byteBuffer.get(i3 + 27 + i5);
            }
            i = i3 + i2;
        }
        int i6 = byteBuffer.get(i + 26) + Ascii.ESC + i;
        return (int) ((IsEnabledMessage(byteBuffer.get(i6), byteBuffer.limit() - i6 > 1 ? byteBuffer.get(i6 + 1) : (byte) 0) * 48000) / 1000000);
    }
}
