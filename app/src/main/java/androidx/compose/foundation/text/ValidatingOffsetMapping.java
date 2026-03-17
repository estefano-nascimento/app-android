package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.OffsetMapping;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e"}, d2 = {"Landroidx/compose/foundation/text/ValidatingOffsetMapping;", "Landroidx/compose/ui/text/input/OffsetMapping;", "p0", "", "p1", "p2", "<init>", "(Landroidx/compose/ui/text/input/OffsetMapping;II)V", "IsEnabledMessageCompanion", "(I)I", "IsEnabledMessage", "ColorUtilsCompanion", "Landroidx/compose/ui/text/input/OffsetMapping;", "FlutterError", "I", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ValidatingOffsetMapping implements OffsetMapping {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;
    private final OffsetMapping ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    public ValidatingOffsetMapping(OffsetMapping offsetMapping, int i, int i2) {
        this.ColorUtilsCompanion = offsetMapping;
        this.ColorUtils = i;
        this.IsEnabledMessage = i2;
    }

    @Override // androidx.compose.ui.text.input.OffsetMapping
    public final int IsEnabledMessageCompanion(int p0) {
        int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
        if (iIsEnabledMessageCompanion >= 0 && iIsEnabledMessageCompanion <= this.IsEnabledMessage) {
            return iIsEnabledMessageCompanion;
        }
        StringBuilder sb = new StringBuilder("OffsetMapping.originalToTransformed returned invalid mapping: ");
        sb.append(p0);
        sb.append(" -> ");
        sb.append(iIsEnabledMessageCompanion);
        sb.append(" is not in range of transformed text [0, ");
        sb.append(this.IsEnabledMessage);
        sb.append(']');
        throw new IllegalStateException(sb.toString().toString());
    }

    @Override // androidx.compose.ui.text.input.OffsetMapping
    public final int IsEnabledMessage(int p0) {
        int iIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(p0);
        if (iIsEnabledMessage >= 0 && iIsEnabledMessage <= this.ColorUtils) {
            return iIsEnabledMessage;
        }
        StringBuilder sb = new StringBuilder("OffsetMapping.transformedToOriginal returned invalid mapping: ");
        sb.append(p0);
        sb.append(" -> ");
        sb.append(iIsEnabledMessage);
        sb.append(" is not in range of original text [0, ");
        sb.append(this.ColorUtils);
        sb.append(']');
        throw new IllegalStateException(sb.toString().toString());
    }
}
