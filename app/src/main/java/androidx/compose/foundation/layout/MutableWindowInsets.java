package androidx.compose.foundation.layout;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\bR\u001d\u0010\r\u001a\u00020\u00018G@FX\u0086\u008c\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/layout/MutableWindowInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "p0", "<init>", "(Landroidx/compose/foundation/layout/WindowInsets;)V", "Landroidx/compose/ui/unit/Density;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;)I", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I", "IsEnabledMessage", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "FlutterError", "()Landroidx/compose/foundation/layout/WindowInsets;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableWindowInsets implements WindowInsets {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage;

    private MutableWindowInsets(WindowInsets windowInsets) {
        this.IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(windowInsets, null, 2, null);
    }

    public /* synthetic */ MutableWindowInsets(WindowInsets windowInsets, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? WindowInsetsKt.ColorUtilsCompanion() : windowInsets);
    }

    public final WindowInsets FlutterError() {
        return (WindowInsets) this.IsEnabledMessage.getIsEnabledMessage();
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int ColorUtilsCompanion(Density p0, LayoutDirection p1) {
        return FlutterError().ColorUtilsCompanion(p0, p1);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessage(Density p0) {
        return FlutterError().IsEnabledMessage(p0);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0, LayoutDirection p1) {
        return FlutterError().IsEnabledMessageCompanion(p0, p1);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0) {
        return FlutterError().IsEnabledMessageCompanion(p0);
    }

    public MutableWindowInsets() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
