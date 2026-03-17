package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\n\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013"}, d2 = {"Landroidx/compose/ui/text/input/GapBuffer;", "", "", "p0", "", "p1", "p2", "<init>", "([CII)V", "", "IsEnabledMessageCompanion", "(I)C", "", "", "ColorUtils", "(IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "[C", "I", "IsEnabledMessage", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class GapBuffer {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int FlutterError;
    char[] IsEnabledMessageCompanion;

    public GapBuffer(char[] cArr, int i, int i2) {
        this.IsEnabledMessage = cArr.length;
        this.IsEnabledMessageCompanion = cArr;
        this.ColorUtilsCompanion = i;
        this.FlutterError = i2;
    }

    public final char IsEnabledMessageCompanion(int p0) {
        int i = this.ColorUtilsCompanion;
        if (p0 < i) {
            return this.IsEnabledMessageCompanion[p0];
        }
        return this.IsEnabledMessageCompanion[(p0 - i) + this.FlutterError];
    }

    public final void ColorUtils(int p0, int p1, String p2) {
        int length = p2.length() - (p1 - p0);
        int i = this.FlutterError;
        int i2 = this.ColorUtilsCompanion;
        if (length > i - i2) {
            int i3 = i - i2;
            int i4 = this.IsEnabledMessage;
            do {
                i4 *= 2;
            } while (i4 - this.IsEnabledMessage < length - i3);
            char[] cArr = new char[i4];
            ArraysKt.copyInto(this.IsEnabledMessageCompanion, cArr, 0, 0, this.ColorUtilsCompanion);
            int i5 = this.IsEnabledMessage;
            int i6 = this.FlutterError;
            int i7 = i5 - i6;
            int i8 = i4 - i7;
            ArraysKt.copyInto(this.IsEnabledMessageCompanion, cArr, i8, i6, i7 + i6);
            this.IsEnabledMessageCompanion = cArr;
            this.IsEnabledMessage = i4;
            this.FlutterError = i8;
        }
        int i9 = this.ColorUtilsCompanion;
        if (p0 < i9 && p1 <= i9) {
            int i10 = i9 - p1;
            char[] cArr2 = this.IsEnabledMessageCompanion;
            ArraysKt.copyInto(cArr2, cArr2, this.FlutterError - i10, p1, i9);
            this.ColorUtilsCompanion = p0;
            this.FlutterError -= i10;
        } else if (p0 < i9 && p1 >= i9) {
            this.FlutterError = p1 + (this.FlutterError - i9);
            this.ColorUtilsCompanion = p0;
        } else {
            int i11 = this.FlutterError;
            int i12 = p0 + (i11 - i9);
            char[] cArr3 = this.IsEnabledMessageCompanion;
            ArraysKt.copyInto(cArr3, cArr3, i9, i11, i12);
            this.ColorUtilsCompanion += i12 - i11;
            this.FlutterError = p1 + (i11 - i9);
        }
        GapBuffer_jvmKt.ColorUtils(p2, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, 0, p2.length());
        this.ColorUtilsCompanion += p2.length();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) sb);
        return sb.toString();
    }
}
