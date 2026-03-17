package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048AX\u0080\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u001e\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b8\u0001@CX\u0081\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0015\"\u0004\b\u0010\u0010\u0019R$\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b8\u0001@CX\u0081\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0015\"\u0004\b\u0011\u0010\u0019\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/input/EditingBuffer;", "", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextRange;", "p1", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "ColorUtilsCompanion", "(II)V", "", "p2", "IsEnabledMessage", "(IILjava/lang/String;)V", "IsEnabledMessageCompanion", "FlutterError", "toString", "()Ljava/lang/String;", "()Landroidx/compose/ui/text/TextRange;", "I", "ColorUtils", "Landroidx/compose/ui/text/input/PartialGapBuffer;", "Landroidx/compose/ui/text/input/PartialGapBuffer;", "(I)V", "ToggleMessage", "Messages_gKt", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EditingBuffer {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final PartialGapBuffer FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    int Messages_gKt;
    public static final int ColorUtils = 8;

    private EditingBuffer(AnnotatedString annotatedString, long j) {
        this.FlutterError = new PartialGapBuffer(annotatedString.getColorUtils());
        this.Messages_gKt = TextRange.ToggleMessageCompanion(j);
        this.IsEnabledMessage = TextRange.ToggleMessage(j);
        this.ColorUtilsCompanion = -1;
        this.ColorUtils = -1;
        int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(j);
        int iToggleMessage = TextRange.ToggleMessage(j);
        if (iToggleMessageCompanion < 0 || iToggleMessageCompanion > annotatedString.length()) {
            StringBuilder sb = new StringBuilder("start (");
            sb.append(iToggleMessageCompanion);
            sb.append(") offset is outside of text region ");
            sb.append(annotatedString.length());
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (iToggleMessage < 0 || iToggleMessage > annotatedString.length()) {
            StringBuilder sb2 = new StringBuilder("end (");
            sb2.append(iToggleMessage);
            sb2.append(") offset is outside of text region ");
            sb2.append(annotatedString.length());
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (iToggleMessageCompanion <= iToggleMessage) {
            return;
        }
        StringBuilder sb3 = new StringBuilder("Do not set reversed range: ");
        sb3.append(iToggleMessageCompanion);
        sb3.append(" > ");
        sb3.append(iToggleMessage);
        throw new IllegalArgumentException(sb3.toString());
    }

    private final void FlutterError(int i) {
        if (i >= 0) {
            this.Messages_gKt = i;
        } else {
            StringBuilder sb = new StringBuilder("Cannot set selectionStart to a negative value: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    private final void IsEnabledMessageCompanion(int i) {
        if (i >= 0) {
            this.IsEnabledMessage = i;
        } else {
            StringBuilder sb = new StringBuilder("Cannot set selectionEnd to a negative value: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    public final void IsEnabledMessage(int p0, int p1, String p2) {
        if (p0 < 0 || p0 > this.FlutterError.IsEnabledMessage()) {
            StringBuilder sb = new StringBuilder("start (");
            sb.append(p0);
            sb.append(") offset is outside of text region ");
            sb.append(this.FlutterError.IsEnabledMessage());
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (p1 < 0 || p1 > this.FlutterError.IsEnabledMessage()) {
            StringBuilder sb2 = new StringBuilder("end (");
            sb2.append(p1);
            sb2.append(") offset is outside of text region ");
            sb2.append(this.FlutterError.IsEnabledMessage());
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (p0 > p1) {
            StringBuilder sb3 = new StringBuilder("Do not set reversed range: ");
            sb3.append(p0);
            sb3.append(" > ");
            sb3.append(p1);
            throw new IllegalArgumentException(sb3.toString());
        }
        this.FlutterError.FlutterError(p0, p1, p2);
        FlutterError(p2.length() + p0);
        IsEnabledMessageCompanion(p0 + p2.length());
        this.ColorUtilsCompanion = -1;
        this.ColorUtils = -1;
    }

    public final void ColorUtilsCompanion(int p0, int p1) {
        long jFlutterError = TextRangeKt.FlutterError(p0, p1);
        this.FlutterError.FlutterError(p0, p1, "");
        long jIsEnabledMessage = EditingBufferKt.IsEnabledMessage(TextRangeKt.FlutterError(this.Messages_gKt, this.IsEnabledMessage), jFlutterError);
        FlutterError(TextRange.ToggleMessageCompanion(jIsEnabledMessage));
        IsEnabledMessageCompanion(TextRange.ToggleMessage(jIsEnabledMessage));
        int i = this.ColorUtilsCompanion;
        if (i != -1) {
            long jIsEnabledMessage2 = EditingBufferKt.IsEnabledMessage(TextRangeKt.FlutterError(i, this.ColorUtils), jFlutterError);
            if (!TextRange.ColorUtils(jIsEnabledMessage2)) {
                this.ColorUtilsCompanion = TextRange.ToggleMessageCompanion(jIsEnabledMessage2);
                this.ColorUtils = TextRange.ToggleMessage(jIsEnabledMessage2);
            } else {
                this.ColorUtilsCompanion = -1;
                this.ColorUtils = -1;
            }
        }
    }

    public final void FlutterError(int p0, int p1) {
        if (p0 < 0 || p0 > this.FlutterError.IsEnabledMessage()) {
            StringBuilder sb = new StringBuilder("start (");
            sb.append(p0);
            sb.append(") offset is outside of text region ");
            sb.append(this.FlutterError.IsEnabledMessage());
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (p1 < 0 || p1 > this.FlutterError.IsEnabledMessage()) {
            StringBuilder sb2 = new StringBuilder("end (");
            sb2.append(p1);
            sb2.append(") offset is outside of text region ");
            sb2.append(this.FlutterError.IsEnabledMessage());
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (p0 > p1) {
            StringBuilder sb3 = new StringBuilder("Do not set reversed range: ");
            sb3.append(p0);
            sb3.append(" > ");
            sb3.append(p1);
            throw new IllegalArgumentException(sb3.toString());
        }
        FlutterError(p0);
        IsEnabledMessageCompanion(p1);
    }

    public final void IsEnabledMessageCompanion(int p0, int p1) {
        if (p0 < 0 || p0 > this.FlutterError.IsEnabledMessage()) {
            StringBuilder sb = new StringBuilder("start (");
            sb.append(p0);
            sb.append(") offset is outside of text region ");
            sb.append(this.FlutterError.IsEnabledMessage());
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (p1 < 0 || p1 > this.FlutterError.IsEnabledMessage()) {
            StringBuilder sb2 = new StringBuilder("end (");
            sb2.append(p1);
            sb2.append(") offset is outside of text region ");
            sb2.append(this.FlutterError.IsEnabledMessage());
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (p0 < p1) {
            this.ColorUtilsCompanion = p0;
            this.ColorUtils = p1;
        } else {
            StringBuilder sb3 = new StringBuilder("Do not set reversed or empty range: ");
            sb3.append(p0);
            sb3.append(" > ");
            sb3.append(p1);
            throw new IllegalArgumentException(sb3.toString());
        }
    }

    public final String toString() {
        return this.FlutterError.toString();
    }

    public final TextRange IsEnabledMessageCompanion() {
        int i = this.ColorUtilsCompanion;
        if (i != -1) {
            return TextRange.ColorUtilsCompanion(TextRangeKt.FlutterError(i, this.ColorUtils));
        }
        return null;
    }

    public /* synthetic */ EditingBuffer(AnnotatedString annotatedString, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, j);
    }
}
