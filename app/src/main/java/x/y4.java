package x;

import android.util.Base64;
import br.com.xpinc.xmd.external.exception.Codes;
import br.com.xpinc.xmd.external.exception.XmdException;
import com.dynatrace.android.agent.AdkSettings;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class y4 {
    public static String IsEnabledMessage(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                String strSubstring = str.substring(first, first + 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                bArr[first / 2] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        long j2 = (j / 1000) / 6;
        byte[] bArr2 = new byte[8];
        for (int i = 7; i >= 0; i--) {
            bArr2[i] = (byte) (255 & j2);
            j2 >>= 8;
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
            byte[] bArrDoFinal = mac.doFinal(bArr2);
            int i2 = bArrDoFinal[bArrDoFinal.length - 1] & Ascii.SI;
            byte b = bArrDoFinal[i2];
            byte b2 = bArrDoFinal[i2 + 1];
            byte b3 = bArrDoFinal[i2 + 2];
            byte b4 = bArrDoFinal[i2 + 3];
            int iPow = (int) Math.pow(10.0d, 8.0d);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            StringBuilder sb = new StringBuilder();
            sb.append("%0");
            sb.append(8);
            sb.append("d");
            String str2 = String.format(sb.toString(), Arrays.copyOf(new Object[]{Integer.valueOf(((b4 & 255) | ((((b & 127) << 24) | ((b2 & 255) << 16)) | ((b3 & 255) << 8))) % iPow)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "");
            return str2;
        } catch (Exception unused) {
            return StringsKt.repeat(AdkSettings.PLATFORM_TYPE_MOBILE, 8);
        }
    }

    public static String FlutterError(String str, String str2) throws XmdException {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            byte[] bArrDecode2 = Base64.decode(str2, 2);
            int length = bArrDecode2.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            ByteBuffer byteBufferOrder = byteBufferAllocate.order(byteOrder);
            byteBufferOrder.putInt(length);
            byte[] bArrArray = byteBufferOrder.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            int length2 = bArrDecode.length;
            ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(4).order(byteOrder);
            byteBufferOrder2.putInt(length2);
            byte[] bArrArray2 = byteBufferOrder2.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray2, "");
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrArray.length + bArrArray2.length + bArrDecode2.length + bArrDecode.length);
            byteBufferAllocate2.put(bArrArray);
            byteBufferAllocate2.put(bArrArray2);
            byteBufferAllocate2.put(bArrDecode2);
            byteBufferAllocate2.put(bArrDecode);
            String strEncodeToString = Base64.encodeToString(byteBufferAllocate2.array(), 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "");
            return strEncodeToString;
        } catch (Exception unused) {
            throw new XmdException(Codes.CODE_119, null, 2, null);
        }
    }

    public static Pair ColorUtils(String str) throws XmdException {
        Intrinsics.checkNotNullParameter(str, "");
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(Base64.decode(str, 2)).order(ByteOrder.LITTLE_ENDIAN);
            int i = byteBufferOrder.getInt();
            int i2 = byteBufferOrder.getInt();
            byte[] bArr = new byte[i];
            byteBufferOrder.get(bArr);
            byte[] bArr2 = new byte[i2];
            byteBufferOrder.get(bArr2);
            return new Pair(Base64.encodeToString(bArr, 2), Base64.encodeToString(bArr2, 2));
        } catch (Exception unused) {
            throw new XmdException(Codes.CODE_120, null, 2, null);
        }
    }

    public static String IsEnabledMessage(ArrayList arrayList, ArrayList arrayList2) {
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(arrayList2, "");
        byte[] bArr = new byte[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bArr[i] = (byte) (((Number) arrayList.get(i)).byteValue() ^ ((Number) arrayList2.get(i)).byteValue());
        }
        return new String(bArr, Charsets.UTF_8);
    }
}
