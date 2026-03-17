package kotlinx.serialization.json.internal;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\t\u0010\u000fJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0016\u0010\f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019"}, d2 = {"Lkotlinx/serialization/json/internal/JsonToJavaStreamWriter;", "Lkotlinx/serialization/json/internal/JsonWriter;", "", "p0", "p1", "IsEnabledMessageCompanion", "(II)I", "", "", "FlutterError", "(Ljava/lang/String;)V", "", "IsEnabledMessage", "(C)V", "", "(J)V", "", "([CI)V", "", "[B", "[C", "ColorUtilsCompanion", "I", "ColorUtils", "Ljava/io/OutputStream;", "Ljava/io/OutputStream;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonToJavaStreamWriter implements JsonWriter {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private char[] IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final byte[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OutputStream ColorUtilsCompanion;

    @Override // kotlinx.serialization.json.internal.JsonWriter
    public final void FlutterError(long p0) throws IOException {
        FlutterError(String.valueOf(p0));
    }

    @Override // kotlinx.serialization.json.internal.JsonWriter
    public final void IsEnabledMessage(char p0) throws IOException {
        if (p0 < 128) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int length = bArr.length;
            int i = this.ColorUtils;
            if (length - i <= 0) {
                this.ColorUtilsCompanion.write(bArr, 0, i);
                this.ColorUtils = 0;
            }
            byte[] bArr2 = this.IsEnabledMessageCompanion;
            int i2 = this.ColorUtils;
            this.ColorUtils = i2 + 1;
            bArr2[i2] = (byte) p0;
            return;
        }
        if (p0 < 2048) {
            byte[] bArr3 = this.IsEnabledMessageCompanion;
            int length2 = bArr3.length;
            int i3 = this.ColorUtils;
            if (length2 - i3 < 2) {
                this.ColorUtilsCompanion.write(bArr3, 0, i3);
                this.ColorUtils = 0;
            }
            byte[] bArr4 = this.IsEnabledMessageCompanion;
            int i4 = this.ColorUtils;
            bArr4[i4] = (byte) ((p0 >> 6) | 192);
            this.ColorUtils = i4 + 2;
            bArr4[i4 + 1] = (byte) ((p0 & '?') | 128);
            return;
        }
        if (55296 <= p0 && p0 < 57344) {
            byte[] bArr5 = this.IsEnabledMessageCompanion;
            int length3 = bArr5.length;
            int i5 = this.ColorUtils;
            if (length3 - i5 <= 0) {
                this.ColorUtilsCompanion.write(bArr5, 0, i5);
                this.ColorUtils = 0;
            }
            byte[] bArr6 = this.IsEnabledMessageCompanion;
            int i6 = this.ColorUtils;
            this.ColorUtils = i6 + 1;
            bArr6[i6] = 63;
            return;
        }
        if (p0 < 0) {
            byte[] bArr7 = this.IsEnabledMessageCompanion;
            int length4 = bArr7.length;
            int i7 = this.ColorUtils;
            if (length4 - i7 < 3) {
                this.ColorUtilsCompanion.write(bArr7, 0, i7);
                this.ColorUtils = 0;
            }
            byte[] bArr8 = this.IsEnabledMessageCompanion;
            int i8 = this.ColorUtils;
            bArr8[i8] = (byte) ((p0 >> '\f') | 224);
            bArr8[i8 + 1] = (byte) (((p0 >> 6) & 63) | 128);
            this.ColorUtils = i8 + 3;
            bArr8[i8 + 2] = (byte) ((p0 & '?') | 128);
            return;
        }
        if (p0 > 65535) {
            StringBuilder sb = new StringBuilder("Unexpected code point: ");
            sb.append((int) p0);
            throw new JsonEncodingException(sb.toString());
        }
        byte[] bArr9 = this.IsEnabledMessageCompanion;
        int length5 = bArr9.length;
        int i9 = this.ColorUtils;
        if (length5 - i9 < 4) {
            this.ColorUtilsCompanion.write(bArr9, 0, i9);
            this.ColorUtils = 0;
        }
        byte[] bArr10 = this.IsEnabledMessageCompanion;
        int i10 = this.ColorUtils;
        bArr10[i10] = (byte) ((p0 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
        bArr10[i10 + 1] = (byte) (((p0 >> '\f') & 63) | 128);
        bArr10[i10 + 2] = (byte) (((p0 >> 6) & 63) | 128);
        this.ColorUtils = i10 + 4;
        bArr10[i10 + 3] = (byte) ((p0 & '?') | 128);
    }

    @Override // kotlinx.serialization.json.internal.JsonWriter
    public final void FlutterError(String p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        int length = p0.length();
        IsEnabledMessageCompanion(0, length);
        p0.getChars(0, length, this.IsEnabledMessage, 0);
        FlutterError(this.IsEnabledMessage, length);
    }

    @Override // kotlinx.serialization.json.internal.JsonWriter
    public final void IsEnabledMessage(String p0) throws IOException {
        byte b;
        int length;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion(0, p0.length() + 2);
        char[] cArr = this.IsEnabledMessage;
        cArr[0] = '\"';
        int length2 = p0.length();
        p0.getChars(0, length2, cArr, 1);
        int i = length2 + 1;
        int i2 = 1;
        while (i2 < i) {
            char c = cArr[i2];
            if (c < StringOpsKt.FlutterError().length && StringOpsKt.FlutterError()[c] != 0) {
                int length3 = p0.length();
                for (int i3 = i2 - 1; i3 < length3; i3++) {
                    int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2, 2);
                    char cCharAt = p0.charAt(i3);
                    if (cCharAt >= StringOpsKt.FlutterError().length || (b = StringOpsKt.FlutterError()[cCharAt]) == 0) {
                        this.IsEnabledMessage[iIsEnabledMessageCompanion] = cCharAt;
                        i2 = iIsEnabledMessageCompanion + 1;
                    } else {
                        if (b == 1) {
                            String str = StringOpsKt.IsEnabledMessageCompanion()[cCharAt];
                            Intrinsics.checkNotNull(str);
                            int iIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(iIsEnabledMessageCompanion, str.length());
                            str.getChars(0, str.length(), this.IsEnabledMessage, iIsEnabledMessageCompanion2);
                            length = iIsEnabledMessageCompanion2 + str.length();
                        } else {
                            char[] cArr2 = this.IsEnabledMessage;
                            cArr2[iIsEnabledMessageCompanion] = '\\';
                            cArr2[iIsEnabledMessageCompanion + 1] = (char) b;
                            length = iIsEnabledMessageCompanion + 2;
                        }
                        i2 = length;
                    }
                }
                IsEnabledMessageCompanion(i2, 1);
                char[] cArr3 = this.IsEnabledMessage;
                cArr3[i2] = '\"';
                FlutterError(cArr3, i2 + 1);
                this.ColorUtilsCompanion.write(this.IsEnabledMessageCompanion, 0, this.ColorUtils);
                this.ColorUtils = 0;
                return;
            }
            i2++;
        }
        cArr[i] = '\"';
        FlutterError(cArr, length2 + 2);
        this.ColorUtilsCompanion.write(this.IsEnabledMessageCompanion, 0, this.ColorUtils);
        this.ColorUtils = 0;
    }

    private final int IsEnabledMessageCompanion(int p0, int p1) {
        int i = p1 + p0;
        char[] cArr = this.IsEnabledMessage;
        if (cArr.length <= i) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, RangesKt.coerceAtLeast(i, p0 * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "");
            this.IsEnabledMessage = cArrCopyOf;
        }
        return p0;
    }

    private final void FlutterError(char[] p0, int p1) throws IOException {
        if (p1 < 0) {
            throw new IllegalArgumentException("count < 0".toString());
        }
        if (p1 > p0.length) {
            StringBuilder sb = new StringBuilder("count > string.length: ");
            sb.append(p1);
            sb.append(" > ");
            sb.append(p0.length);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int i = 0;
        while (i < p1) {
            char c = p0[i];
            if (c < 128) {
                byte[] bArr = this.IsEnabledMessageCompanion;
                int length = bArr.length;
                int i2 = this.ColorUtils;
                if (length - i2 <= 0) {
                    this.ColorUtilsCompanion.write(bArr, 0, i2);
                    this.ColorUtils = 0;
                }
                byte[] bArr2 = this.IsEnabledMessageCompanion;
                int i3 = this.ColorUtils;
                int i4 = i3 + 1;
                this.ColorUtils = i4;
                bArr2[i3] = (byte) c;
                i++;
                int iMin = Math.min(p1, (bArr2.length - i4) + i);
                while (i < iMin) {
                    char c2 = p0[i];
                    if (c2 < 128) {
                        byte[] bArr3 = this.IsEnabledMessageCompanion;
                        int i5 = this.ColorUtils;
                        this.ColorUtils = i5 + 1;
                        bArr3[i5] = (byte) c2;
                        i++;
                    }
                }
            } else {
                if (c < 2048) {
                    byte[] bArr4 = this.IsEnabledMessageCompanion;
                    int length2 = bArr4.length;
                    int i6 = this.ColorUtils;
                    if (length2 - i6 < 2) {
                        this.ColorUtilsCompanion.write(bArr4, 0, i6);
                        this.ColorUtils = 0;
                    }
                    byte[] bArr5 = this.IsEnabledMessageCompanion;
                    int i7 = this.ColorUtils;
                    bArr5[i7] = (byte) ((c >> 6) | 192);
                    this.ColorUtils = i7 + 2;
                    bArr5[i7 + 1] = (byte) ((c & '?') | 128);
                } else if (c >= 55296 && c <= 57343) {
                    int i8 = i + 1;
                    char c3 = i8 < p1 ? p0[i8] : (char) 0;
                    if (c > 56319 || 56320 > c3 || c3 >= 57344) {
                        byte[] bArr6 = this.IsEnabledMessageCompanion;
                        int length3 = bArr6.length;
                        int i9 = this.ColorUtils;
                        if (length3 - i9 <= 0) {
                            this.ColorUtilsCompanion.write(bArr6, 0, i9);
                            this.ColorUtils = 0;
                        }
                        byte[] bArr7 = this.IsEnabledMessageCompanion;
                        int i10 = this.ColorUtils;
                        this.ColorUtils = i10 + 1;
                        bArr7[i10] = 63;
                        i = i8;
                    } else {
                        int i11 = (((c & 1023) << 10) | (c3 & 1023)) + C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        byte[] bArr8 = this.IsEnabledMessageCompanion;
                        int length4 = bArr8.length;
                        int i12 = this.ColorUtils;
                        if (length4 - i12 < 4) {
                            this.ColorUtilsCompanion.write(bArr8, 0, i12);
                            this.ColorUtils = 0;
                        }
                        byte[] bArr9 = this.IsEnabledMessageCompanion;
                        int i13 = this.ColorUtils;
                        bArr9[i13] = (byte) ((i11 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        bArr9[i13 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                        bArr9[i13 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                        this.ColorUtils = i13 + 4;
                        bArr9[i13 + 3] = (byte) ((i11 & 63) | 128);
                        i += 2;
                    }
                } else {
                    byte[] bArr10 = this.IsEnabledMessageCompanion;
                    int length5 = bArr10.length;
                    int i14 = this.ColorUtils;
                    if (length5 - i14 < 3) {
                        this.ColorUtilsCompanion.write(bArr10, 0, i14);
                        this.ColorUtils = 0;
                    }
                    byte[] bArr11 = this.IsEnabledMessageCompanion;
                    int i15 = this.ColorUtils;
                    bArr11[i15] = (byte) ((c >> '\f') | 224);
                    bArr11[i15 + 1] = (byte) ((63 & (c >> 6)) | 128);
                    this.ColorUtils = i15 + 3;
                    bArr11[i15 + 2] = (byte) ((c & '?') | 128);
                }
                i++;
            }
        }
    }
}
