package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rJ%\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\rJ\u001d\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0013\u001a\u00020\u00178\u0007¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0011\u0010\u001aR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u001bR\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n8\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n8\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u0011\u001a\u00020\u001d8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR$\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n8\u0007@CX\u0087\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u001c\"\u0004\b\f\u0010\u001fR$\u0010 \u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n8\u0007@CX\u0087\u000e¢\u0006\f\n\u0004\b \u0010\u001c\"\u0004\b\u0013\u0010\u001f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/EditingBuffer;", "", "", "p0", "Landroidx/compose/ui/text/TextRange;", "p1", "<init>", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/text/AnnotatedString;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "IsEnabledMessageCompanion", "(II)V", "IsEnabledMessage", "", "p2", "ColorUtils", "(IILjava/lang/CharSequence;)V", "FlutterError", "ColorUtilsCompanion", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text2/input/internal/ChangeTracker;", "Messages_gKt", "Landroidx/compose/foundation/text2/input/internal/ChangeTracker;", "()Landroidx/compose/foundation/text2/input/internal/ChangeTracker;", "()Landroidx/compose/ui/text/TextRange;", "I", "Landroidx/compose/foundation/text2/input/internal/PartialGapBuffer;", "Landroidx/compose/foundation/text2/input/internal/PartialGapBuffer;", "(I)V", "WakelockPlusApiCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EditingBuffer {
    public static final int IsEnabledMessage = 8;
    public final PartialGapBuffer ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ChangeTracker FlutterError;
    public int WakelockPlusApiCompanion;

    private EditingBuffer(AnnotatedString annotatedString, long j) {
        this.ColorUtils = new PartialGapBuffer(annotatedString.getColorUtils());
        this.FlutterError = new ChangeTracker(null, 1, null);
        this.WakelockPlusApiCompanion = TextRange.Messages_gKt(j);
        this.Messages_gKt = TextRange.IsEnabledMessage(j);
        this.IsEnabledMessage = -1;
        this.ColorUtilsCompanion = -1;
        IsEnabledMessageCompanion(TextRange.Messages_gKt(j), TextRange.IsEnabledMessage(j));
    }

    public final void FlutterError(int i) {
        if (i >= 0) {
            this.WakelockPlusApiCompanion = i;
        } else {
            StringBuilder sb = new StringBuilder("Cannot set selectionStart to a negative value: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    public final void IsEnabledMessageCompanion(int i) {
        if (i >= 0) {
            this.Messages_gKt = i;
        } else {
            StringBuilder sb = new StringBuilder("Cannot set selectionEnd to a negative value: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    private EditingBuffer(String str, long j) {
        this(new AnnotatedString(str, null, null, 6, null), j, (DefaultConstructorMarker) null);
    }

    public final void ColorUtils(int p0, int p1, CharSequence p2) {
        IsEnabledMessageCompanion(p0, p1);
        int iMin = Math.min(p0, p1);
        int iMax = Math.max(p0, p1);
        int i = 0;
        int i2 = iMin;
        while (i2 < iMax && i < p2.length() && p2.charAt(i) == this.ColorUtils.charAt(i2)) {
            i++;
            i2++;
        }
        int length = p2.length();
        int i3 = iMax;
        while (i3 > iMin && length > i && p2.charAt(length - 1) == this.ColorUtils.charAt(i3 - 1)) {
            length--;
            i3--;
        }
        this.FlutterError.IsEnabledMessageCompanion(i2, i3, length - i);
        this.ColorUtils.IsEnabledMessageCompanion(iMin, iMax, p2, 0, p2.length());
        FlutterError(p2.length() + iMin);
        IsEnabledMessageCompanion(iMin + p2.length());
        this.IsEnabledMessage = -1;
        this.ColorUtilsCompanion = -1;
    }

    public final void IsEnabledMessage(int p0, int p1) {
        IsEnabledMessageCompanion(p0, p1);
        long jFlutterError = TextRangeKt.FlutterError(p0, p1);
        this.FlutterError.IsEnabledMessageCompanion(p0, p1, 0);
        this.ColorUtils.IsEnabledMessageCompanion(TextRange.ToggleMessageCompanion(jFlutterError), TextRange.ToggleMessage(jFlutterError), str, 0, str.length());
        long jIsEnabledMessageCompanion = EditingBufferKt.IsEnabledMessageCompanion(TextRangeKt.FlutterError(this.WakelockPlusApiCompanion, this.Messages_gKt), jFlutterError);
        FlutterError(TextRange.Messages_gKt(jIsEnabledMessageCompanion));
        IsEnabledMessageCompanion(TextRange.IsEnabledMessage(jIsEnabledMessageCompanion));
        int i = this.IsEnabledMessage;
        if (i != -1) {
            long jIsEnabledMessageCompanion2 = EditingBufferKt.IsEnabledMessageCompanion(TextRangeKt.FlutterError(i, this.ColorUtilsCompanion), jFlutterError);
            if (!TextRange.ColorUtils(jIsEnabledMessageCompanion2)) {
                this.IsEnabledMessage = TextRange.ToggleMessageCompanion(jIsEnabledMessageCompanion2);
                this.ColorUtilsCompanion = TextRange.ToggleMessage(jIsEnabledMessageCompanion2);
            } else {
                this.IsEnabledMessage = -1;
                this.ColorUtilsCompanion = -1;
            }
        }
    }

    public final void ColorUtilsCompanion(int p0, int p1) {
        int iCoerceIn = RangesKt.coerceIn(p0, 0, this.ColorUtils.length());
        int iCoerceIn2 = RangesKt.coerceIn(p1, 0, this.ColorUtils.length());
        FlutterError(iCoerceIn);
        IsEnabledMessageCompanion(iCoerceIn2);
    }

    public final void FlutterError(int p0, int p1) {
        if (p0 < 0 || p0 > this.ColorUtils.length()) {
            StringBuilder sb = new StringBuilder("start (");
            sb.append(p0);
            sb.append(") offset is outside of text region ");
            sb.append(this.ColorUtils.length());
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (p1 < 0 || p1 > this.ColorUtils.length()) {
            StringBuilder sb2 = new StringBuilder("end (");
            sb2.append(p1);
            sb2.append(") offset is outside of text region ");
            sb2.append(this.ColorUtils.length());
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (p0 < p1) {
            this.IsEnabledMessage = p0;
            this.ColorUtilsCompanion = p1;
        } else {
            StringBuilder sb3 = new StringBuilder("Do not set reversed or empty range: ");
            sb3.append(p0);
            sb3.append(" > ");
            sb3.append(p1);
            throw new IllegalArgumentException(sb3.toString());
        }
    }

    public final String toString() {
        return this.ColorUtils.toString();
    }

    private final void IsEnabledMessageCompanion(int p0, int p1) {
        if (p0 < 0 || p0 > this.ColorUtils.length()) {
            StringBuilder sb = new StringBuilder("start (");
            sb.append(p0);
            sb.append(") offset is outside of text region ");
            sb.append(this.ColorUtils.length());
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (p1 < 0 || p1 > this.ColorUtils.length()) {
            StringBuilder sb2 = new StringBuilder("end (");
            sb2.append(p1);
            sb2.append(") offset is outside of text region ");
            sb2.append(this.ColorUtils.length());
            throw new IndexOutOfBoundsException(sb2.toString());
        }
    }

    public final TextRange IsEnabledMessage() {
        int i = this.IsEnabledMessage;
        if (i != -1) {
            return TextRange.ColorUtilsCompanion(TextRangeKt.FlutterError(i, this.ColorUtilsCompanion));
        }
        return null;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final ChangeTracker getFlutterError() {
        return this.FlutterError;
    }

    public /* synthetic */ EditingBuffer(String str, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j);
    }

    public /* synthetic */ EditingBuffer(AnnotatedString annotatedString, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, j);
    }
}
