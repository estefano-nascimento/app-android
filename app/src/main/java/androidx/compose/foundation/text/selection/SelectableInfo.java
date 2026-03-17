package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00168G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u0011\u0010\u001bR\u001a\u0010\u001a\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u000e\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001a\u0010\"\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001a\u0010!\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b$\u0010%"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectableInfo;", "", "", "p0", "", "p1", "p2", "p3", "p4", "Landroidx/compose/ui/text/TextLayoutResult;", "p5", "<init>", "(JIIIILandroidx/compose/ui/text/TextLayoutResult;)V", "Landroidx/compose/foundation/text/selection/Selection;", "IsEnabledMessageCompanion", "(II)Landroidx/compose/foundation/text/selection/Selection;", "", "FlutterError", "(Landroidx/compose/foundation/text/selection/SelectableInfo;)Z", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text/selection/CrossStatus;", "ColorUtilsCompanion", "()Landroidx/compose/foundation/text/selection/CrossStatus;", "I", "ColorUtils", "()I", "Messages_gKt", "IsEnabledMessage", "J", "()J", "WakelockPlusApi", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/ui/text/TextLayoutResult;", "WakelockPlusApiCompanion", "()Landroidx/compose/ui/text/TextLayoutResult;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SelectableInfo {
    public static final int ColorUtils = TextLayoutResult.ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final TextLayoutResult ToggleMessageCompanion;
    private final int FlutterError;
    final long IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int ToggleMessage;

    public SelectableInfo(long j, int i, int i2, int i3, int i4, TextLayoutResult textLayoutResult) {
        this.IsEnabledMessage = j;
        this.ToggleMessage = i;
        this.ColorUtils = i2;
        this.IsEnabledMessageCompanion = i3;
        this.FlutterError = i4;
        this.ToggleMessageCompanion = textLayoutResult;
    }

    public final CrossStatus ColorUtilsCompanion() {
        int i = this.ColorUtils;
        int i2 = this.IsEnabledMessageCompanion;
        if (i < i2) {
            return CrossStatus.NOT_CROSSED;
        }
        if (i > i2) {
            return CrossStatus.CROSSED;
        }
        return CrossStatus.COLLAPSED;
    }

    public final boolean FlutterError(SelectableInfo p0) {
        return (this.IsEnabledMessage == p0.IsEnabledMessage && this.ColorUtils == p0.ColorUtils && this.IsEnabledMessageCompanion == p0.IsEnabledMessageCompanion) ? false : true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionInfo(id=");
        sb.append(this.IsEnabledMessage);
        sb.append(", range=(");
        sb.append(this.ColorUtils);
        sb.append('-');
        sb.append(SelectionLayoutKt.IsEnabledMessage(this.ToggleMessageCompanion, this.ColorUtils));
        sb.append(',');
        sb.append(this.IsEnabledMessageCompanion);
        sb.append('-');
        sb.append(SelectionLayoutKt.IsEnabledMessage(this.ToggleMessageCompanion, this.IsEnabledMessageCompanion));
        sb.append("), prevOffset=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    public final Selection IsEnabledMessageCompanion(int p0, int p1) {
        return new Selection(new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(this.ToggleMessageCompanion, p0), p0, this.IsEnabledMessage), new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(this.ToggleMessageCompanion, p1), p1, this.IsEnabledMessage), p0 > p1);
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final TextLayoutResult getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final int getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
