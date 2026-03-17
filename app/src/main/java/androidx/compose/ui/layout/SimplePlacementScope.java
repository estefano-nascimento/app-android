package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\u00020\u00048\u0015X\u0094\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\n\u001a\u00020\u00028\u0015X\u0095\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/ui/layout/SimplePlacementScope;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "<init>", "(ILandroidx/compose/ui/unit/LayoutDirection;)V", "IsEnabledMessage", "Landroidx/compose/ui/unit/LayoutDirection;", "FlutterError", "()Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SimplePlacementScope extends Placeable.PlacementScope {
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LayoutDirection ColorUtilsCompanion;

    public SimplePlacementScope(int i, LayoutDirection layoutDirection) {
        this.FlutterError = i;
        this.ColorUtilsCompanion = layoutDirection;
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    protected final int getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    protected final LayoutDirection getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
