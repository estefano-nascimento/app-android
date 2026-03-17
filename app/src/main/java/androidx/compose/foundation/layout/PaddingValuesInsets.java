package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\f\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "Landroidx/compose/foundation/layout/PaddingValues;", "p0", "<init>", "(Landroidx/compose/foundation/layout/PaddingValues;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/unit/Density;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;)I", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I", "IsEnabledMessage", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/foundation/layout/PaddingValues;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PaddingValuesInsets implements WindowInsets {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PaddingValues ColorUtilsCompanion;

    public PaddingValuesInsets(PaddingValues paddingValues) {
        this.ColorUtilsCompanion = paddingValues;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int ColorUtilsCompanion(Density p0, LayoutDirection p1) {
        return p0.ColorUtils(this.ColorUtilsCompanion.ColorUtilsCompanion(p1));
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessage(Density p0) {
        return p0.ColorUtils(this.ColorUtilsCompanion.getColorUtilsCompanion());
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0, LayoutDirection p1) {
        return p0.ColorUtils(this.ColorUtilsCompanion.IsEnabledMessageCompanion(p1));
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0) {
        return p0.ColorUtils(this.ColorUtilsCompanion.getIsEnabledMessage());
    }

    public final String toString() {
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        float fColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(layoutDirection);
        float colorUtilsCompanion = this.ColorUtilsCompanion.getColorUtilsCompanion();
        float fIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(layoutDirection);
        float isEnabledMessage = this.ColorUtilsCompanion.getIsEnabledMessage();
        StringBuilder sb = new StringBuilder("PaddingValues(");
        sb.append((Object) Dp.ColorUtilsCompanion(fColorUtilsCompanion));
        sb.append(", ");
        sb.append((Object) Dp.ColorUtilsCompanion(colorUtilsCompanion));
        sb.append(", ");
        sb.append((Object) Dp.ColorUtilsCompanion(fIsEnabledMessageCompanion));
        sb.append(", ");
        sb.append((Object) Dp.ColorUtilsCompanion(isEnabledMessage));
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 instanceof PaddingValuesInsets) {
            return Intrinsics.areEqual(((PaddingValuesInsets) p0).ColorUtilsCompanion, this.ColorUtilsCompanion);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }
}
