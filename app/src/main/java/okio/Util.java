package okio;

import com.dynatrace.android.agent.AdkSettings;
import com.google.common.base.Ascii;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.internal.ByteStringKt;

/* JADX INFO: renamed from: okio.-Util, reason: invalid class name */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0002*\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u000e\u001a\u00020\u0010*\u00020\u0010H\u0000¢\u0006\u0004\b\u000e\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u0013*\u00020\u0002H\u0000¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"", "p0", "", "p1", "p2", "p3", "p4", "", "ColorUtils", "([BI[BII)Z", "", "", "IsEnabledMessageCompanion", "(JJJ)V", "ColorUtilsCompanion", "(I)I", "", "(S)S", "", "", "IsEnabledMessage", "(B)Ljava/lang/String;", "FlutterError", "(I)Ljava/lang/String;"}, k = 2, mv = {1, 4, 1})
public final class Util {
    public static final int ColorUtilsCompanion(int i) {
        return ((i & 65280) << 8) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((i & 255) << 24);
    }

    public static final short ColorUtilsCompanion(short s) {
        return (short) (((s & 65280) >>> 8) | ((s & 255) << 8));
    }

    public static final void IsEnabledMessageCompanion(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(j);
            sb.append(" offset=");
            sb.append(j2);
            sb.append(" byteCount=");
            sb.append(j3);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
    }

    public static final boolean ColorUtils(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bArr, "");
        Intrinsics.checkNotNullParameter(bArr2, "");
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final String IsEnabledMessage(byte b) {
        return new String(new char[]{ByteStringKt.ColorUtilsCompanion()[(b >> 4) & 15], ByteStringKt.ColorUtilsCompanion()[b & Ascii.SI]});
    }

    public static final String FlutterError(int i) {
        if (i == 0) {
            return AdkSettings.PLATFORM_TYPE_MOBILE;
        }
        int i2 = 0;
        char[] cArr = {ByteStringKt.ColorUtilsCompanion()[(i >> 28) & 15], ByteStringKt.ColorUtilsCompanion()[(i >> 24) & 15], ByteStringKt.ColorUtilsCompanion()[(i >> 20) & 15], ByteStringKt.ColorUtilsCompanion()[(i >> 16) & 15], ByteStringKt.ColorUtilsCompanion()[(i >> 12) & 15], ByteStringKt.ColorUtilsCompanion()[(i >> 8) & 15], ByteStringKt.ColorUtilsCompanion()[(i >> 4) & 15], ByteStringKt.ColorUtilsCompanion()[i & 15]};
        while (i2 < 8 && cArr[i2] == '0') {
            i2++;
        }
        return new String(cArr, i2, 8 - i2);
    }
}
