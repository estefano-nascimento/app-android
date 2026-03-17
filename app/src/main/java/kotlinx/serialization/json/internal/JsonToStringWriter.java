package kotlinx.serialization.json.internal;

import java.util.Arrays;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\r\u0010\u0013J\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017"}, d2 = {"Lkotlinx/serialization/json/internal/JsonToStringWriter;", "Lkotlinx/serialization/json/internal/JsonWriter;", "<init>", "()V", "", "p0", "p1", "ColorUtils", "(II)I", "", "toString", "()Ljava/lang/String;", "", "FlutterError", "(Ljava/lang/String;)V", "", "IsEnabledMessage", "(C)V", "", "(J)V", "", "ColorUtilsCompanion", "[C", "I"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonToStringWriter implements JsonWriter {
    public static int ColorUtils;
    public static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public char[] ColorUtils = CharArrayPool.INSTANCE.IsEnabledMessageCompanion();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    @Override // kotlinx.serialization.json.internal.JsonWriter
    public final void FlutterError(long p0) {
        FlutterError(String.valueOf(p0));
    }

    @Override // kotlinx.serialization.json.internal.JsonWriter
    public final void IsEnabledMessage(char p0) {
        ColorUtils(this.ColorUtilsCompanion, 1);
        char[] cArr = this.ColorUtils;
        int i = this.ColorUtilsCompanion;
        this.ColorUtilsCompanion = i + 1;
        cArr[i] = p0;
    }

    @Override // kotlinx.serialization.json.internal.JsonWriter
    public final void FlutterError(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int length = p0.length();
        if (length == 0) {
            return;
        }
        ColorUtils(this.ColorUtilsCompanion, length);
        p0.getChars(0, p0.length(), this.ColorUtils, this.ColorUtilsCompanion);
        this.ColorUtilsCompanion += length;
    }

    @Override // kotlinx.serialization.json.internal.JsonWriter
    public final void IsEnabledMessage(String p0) {
        byte b;
        int length;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(this.ColorUtilsCompanion, p0.length() + 2);
        char[] cArr = this.ColorUtils;
        int i = this.ColorUtilsCompanion;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length2 = p0.length();
        p0.getChars(0, length2, cArr, i2);
        int i3 = length2 + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            if (c < StringOpsKt.FlutterError().length && StringOpsKt.FlutterError()[c] != 0) {
                int length3 = p0.length();
                for (int i5 = i4 - i2; i5 < length3; i5++) {
                    int iColorUtils = ColorUtils(i4, 2);
                    char cCharAt = p0.charAt(i5);
                    if (cCharAt >= StringOpsKt.FlutterError().length || (b = StringOpsKt.FlutterError()[cCharAt]) == 0) {
                        this.ColorUtils[iColorUtils] = cCharAt;
                        i4 = iColorUtils + 1;
                    } else {
                        if (b == 1) {
                            String str = StringOpsKt.IsEnabledMessageCompanion()[cCharAt];
                            Intrinsics.checkNotNull(str);
                            int iColorUtils2 = ColorUtils(iColorUtils, str.length());
                            str.getChars(0, str.length(), this.ColorUtils, iColorUtils2);
                            length = iColorUtils2 + str.length();
                            this.ColorUtilsCompanion = length;
                        } else {
                            char[] cArr2 = this.ColorUtils;
                            cArr2[iColorUtils] = '\\';
                            cArr2[iColorUtils + 1] = (char) b;
                            length = iColorUtils + 2;
                            this.ColorUtilsCompanion = length;
                        }
                        i4 = length;
                    }
                }
                int iColorUtils3 = ColorUtils(i4, 1);
                this.ColorUtils[iColorUtils3] = '\"';
                this.ColorUtilsCompanion = iColorUtils3 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        this.ColorUtilsCompanion = i3 + 1;
    }

    public final String toString() {
        return new String(this.ColorUtils, 0, this.ColorUtilsCompanion);
    }

    private final int ColorUtils(int p0, int p1) {
        int i = p1 + p0;
        char[] cArr = this.ColorUtils;
        if (cArr.length <= i) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, RangesKt.coerceAtLeast(i, p0 * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "");
            this.ColorUtils = cArrCopyOf;
        }
        return p0;
    }

    public static int IsEnabledMessage() {
        int i = IsEnabledMessage;
        int i2 = i % 7240537;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iNextInt = new Random().nextInt();
        ColorUtils = iNextInt;
        return iNextInt;
    }
}
