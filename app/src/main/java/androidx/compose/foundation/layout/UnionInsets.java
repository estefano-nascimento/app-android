package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/layout/UnionInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "p0", "p1", "<init>", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/foundation/layout/WindowInsets;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/unit/Density;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;)I", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I", "IsEnabledMessage", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/foundation/layout/WindowInsets;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class UnionInsets implements WindowInsets {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final WindowInsets ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final WindowInsets ColorUtils;

    public UnionInsets(WindowInsets windowInsets, WindowInsets windowInsets2) {
        this.ColorUtilsCompanion = windowInsets;
        this.ColorUtils = windowInsets2;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int ColorUtilsCompanion(Density p0, LayoutDirection p1) {
        return Math.max(this.ColorUtilsCompanion.ColorUtilsCompanion(p0, p1), this.ColorUtils.ColorUtilsCompanion(p0, p1));
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessage(Density p0) {
        return Math.max(this.ColorUtilsCompanion.IsEnabledMessage(p0), this.ColorUtils.IsEnabledMessage(p0));
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0, LayoutDirection p1) {
        return Math.max(this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0, p1), this.ColorUtils.IsEnabledMessageCompanion(p0, p1));
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0) {
        return Math.max(this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0), this.ColorUtils.IsEnabledMessageCompanion(p0));
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode() + (this.ColorUtils.hashCode() * 31);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof UnionInsets)) {
            return false;
        }
        UnionInsets unionInsets = (UnionInsets) p0;
        return Intrinsics.areEqual(unionInsets.ColorUtilsCompanion, this.ColorUtilsCompanion) && Intrinsics.areEqual(unionInsets.ColorUtils, this.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.ColorUtilsCompanion);
        sb.append(" ∪ ");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }
}
