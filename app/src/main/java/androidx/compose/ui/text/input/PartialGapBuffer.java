package androidx.compose.ui.text.input;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0011\u0010\b\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0017R\u0016\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018"}, d2 = {"Landroidx/compose/ui/text/input/PartialGapBuffer;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "IsEnabledMessage", "(I)C", "p1", "p2", "", "FlutterError", "(IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "I", "IsEnabledMessageCompanion", "ColorUtils", "Landroidx/compose/ui/text/input/GapBuffer;", "Landroidx/compose/ui/text/input/GapBuffer;", "ColorUtilsCompanion", "()I", "Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PartialGapBuffer {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private GapBuffer ColorUtilsCompanion;
    public static final int ColorUtilsCompanion = 8;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtils = -1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion = -1;

    public PartialGapBuffer(String str) {
        this.FlutterError = str;
    }

    public final int IsEnabledMessage() {
        GapBuffer gapBuffer = this.ColorUtilsCompanion;
        if (gapBuffer == null) {
            return this.FlutterError.length();
        }
        return (this.FlutterError.length() - (this.IsEnabledMessageCompanion - this.ColorUtils)) + (gapBuffer.IsEnabledMessage - (gapBuffer.FlutterError - gapBuffer.ColorUtilsCompanion));
    }

    public final void FlutterError(int p0, int p1, String p2) {
        while (p0 <= p1) {
            if (p0 < 0) {
                StringBuilder sb = new StringBuilder("start must be non-negative, but was ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            GapBuffer gapBuffer = this.ColorUtilsCompanion;
            if (gapBuffer == null) {
                int iMax = Math.max(255, p2.length() + 128);
                char[] cArr = new char[iMax];
                int iMin = Math.min(p0, 64);
                int iMin2 = Math.min(this.FlutterError.length() - p1, 64);
                int i = p0 - iMin;
                GapBuffer_jvmKt.ColorUtils(this.FlutterError, cArr, 0, i, p0);
                int i2 = iMax - iMin2;
                int i3 = iMin2 + p1;
                GapBuffer_jvmKt.ColorUtils(this.FlutterError, cArr, i2, p1, i3);
                GapBuffer_jvmKt.ColorUtils(p2, cArr, iMin, 0, p2.length());
                this.ColorUtilsCompanion = new GapBuffer(cArr, iMin + p2.length(), i2);
                this.ColorUtils = i;
                this.IsEnabledMessageCompanion = i3;
                return;
            }
            int i4 = this.ColorUtils;
            int i5 = p0 - i4;
            int i6 = p1 - i4;
            if (i5 < 0 || i6 > gapBuffer.IsEnabledMessage - (gapBuffer.FlutterError - gapBuffer.ColorUtilsCompanion)) {
                this.FlutterError = toString();
                this.ColorUtilsCompanion = null;
                this.ColorUtils = -1;
                this.IsEnabledMessageCompanion = -1;
            } else {
                gapBuffer.ColorUtils(i5, i6, p2);
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder("start index must be less than or equal to end index: ");
        sb2.append(p0);
        sb2.append(" > ");
        sb2.append(p1);
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    public final char IsEnabledMessage(int p0) {
        GapBuffer gapBuffer = this.ColorUtilsCompanion;
        if (gapBuffer == null) {
            return this.FlutterError.charAt(p0);
        }
        if (p0 < this.ColorUtils) {
            return this.FlutterError.charAt(p0);
        }
        int i = gapBuffer.IsEnabledMessage - (gapBuffer.FlutterError - gapBuffer.ColorUtilsCompanion);
        int i2 = this.ColorUtils;
        if (p0 < i + i2) {
            return gapBuffer.IsEnabledMessageCompanion(p0 - i2);
        }
        return this.FlutterError.charAt(p0 - ((i - this.IsEnabledMessageCompanion) + i2));
    }

    public final String toString() {
        GapBuffer gapBuffer = this.ColorUtilsCompanion;
        if (gapBuffer == null) {
            return this.FlutterError;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) this.FlutterError, 0, this.ColorUtils);
        sb.append(gapBuffer.IsEnabledMessageCompanion, 0, gapBuffer.ColorUtilsCompanion);
        char[] cArr = gapBuffer.IsEnabledMessageCompanion;
        int i = gapBuffer.FlutterError;
        sb.append(cArr, i, gapBuffer.IsEnabledMessage - i);
        String str = this.FlutterError;
        sb.append((CharSequence) str, this.IsEnabledMessageCompanion, str.length());
        return sb.toString();
    }
}
