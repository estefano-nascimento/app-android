package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/ui/layout/OuterPlacementScope;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Landroidx/compose/ui/node/Owner;", "p0", "<init>", "(Landroidx/compose/ui/node/Owner;)V", "ColorUtils", "Landroidx/compose/ui/node/Owner;", "Landroidx/compose/ui/unit/LayoutDirection;", "FlutterError", "()Landroidx/compose/ui/unit/LayoutDirection;", "", "IsEnabledMessageCompanion", "()I", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class OuterPlacementScope extends Placeable.PlacementScope {
    private final Owner ColorUtils;

    public OuterPlacementScope(Owner owner) {
        this.ColorUtils = owner;
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    protected final int getFlutterError() {
        return this.ColorUtils.getINotificationSideChannel_Parcel().ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt;
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    /* JADX INFO: renamed from: FlutterError */
    protected final LayoutDirection getColorUtilsCompanion() {
        return this.ColorUtils.WakelockPlusApiCodec();
    }
}
