package okio;

import com.dynatrace.android.agent.Global;
import com.google.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.internal.ByteStringKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 92\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u00019B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\nH\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u000b\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u000b\u0010\u001bJ/\u0010\u000b\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u000b\u0010\u001fJ/\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020&H\u0016¢\u0006\u0004\b\u000b\u0010'J\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\r\u0010(J\u000f\u0010)\u001a\u00020\u0000H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0003H\u0016¢\u0006\u0004\b+\u0010\u0019J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010\fJ'\u0010\u000b\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u000b\u0010.J\u0017\u00101\u001a\u00020#2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00038\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b3\u00104R\"\u0010\u0016\u001a\u00020\u00138\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u00105\u001a\u0004\b\r\u0010\u0015\"\u0004\b\u0014\u00106R\u0018\u00107\u001a\u0004\u0018\u00010\n8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b7\u00108"}, d2 = {"Lokio/ByteString;", "Ljava/io/Serializable;", "", "", "p0", "<init>", "([B)V", "Ljava/nio/ByteBuffer;", "IsEnabledMessageCompanion", "()Ljava/nio/ByteBuffer;", "", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessage", "(Ljava/lang/String;)Lokio/ByteString;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "ColorUtilsCompanion", "()I", "hashCode", "FlutterError", "WakelockPlusApi", "()[B", "", "(I)B", "p1", "p2", "p3", "(I[BII)Z", "(ILokio/ByteString;I)Z", "Ljava/io/ObjectInputStream;", "in", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "Ljava/nio/charset/Charset;", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "(II)Lokio/ByteString;", "ToggleMessageCompanion", "()Lokio/ByteString;", "WakelockPlusApiCompanion", "toString", "Lokio/Buffer;", "(Lokio/Buffer;II)V", "Ljava/io/ObjectOutputStream;", "out", "writeObject", "(Ljava/io/ObjectOutputStream;)V", "data", "[B", "I", "(I)V", "utf8", "Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 4, 1})
public class ByteString implements Serializable, Comparable<ByteString> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final ByteString EMPTY = new ByteString(new byte[0]);
    private static final long serialVersionUID = 1;
    public final byte[] data;
    private transient int hashCode;
    public transient String utf8;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ int compareTo(okio.ByteString r8) {
        /*
            r7 = this;
            okio.ByteString r8 = (okio.ByteString) r8
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r7.ColorUtilsCompanion()
            int r1 = r8.ColorUtilsCompanion()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L15:
            if (r4 >= r2) goto L2b
            byte r5 = r7.ColorUtils(r4)
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r6 = r8.ColorUtils(r4)
            r6 = r6 & 255(0xff, float:3.57E-43)
            if (r5 != r6) goto L28
            int r4 = r4 + 1
            goto L15
        L28:
            if (r5 >= r6) goto L32
            goto L30
        L2b:
            if (r0 != r1) goto L2e
            goto L33
        L2e:
            if (r0 >= r1) goto L32
        L30:
            r3 = -1
            goto L33
        L32:
            r3 = 1
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.ByteString.compareTo(java.lang.Object):int");
    }

    public ByteString(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        this.data = bArr;
    }

    public String ColorUtils(Charset p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return new String(this.data, p0);
    }

    public ByteString IsEnabledMessage(String p0) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(p0, "");
        MessageDigest messageDigest = MessageDigest.getInstance(p0);
        messageDigest.update(this.data, 0, ColorUtilsCompanion());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
        return new ByteString(bArrDigest);
    }

    public ByteBuffer IsEnabledMessageCompanion() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(byteBufferAsReadOnlyBuffer, "");
        return byteBufferAsReadOnlyBuffer;
    }

    public void ColorUtils(Buffer p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ByteStringKt.ColorUtilsCompanion(this, p0, 0, p2);
    }

    private final void readObject(ObjectInputStream in) throws IllegalAccessException, NoSuchFieldException, IOException {
        ByteString byteStringColorUtilsCompanion = Companion.ColorUtilsCompanion(in, in.readInt());
        Field declaredField = ByteString.class.getDeclaredField("data");
        Intrinsics.checkNotNullExpressionValue(declaredField, "");
        declaredField.setAccessible(true);
        declaredField.set(this, byteStringColorUtilsCompanion.data);
    }

    private final void writeObject(ObjectOutputStream out) throws IOException {
        out.writeInt(this.data.length);
        out.write(this.data);
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00020\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007*\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\u0007*\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u000b\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000b\u0010\u000fJ\u0013\u0010\b\u001a\u00020\u0007*\u00020\nH\u0007¢\u0006\u0004\b\b\u0010\fJ\u001b\u0010\r\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\r\u0010\u0012J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0013H\u0007¢\u0006\u0004\b\b\u0010\u0014J#\u0010\u0016\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Lokio/ByteString$Companion;", "", "<init>", "()V", "", "", "p0", "Lokio/ByteString;", "ColorUtils", "([B)Lokio/ByteString;", "", "FlutterError", "(Ljava/lang/String;)Lokio/ByteString;", "ColorUtilsCompanion", "Ljava/nio/charset/Charset;", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/ByteString;", "Ljava/io/InputStream;", "", "(Ljava/io/InputStream;I)Lokio/ByteString;", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)Lokio/ByteString;", "p1", "IsEnabledMessage", "([BII)Lokio/ByteString;", "EMPTY", "Lokio/ByteString;", "", "serialVersionUID", "J"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static ByteString ColorUtils(ByteBuffer byteBuffer) {
            Intrinsics.checkNotNullParameter(byteBuffer, "");
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new ByteString(bArr);
        }

        @JvmStatic
        public static ByteString FlutterError(String str, Charset charset) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(charset, "");
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            return new ByteString(bytes);
        }

        @JvmStatic
        public static ByteString ColorUtilsCompanion(InputStream inputStream, int i) throws IOException {
            Intrinsics.checkNotNullParameter(inputStream, "");
            if (i < 0) {
                StringBuilder sb = new StringBuilder("byteCount < 0: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 == -1) {
                    throw new EOFException();
                }
                i2 += i3;
            }
            return new ByteString(bArr);
        }

        @JvmStatic
        public static ByteString ColorUtils(byte... p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            byte[] bArrCopyOf = Arrays.copyOf(p0, p0.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "");
            return new ByteString(bArrCopyOf);
        }

        @JvmStatic
        public static ByteString IsEnabledMessage(byte[] bArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(bArr, "");
            Util.IsEnabledMessageCompanion(bArr.length, 0L, i2);
            return new ByteString(ArraysKt.copyOfRange(bArr, 0, i2));
        }

        @JvmStatic
        public static ByteString ColorUtils(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            ByteString byteString = new ByteString(Platform.ColorUtils(str));
            byteString.utf8 = str;
            return byteString;
        }

        @JvmStatic
        public static ByteString FlutterError(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            byte[] bArrColorUtils = Base64.ColorUtils(str);
            if (bArrColorUtils != null) {
                return new ByteString(bArrColorUtils);
            }
            return null;
        }

        @JvmStatic
        public static ByteString ColorUtilsCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            if (str.length() % 2 != 0) {
                StringBuilder sb = new StringBuilder("Unexpected hex string: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((ByteStringKt.FlutterError(str.charAt(i2)) << 4) + ByteStringKt.FlutterError(str.charAt(i2 + 1)));
            }
            return new ByteString(bArr);
        }
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            if (!(p0 instanceof ByteString)) {
                return false;
            }
            ByteString byteString = (ByteString) p0;
            int iColorUtilsCompanion = byteString.ColorUtilsCompanion();
            byte[] bArr = this.data;
            if (iColorUtilsCompanion != bArr.length || !byteString.ColorUtils(0, bArr, 0, bArr.length)) {
                return false;
            }
        }
        return true;
    }

    public String ColorUtils() {
        return Base64.ColorUtilsCompanion(this.data);
    }

    public int ColorUtilsCompanion() {
        return this.data.length;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.data);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    public String FlutterError() {
        byte[] bArr = this.data;
        char[] cArr = new char[bArr.length * 2];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            byte b = bArr[i2];
            cArr[i] = ByteStringKt.ColorUtilsCompanion()[(b >> 4) & 15];
            cArr[i + 1] = ByteStringKt.ColorUtilsCompanion()[b & Ascii.SI];
            i2++;
            i += 2;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public byte[] getData() {
        return this.data;
    }

    public byte ColorUtils(int p0) {
        return this.data[p0];
    }

    public boolean ColorUtilsCompanion(int i, ByteString byteString, int i2) {
        Intrinsics.checkNotNullParameter(byteString, "");
        return byteString.ColorUtils(0, this.data, 0, i2);
    }

    public boolean ColorUtils(int p0, byte[] p1, int p2, int p3) {
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 >= 0) {
            byte[] bArr = this.data;
            if (p0 <= bArr.length - p3 && p2 >= 0 && p2 <= p1.length - p3 && Util.ColorUtils(bArr, p0, p1, p2, p3)) {
                return true;
            }
        }
        return false;
    }

    public ByteString IsEnabledMessage(int p0, int p1) {
        byte[] bArr = this.data;
        if (p1 <= bArr.length) {
            if (p1 - 2 < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex".toString());
            }
            return new ByteString(ArraysKt.copyOfRange(bArr, 2, p1));
        }
        StringBuilder sb = new StringBuilder("endIndex > length(");
        sb.append(this.data.length);
        sb.append(')');
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public ByteString ToggleMessageCompanion() {
        int i = 0;
        while (true) {
            byte[] bArr = this.data;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "");
                bArrCopyOf[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArrCopyOf.length; i2++) {
                    byte b2 = bArrCopyOf[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i2] = (byte) (b2 + 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
            i++;
        }
    }

    public byte[] WakelockPlusApiCompanion() {
        byte[] bArr = this.data;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "");
        return bArrCopyOf;
    }

    public String toString() {
        byte[] bArr = this.data;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int iIsEnabledMessageCompanion = ByteStringKt.IsEnabledMessageCompanion(bArr);
        if (iIsEnabledMessageCompanion == -1) {
            if (this.data.length <= 64) {
                StringBuilder sb = new StringBuilder("[hex=");
                sb.append(FlutterError());
                sb.append(']');
                return sb.toString();
            }
            StringBuilder sb2 = new StringBuilder("[size=");
            sb2.append(this.data.length);
            sb2.append(" hex=");
            byte[] bArr2 = this.data;
            if (64 <= bArr2.length) {
                sb2.append((64 == bArr2.length ? this : new ByteString(ArraysKt.copyOfRange(bArr2, 0, 64))).FlutterError());
                sb2.append("…]");
                return sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder("endIndex > length(");
            sb3.append(this.data.length);
            sb3.append(')');
            throw new IllegalArgumentException(sb3.toString().toString());
        }
        String strColorUtils = this.utf8;
        if (strColorUtils == null) {
            strColorUtils = Platform.ColorUtils(getData());
            this.utf8 = strColorUtils;
        }
        if (strColorUtils != null) {
            String strSubstring = strColorUtils.substring(0, iIsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strSubstring, "\\", "\\\\", false, 4, (Object) null), Global.NEWLINE, "\\n", false, 4, (Object) null), "\r", "\\r", false, 4, (Object) null);
            if (iIsEnabledMessageCompanion < strColorUtils.length()) {
                StringBuilder sb4 = new StringBuilder("[size=");
                sb4.append(this.data.length);
                sb4.append(" text=");
                sb4.append(strReplace$default);
                sb4.append("…]");
                return sb4.toString();
            }
            StringBuilder sb5 = new StringBuilder("[text=");
            sb5.append(strReplace$default);
            sb5.append(']');
            return sb5.toString();
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final void ColorUtilsCompanion(int i) {
        this.hashCode = i;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getHashCode() {
        return this.hashCode;
    }

    @JvmStatic
    public static final ByteString IsEnabledMessage(byte[] bArr, int i) {
        return Companion.IsEnabledMessage(bArr, 0, i);
    }

    @JvmStatic
    public static final ByteString IsEnabledMessage(byte... bArr) {
        return Companion.ColorUtils(bArr);
    }

    @JvmStatic
    public static final ByteString FlutterError(ByteBuffer byteBuffer) {
        return Companion.ColorUtils(byteBuffer);
    }

    @JvmStatic
    public static final ByteString ColorUtilsCompanion(String str) {
        return Companion.ColorUtils(str);
    }

    @JvmStatic
    public static final ByteString IsEnabledMessage(String str, Charset charset) {
        return Companion.FlutterError(str, charset);
    }

    @JvmStatic
    public static final ByteString IsEnabledMessageCompanion(String str) {
        return Companion.ColorUtilsCompanion(str);
    }

    @JvmStatic
    public static final ByteString FlutterError(String str) {
        return Companion.FlutterError(str);
    }
}
