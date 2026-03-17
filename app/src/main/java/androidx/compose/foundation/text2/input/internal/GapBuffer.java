package androidx.compose.foundation.text2.input.internal;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/GapBuffer;", "", "", "p0", "", "p1", "p2", "<init>", "([CII)V", "", "p3", "p4", "", "ColorUtils", "(IILjava/lang/CharSequence;II)V", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "[C", "IsEnabledMessage", "I", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class GapBuffer {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int ColorUtilsCompanion;
    int FlutterError;
    int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    char[] ColorUtils;

    public GapBuffer(char[] cArr, int i, int i2) {
        this.IsEnabledMessage = cArr.length;
        this.ColorUtils = cArr;
        this.ColorUtilsCompanion = i;
        this.FlutterError = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) sb);
        return sb.toString();
    }

    public final void ColorUtils(int p0, int p1, CharSequence p2, int p3, int p4) {
        int i = p4 - p3;
        int i2 = i - (p1 - p0);
        int i3 = this.FlutterError;
        int i4 = this.ColorUtilsCompanion;
        if (i2 > i3 - i4) {
            int i5 = i3 - i4;
            int i6 = this.IsEnabledMessage;
            do {
                i6 *= 2;
            } while (i6 - this.IsEnabledMessage < i2 - i5);
            char[] cArr = new char[i6];
            ArraysKt.copyInto(this.ColorUtils, cArr, 0, 0, this.ColorUtilsCompanion);
            int i7 = this.IsEnabledMessage;
            int i8 = this.FlutterError;
            int i9 = i7 - i8;
            int i10 = i6 - i9;
            ArraysKt.copyInto(this.ColorUtils, cArr, i10, i8, i9 + i8);
            this.ColorUtils = cArr;
            this.IsEnabledMessage = i6;
            this.FlutterError = i10;
        }
        int i11 = this.ColorUtilsCompanion;
        if (p0 < i11 && p1 <= i11) {
            int i12 = i11 - p1;
            char[] cArr2 = this.ColorUtils;
            ArraysKt.copyInto(cArr2, cArr2, this.FlutterError - i12, p1, i11);
            this.ColorUtilsCompanion = p0;
            this.FlutterError -= i12;
        } else if (p0 < i11 && p1 >= i11) {
            this.FlutterError = p1 + (this.FlutterError - i11);
            this.ColorUtilsCompanion = p0;
        } else {
            int i13 = this.FlutterError;
            int i14 = p0 + (i13 - i11);
            char[] cArr3 = this.ColorUtils;
            ArraysKt.copyInto(cArr3, cArr3, i11, i13, i14);
            this.ColorUtilsCompanion += i14 - i13;
            this.FlutterError = p1 + (i13 - i11);
        }
        ToCharArray_androidKt.IsEnabledMessageCompanion(p2, this.ColorUtils, this.ColorUtilsCompanion, p3, p4);
        this.ColorUtilsCompanion += i;
    }
}
