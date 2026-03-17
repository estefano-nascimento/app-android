package okio;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okio.internal.SegmentedByteStringKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\r\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u0015H\u0010¢\u0006\u0004\b\r\u0010\u001dJ/\u0010\r\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\r\u0010 J/\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010!J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\"H\u0016¢\u0006\u0004\b\r\u0010#J\u001f\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u000f\u0010$J\u000f\u0010%\u001a\u00020\u0001H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010\u001bJ\u000f\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b(\u0010\u000eJ'\u0010\r\u001a\u00020*2\u0006\u0010\u0004\u001a\u00020)2\u0006\u0010\u0006\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0015H\u0010¢\u0006\u0004\b\r\u0010+J\u000f\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0016\u001a\u00020\u00058\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010.R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/"}, d2 = {"Lokio/SegmentedByteString;", "Lokio/ByteString;", "", "", "p0", "", "p1", "<init>", "([[B[I)V", "Ljava/nio/ByteBuffer;", "IsEnabledMessageCompanion", "()Ljava/nio/ByteBuffer;", "", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessage", "(Ljava/lang/String;)Lokio/ByteString;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "ColorUtilsCompanion", "()I", "hashCode", "FlutterError", "WakelockPlusApi", "()[B", "", "(I)B", "p2", "p3", "(I[BII)Z", "(ILokio/ByteString;I)Z", "Ljava/nio/charset/Charset;", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "(II)Lokio/ByteString;", "ToggleMessageCompanion", "()Lokio/ByteString;", "WakelockPlusApiCompanion", "toString", "Lokio/Buffer;", "", "(Lokio/Buffer;II)V", "writeReplace", "()Ljava/lang/Object;", "[I", "[[B"}, k = 1, mv = {1, 4, 1})
public final class SegmentedByteString extends ByteString {
    public final transient int[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final transient byte[][] IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(byte[][] bArr, int[] iArr) {
        super(ByteString.EMPTY.data);
        Intrinsics.checkNotNullParameter(bArr, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        this.IsEnabledMessageCompanion = bArr;
        this.ColorUtilsCompanion = iArr;
    }

    @Override // okio.ByteString
    public final ByteString IsEnabledMessage(String p0) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(p0, "");
        MessageDigest messageDigest = MessageDigest.getInstance(p0);
        int length = this.IsEnabledMessageCompanion.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.ColorUtilsCompanion;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(this.IsEnabledMessageCompanion[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
        return new ByteString(bArrDigest);
    }

    @Override // okio.ByteString
    public final ByteBuffer IsEnabledMessageCompanion() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(WakelockPlusApiCompanion()).asReadOnlyBuffer();
        Intrinsics.checkNotNullExpressionValue(byteBufferAsReadOnlyBuffer, "");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // okio.ByteString
    /* JADX INFO: renamed from: WakelockPlusApi */
    public final byte[] getData() {
        return WakelockPlusApiCompanion();
    }

    @Override // okio.ByteString
    public final void ColorUtils(Buffer p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        int iFlutterError = SegmentedByteStringKt.FlutterError(this, 0);
        while (p1 < p2) {
            int i = iFlutterError == 0 ? 0 : this.ColorUtilsCompanion[iFlutterError - 1];
            int[] iArr = this.ColorUtilsCompanion;
            int i2 = iArr[iFlutterError];
            int i3 = iArr[this.IsEnabledMessageCompanion.length + iFlutterError];
            int iMin = Math.min(p2, (i2 - i) + i) - p1;
            int i4 = i3 + (p1 - i);
            Segment segment = new Segment(this.IsEnabledMessageCompanion[iFlutterError], i4, i4 + iMin, true, false);
            if (p0.head == null) {
                segment.prev = segment;
                segment.next = segment.prev;
                p0.head = segment.next;
            } else {
                Segment segment2 = p0.head;
                Intrinsics.checkNotNull(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.checkNotNull(segment3);
                segment3.ColorUtils(segment);
            }
            p1 += iMin;
            iFlutterError++;
        }
        p0.size += (long) p2;
    }

    @Override // okio.ByteString
    public final boolean equals(Object p0) {
        if (p0 != this) {
            if (!(p0 instanceof ByteString)) {
                return false;
            }
            ByteString byteString = (ByteString) p0;
            if (byteString.ColorUtilsCompanion() != ColorUtilsCompanion() || !ColorUtilsCompanion(0, byteString, ColorUtilsCompanion())) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.ByteString
    public final int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = this.IsEnabledMessageCompanion.length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.ColorUtilsCompanion;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            byte[] bArr = this.IsEnabledMessageCompanion[i];
            for (int i6 = i4; i6 < (i5 - i3) + i4; i6++) {
                i2 = (i2 * 31) + bArr[i6];
            }
            i++;
            i3 = i5;
        }
        ColorUtilsCompanion(i2);
        return i2;
    }

    private final Object writeReplace() {
        return new ByteString(WakelockPlusApiCompanion());
    }

    @Override // okio.ByteString
    public final String ColorUtils() {
        return new ByteString(WakelockPlusApiCompanion()).ColorUtils();
    }

    @Override // okio.ByteString
    public final int ColorUtilsCompanion() {
        return this.ColorUtilsCompanion[this.IsEnabledMessageCompanion.length - 1];
    }

    @Override // okio.ByteString
    public final String FlutterError() {
        return new ByteString(WakelockPlusApiCompanion()).FlutterError();
    }

    @Override // okio.ByteString
    public final byte ColorUtils(int p0) {
        Util.IsEnabledMessageCompanion(this.ColorUtilsCompanion[this.IsEnabledMessageCompanion.length - 1], p0, 1L);
        int iFlutterError = SegmentedByteStringKt.FlutterError(this, p0);
        int i = iFlutterError == 0 ? 0 : this.ColorUtilsCompanion[iFlutterError - 1];
        int[] iArr = this.ColorUtilsCompanion;
        byte[][] bArr = this.IsEnabledMessageCompanion;
        return bArr[iFlutterError][(p0 - i) + iArr[bArr.length + iFlutterError]];
    }

    @Override // okio.ByteString
    public final boolean ColorUtilsCompanion(int i, ByteString byteString, int i2) {
        Intrinsics.checkNotNullParameter(byteString, "");
        if (ColorUtilsCompanion() - i2 < 0) {
            return false;
        }
        int iFlutterError = SegmentedByteStringKt.FlutterError(this, 0);
        int i3 = 0;
        while (i < i2) {
            int i4 = iFlutterError == 0 ? 0 : this.ColorUtilsCompanion[iFlutterError - 1];
            int[] iArr = this.ColorUtilsCompanion;
            int i5 = iArr[iFlutterError];
            int i6 = iArr[this.IsEnabledMessageCompanion.length + iFlutterError];
            int iMin = Math.min(i2, (i5 - i4) + i4) - i;
            if (!byteString.ColorUtils(i3, this.IsEnabledMessageCompanion[iFlutterError], i6 + (i - i4), iMin)) {
                return false;
            }
            i3 += iMin;
            i += iMin;
            iFlutterError++;
        }
        return true;
    }

    @Override // okio.ByteString
    public final boolean ColorUtils(int p0, byte[] p1, int p2, int p3) {
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 < 0 || p0 > ColorUtilsCompanion() - p3 || p2 < 0 || p2 > p1.length - p3) {
            return false;
        }
        int i = p3 + p0;
        int iFlutterError = SegmentedByteStringKt.FlutterError(this, p0);
        while (p0 < i) {
            int i2 = iFlutterError == 0 ? 0 : this.ColorUtilsCompanion[iFlutterError - 1];
            int[] iArr = this.ColorUtilsCompanion;
            int i3 = iArr[iFlutterError];
            int i4 = iArr[this.IsEnabledMessageCompanion.length + iFlutterError];
            int iMin = Math.min(i, (i3 - i2) + i2) - p0;
            if (!Util.ColorUtils(this.IsEnabledMessageCompanion[iFlutterError], i4 + (p0 - i2), p1, p2, iMin)) {
                return false;
            }
            p2 += iMin;
            p0 += iMin;
            iFlutterError++;
        }
        return true;
    }

    @Override // okio.ByteString
    public final String ColorUtils(Charset p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return new ByteString(WakelockPlusApiCompanion()).ColorUtils(p0);
    }

    @Override // okio.ByteString
    public final ByteString IsEnabledMessage(int p0, int p1) {
        if (p1 > ColorUtilsCompanion()) {
            StringBuilder sb = new StringBuilder("endIndex=");
            sb.append(p1);
            sb.append(" > length(");
            sb.append(ColorUtilsCompanion());
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int i = p1 - 2;
        if (i < 0) {
            StringBuilder sb2 = new StringBuilder("endIndex=");
            sb2.append(p1);
            sb2.append(" < beginIndex=");
            sb2.append(2);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        if (2 == p1) {
            return ByteString.EMPTY;
        }
        int iFlutterError = SegmentedByteStringKt.FlutterError(this, 2);
        int iFlutterError2 = SegmentedByteStringKt.FlutterError(this, p1 - 1);
        byte[][] bArr = (byte[][]) ArraysKt.copyOfRange(this.IsEnabledMessageCompanion, iFlutterError, iFlutterError2 + 1);
        byte[][] bArr2 = bArr;
        int[] iArr = new int[bArr2.length * 2];
        if (iFlutterError <= iFlutterError2) {
            int i2 = iFlutterError;
            int i3 = 0;
            while (true) {
                iArr[i3] = Math.min(this.ColorUtilsCompanion[i2] - 2, i);
                iArr[bArr2.length + i3] = this.ColorUtilsCompanion[this.IsEnabledMessageCompanion.length + i2];
                if (i2 == iFlutterError2) {
                    break;
                }
                i2++;
                i3++;
            }
        }
        int i4 = iFlutterError != 0 ? this.ColorUtilsCompanion[iFlutterError - 1] : 0;
        int length = bArr2.length;
        iArr[length] = iArr[length] + (2 - i4);
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.ByteString
    public final ByteString ToggleMessageCompanion() {
        return new ByteString(WakelockPlusApiCompanion()).ToggleMessageCompanion();
    }

    @Override // okio.ByteString
    public final byte[] WakelockPlusApiCompanion() {
        byte[] bArr = new byte[ColorUtilsCompanion()];
        int length = this.IsEnabledMessageCompanion.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.ColorUtilsCompanion;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            ArraysKt.copyInto(this.IsEnabledMessageCompanion[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public final String toString() {
        return new ByteString(WakelockPlusApiCompanion()).toString();
    }
}
