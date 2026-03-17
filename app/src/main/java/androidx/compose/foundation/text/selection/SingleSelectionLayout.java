package androidx.compose.foundation.text.selection;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u0000 ,2\u00020\u0001:\u0001,B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u00020\u00122\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u000f\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0014\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u001dR\u0014\u0010\u000f\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0014\u0010\u001fR\u0014\u0010\u001a\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001dR\u0014\u0010\"\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u001a\u0010$\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010(\u001a\u0004\u0018\u00010\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b\"\u0010'R\u0014\u0010)\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001fR\u0014\u0010*\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001dR\u001a\u0010+\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b*\u0010\u001f"}, d2 = {"Landroidx/compose/foundation/text/selection/SingleSelectionLayout;", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "", "p0", "", "p1", "p2", "Landroidx/compose/foundation/text/selection/Selection;", "p3", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "p4", "<init>", "(ZIILandroidx/compose/foundation/text/selection/Selection;Landroidx/compose/foundation/text/selection/SelectableInfo;)V", "", "", "ColorUtilsCompanion", "(Landroidx/compose/foundation/text/selection/Selection;)Ljava/util/Map;", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "(Landroidx/compose/foundation/text/selection/SelectionLayout;)Z", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text/selection/CrossStatus;", "ColorUtils", "()Landroidx/compose/foundation/text/selection/CrossStatus;", "IsEnabledMessageCompanion", "()Landroidx/compose/foundation/text/selection/SelectableInfo;", "I", "()I", "FlutterError", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "Messages_gKt", "Z", "WakelockPlusApiCompanion", "()Z", "Landroidx/compose/foundation/text/selection/Selection;", "()Landroidx/compose/foundation/text/selection/Selection;", "ToggleMessageCompanion", "WakelockPlusApi", "ToggleMessage", "ArtificialStackFrames", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SingleSelectionLayout implements SelectionLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SelectableInfo Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Selection ToggleMessageCompanion;

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final void ColorUtilsCompanion(Function1<? super SelectableInfo, Unit> p0) {
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final int ToggleMessageCompanion() {
        return 1;
    }

    public SingleSelectionLayout(boolean z, int i, int i2, Selection selection, SelectableInfo selectableInfo) {
        this.WakelockPlusApiCompanion = z;
        this.ArtificialStackFrames = i;
        this.FlutterError = i2;
        this.ToggleMessageCompanion = selection;
        this.Messages_gKt = selectableInfo;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final CrossStatus ColorUtils() {
        return this.Messages_gKt.ColorUtilsCompanion();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final boolean IsEnabledMessage(SelectionLayout p0) {
        if (getToggleMessageCompanion() != null && p0 != null && (p0 instanceof SingleSelectionLayout)) {
            SingleSelectionLayout singleSelectionLayout = (SingleSelectionLayout) p0;
            if (getWakelockPlusApiCompanion() == singleSelectionLayout.getWakelockPlusApiCompanion() && !this.Messages_gKt.FlutterError(singleSelectionLayout.Messages_gKt)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final Map<Long, Selection> ColorUtilsCompanion(Selection p0) {
        if ((!p0.getIsEnabledMessageCompanion() || p0.getFlutterError().getColorUtilsCompanion() < p0.getColorUtilsCompanion().getColorUtilsCompanion()) && (p0.getIsEnabledMessageCompanion() || p0.getFlutterError().getColorUtilsCompanion() > p0.getColorUtilsCompanion().getColorUtilsCompanion())) {
            StringBuilder sb = new StringBuilder("unexpectedly miss-crossed selection: ");
            sb.append(p0);
            throw new IllegalStateException(sb.toString().toString());
        }
        return MapsKt.mapOf(TuplesKt.to(Long.valueOf(this.Messages_gKt.getIsEnabledMessage()), p0));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SingleSelectionLayout(isStartHandle=");
        sb.append(getWakelockPlusApiCompanion());
        sb.append(", crossed=");
        sb.append(this.Messages_gKt.ColorUtilsCompanion());
        sb.append(", info=\n\t");
        sb.append(this.Messages_gKt);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final boolean getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo WakelockPlusApi() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final Selection getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo FlutterError() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo IsEnabledMessageCompanion() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final SelectableInfo getMessages_gKt() {
        return this.Messages_gKt;
    }
}
