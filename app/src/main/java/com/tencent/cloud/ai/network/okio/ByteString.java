package com.tencent.cloud.ai.network.okio;

import com.dynatrace.android.agent.Global;
import com.google.common.base.Ascii;
import io.ktor.util.date.GMTDateParser;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: loaded from: classes10.dex */
public class ByteString implements Serializable, Comparable<ByteString> {
    public static final char[] ColorUtilsCompanion = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
    public static final ByteString FlutterError = new ByteString((byte[]) new byte[0].clone());
    public transient int ColorUtils;
    public final byte[] IsEnabledMessage;
    public transient String IsEnabledMessageCompanion;

    public ByteString(byte[] bArr) {
        this.IsEnabledMessage = bArr;
    }

    public static ByteString ColorUtilsCompanion(String str) {
        if (str.length() % 2 != 0) {
            StringBuilder sb = new StringBuilder("Unexpected hex string: ");
            sb.append(str);
            throw new IllegalArgumentException(sb.toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((IsEnabledMessage(str.charAt(i2)) << 4) + IsEnabledMessage(str.charAt(i2 + 1)));
        }
        return new ByteString((byte[]) bArr.clone());
    }

    private ByteString IsEnabledMessage(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(str).digest(this.IsEnabledMessage);
            if (bArrDigest != null) {
                return new ByteString((byte[]) bArrDigest.clone());
            }
            throw new IllegalArgumentException("data == null");
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public static ByteString IsEnabledMessageCompanion(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        ByteString byteString = new ByteString(str.getBytes(y.IsEnabledMessageCompanion));
        byteString.IsEnabledMessageCompanion = str;
        return byteString;
    }

    public static ByteString IsEnabledMessageCompanion(byte... bArr) {
        if (bArr != null) {
            return new ByteString((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public ByteString ColorUtils() {
        return IsEnabledMessage("SHA-256");
    }

    public byte ColorUtilsCompanion(int i) {
        return this.IsEnabledMessage[i];
    }

    public String ColorUtilsCompanion() {
        byte[] bArr = this.IsEnabledMessage;
        char[] cArr = new char[bArr.length * 2];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            byte b = bArr[i2];
            char[] cArr2 = ColorUtilsCompanion;
            cArr[i] = cArr2[(b >> 4) & 15];
            cArr[i + 1] = cArr2[b & Ascii.SI];
            i2++;
            i += 2;
        }
        return new String(cArr);
    }

    public int FlutterError() {
        return this.IsEnabledMessage.length;
    }

    public boolean FlutterError(ByteString byteString, int i, int i2) {
        return byteString.ColorUtilsCompanion(0, this.IsEnabledMessage, 0, i2);
    }

    public ByteString IsEnabledMessageCompanion() {
        return IsEnabledMessage(McElieceCCA2KeyGenParameterSpec.SHA1);
    }

    public byte[] Messages_gKt() {
        return (byte[]) this.IsEnabledMessage.clone();
    }

    public ByteString ToggleMessage() {
        int i = 0;
        while (true) {
            byte[] bArr = this.IsEnabledMessage;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new ByteString(bArr2);
            }
            i++;
        }
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(ByteString byteString) {
        ByteString byteString2 = byteString;
        int iFlutterError = FlutterError();
        int iFlutterError2 = byteString2.FlutterError();
        int iMin = Math.min(iFlutterError, iFlutterError2);
        for (int i = 0; i < iMin; i++) {
            int iColorUtilsCompanion = ColorUtilsCompanion(i) & 255;
            int iColorUtilsCompanion2 = byteString2.ColorUtilsCompanion(i) & 255;
            if (iColorUtilsCompanion != iColorUtilsCompanion2) {
                return iColorUtilsCompanion >= iColorUtilsCompanion2 ? 1 : -1;
            }
        }
        if (iFlutterError == iFlutterError2) {
            return 0;
        }
        return iFlutterError >= iFlutterError2 ? 1 : -1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int iFlutterError = byteString.FlutterError();
            byte[] bArr = this.IsEnabledMessage;
            if (iFlutterError == bArr.length && byteString.ColorUtilsCompanion(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        if (this.IsEnabledMessage.length == 0) {
            return "[size=0]";
        }
        String strWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int length = strWakelockPlusApiCompanion.length();
        int length2 = 0;
        int i = 0;
        while (true) {
            if (length2 >= length) {
                length2 = strWakelockPlusApiCompanion.length();
                break;
            }
            if (i == 64) {
                break;
            }
            int iCodePointAt = strWakelockPlusApiCompanion.codePointAt(length2);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                break;
            }
            i++;
            length2 += Character.charCount(iCodePointAt);
        }
        length2 = -1;
        if (length2 == -1) {
            if (this.IsEnabledMessage.length <= 64) {
                StringBuilder sb = new StringBuilder("[hex=");
                sb.append(ColorUtilsCompanion());
                sb.append("]");
                return sb.toString();
            }
            StringBuilder sb2 = new StringBuilder("[size=");
            sb2.append(this.IsEnabledMessage.length);
            sb2.append(" hex=");
            sb2.append(ColorUtilsCompanion(0, 64).ColorUtilsCompanion());
            sb2.append("…]");
            return sb2.toString();
        }
        String strReplace = strWakelockPlusApiCompanion.substring(0, length2).replace("\\", "\\\\").replace(Global.NEWLINE, "\\n").replace("\r", "\\r");
        if (length2 >= strWakelockPlusApiCompanion.length()) {
            StringBuilder sb3 = new StringBuilder("[text=");
            sb3.append(strReplace);
            sb3.append("]");
            return sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder("[size=");
        sb4.append(this.IsEnabledMessage.length);
        sb4.append(" text=");
        sb4.append(strReplace);
        sb4.append("…]");
        return sb4.toString();
    }

    public ByteString ColorUtilsCompanion(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.IsEnabledMessage;
        if (i2 > bArr.length) {
            StringBuilder sb = new StringBuilder("endIndex > length(");
            sb.append(this.IsEnabledMessage.length);
            sb.append(")");
            throw new IllegalArgumentException(sb.toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i == 0 && i2 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return new ByteString(bArr2);
    }

    public boolean ColorUtilsCompanion(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.IsEnabledMessage;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && y.IsEnabledMessageCompanion(bArr2, i, bArr, i2, i3)) {
                return true;
            }
        }
        return false;
    }

    public String IsEnabledMessage() {
        return d.IsEnabledMessage(this.IsEnabledMessage, d.ColorUtils);
    }

    public int hashCode() {
        int i = this.ColorUtils;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.IsEnabledMessage);
        this.ColorUtils = iHashCode;
        return iHashCode;
    }

    public String WakelockPlusApiCompanion() {
        String str = this.IsEnabledMessageCompanion;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.IsEnabledMessage, y.IsEnabledMessageCompanion);
        this.IsEnabledMessageCompanion = str2;
        return str2;
    }

    private static int IsEnabledMessage(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        StringBuilder sb = new StringBuilder("Unexpected hex digit: ");
        sb.append(c);
        throw new IllegalArgumentException(sb.toString());
    }

    public void ColorUtils(e eVar) {
        byte[] bArr = this.IsEnabledMessage;
        eVar.ColorUtils(bArr, 0, bArr.length);
    }
}
