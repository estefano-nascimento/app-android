package androidx.media3.common.util;

import android.util.Pair;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public final class CodecSpecificDataUtil {
    private static final byte[] FlutterError = {0, 0, 0, 1};
    private static final String[] IsEnabledMessageCompanion = {"", "A", "B", CoreConstants.Wrapper.Type.CORDOVA};

    public static Pair<Integer, Integer> ColorUtils(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        Assertions.ColorUtilsCompanion(9 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = 9;
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        int i2 = bArr2[i] & 255;
        Assertions.ColorUtilsCompanion(20 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = 20;
        return Pair.create(Integer.valueOf(parsableByteArray._BOUNDARY()), Integer.valueOf(i2));
    }

    public static List<byte[]> FlutterError(boolean z) {
        return Collections.singletonList(z ? new byte[]{1} : new byte[]{0});
    }

    public static boolean ColorUtils(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    public static Pair<Integer, Integer> FlutterError(byte[] bArr) {
        boolean z;
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i2 + 3;
            boolean z2 = true;
            if (i3 >= bArr.length) {
                z = false;
                break;
            }
            if (parsableByteArray.CoroutineDebuggingKt() == 1 && (bArr[i3] & 240) == 32) {
                z = true;
                break;
            }
            int i4 = parsableByteArray.ColorUtils - 2;
            if (i4 < 0 || i4 > parsableByteArray.ColorUtilsCompanion) {
                z2 = false;
            }
            Assertions.ColorUtilsCompanion(z2);
            parsableByteArray.ColorUtils = i4;
            i2++;
        }
        Assertions.FlutterError(z, "Invalid input: VOL not found.");
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        parsableBitArray.ColorUtils((i2 + 4) * 8);
        parsableBitArray.ColorUtils(1);
        parsableBitArray.ColorUtils(8);
        if (parsableBitArray.ColorUtilsCompanion()) {
            parsableBitArray.ColorUtils(4);
            parsableBitArray.ColorUtils(3);
        }
        if (parsableBitArray.IsEnabledMessage(4) == 15) {
            parsableBitArray.ColorUtils(8);
            parsableBitArray.ColorUtils(8);
        }
        if (parsableBitArray.ColorUtilsCompanion()) {
            parsableBitArray.ColorUtils(2);
            parsableBitArray.ColorUtils(1);
            if (parsableBitArray.ColorUtilsCompanion()) {
                parsableBitArray.ColorUtils(79);
            }
        }
        Assertions.FlutterError(parsableBitArray.IsEnabledMessage(2) == 0, "Only supports rectangular video object layer shape.");
        Assertions.ColorUtilsCompanion(parsableBitArray.ColorUtilsCompanion());
        int iIsEnabledMessage = parsableBitArray.IsEnabledMessage(16);
        Assertions.ColorUtilsCompanion(parsableBitArray.ColorUtilsCompanion());
        if (parsableBitArray.ColorUtilsCompanion()) {
            Assertions.ColorUtilsCompanion(iIsEnabledMessage > 0);
            for (int i5 = iIsEnabledMessage - 1; i5 > 0; i5 >>= 1) {
                i++;
            }
            parsableBitArray.ColorUtils(i);
        }
        Assertions.ColorUtilsCompanion(parsableBitArray.ColorUtilsCompanion());
        int iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(13);
        Assertions.ColorUtilsCompanion(parsableBitArray.ColorUtilsCompanion());
        int iIsEnabledMessage3 = parsableBitArray.IsEnabledMessage(13);
        Assertions.ColorUtilsCompanion(parsableBitArray.ColorUtilsCompanion());
        parsableBitArray.ColorUtils(1);
        return Pair.create(Integer.valueOf(iIsEnabledMessage2), Integer.valueOf(iIsEnabledMessage3));
    }

    public static String ColorUtils(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static String IsEnabledMessage(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        Object[] objArr = new Object[5];
        objArr[0] = IsEnabledMessageCompanion[i];
        objArr[1] = Integer.valueOf(i2);
        objArr[2] = Integer.valueOf(i3);
        objArr[3] = Character.valueOf(z ? 'H' : Matrix.MATRIX_TYPE_RANDOM_LT);
        objArr[4] = Integer.valueOf(i4);
        StringBuilder sb = new StringBuilder(Util.IsEnabledMessage("hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i5 = 0; i5 < length; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    public static byte[] ColorUtils(byte[] bArr, int i, int i2) {
        byte[] bArr2 = FlutterError;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, bArr2.length, i2);
        return bArr3;
    }

    public static byte[][] ColorUtilsCompanion(byte[] bArr) {
        if (!FlutterError(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            arrayList.add(Integer.valueOf(length));
            byte[] bArr2 = FlutterError;
            length += bArr2.length;
            int length2 = bArr.length;
            int length3 = bArr2.length;
            while (true) {
                if (length > length2 - length3) {
                    length = -1;
                    break;
                }
                if (FlutterError(bArr, length)) {
                    break;
                }
                length++;
            }
        } while (length != -1);
        byte[][] bArr3 = new byte[arrayList.size()][];
        int i = 0;
        while (i < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i)).intValue();
            int iIntValue2 = (i < arrayList.size() + (-1) ? ((Integer) arrayList.get(i + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr4 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr4, 0, iIntValue2);
            bArr3[i] = bArr4;
            i++;
        }
        return bArr3;
    }

    private static boolean FlutterError(byte[] bArr, int i) {
        if (bArr.length - i <= FlutterError.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = FlutterError;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    private CodecSpecificDataUtil() {
    }
}
