package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\rJ\u0012\u0010\u000e\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/InsetsPaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "Landroidx/compose/foundation/layout/WindowInsets;", "p0", "Landroidx/compose/ui/unit/Density;", "p1", "<init>", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", "()F", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "ColorUtils", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Density;", "FlutterError", "IsEnabledMessage", "Landroidx/compose/foundation/layout/WindowInsets;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class InsetsPaddingValues implements PaddingValues {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Density FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final WindowInsets ColorUtils;

    public InsetsPaddingValues(WindowInsets windowInsets, Density density) {
        this.ColorUtils = windowInsets;
        this.FlutterError = density;
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    public final float ColorUtilsCompanion(LayoutDirection p0) {
        Density density = this.FlutterError;
        return density.a_(this.ColorUtils.ColorUtilsCompanion(density, p0));
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: ColorUtils */
    public final float getColorUtilsCompanion() {
        Density density = this.FlutterError;
        return density.a_(this.ColorUtils.IsEnabledMessage(density));
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    public final float IsEnabledMessageCompanion(LayoutDirection p0) {
        Density density = this.FlutterError;
        return density.a_(this.ColorUtils.IsEnabledMessageCompanion(density, p0));
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final float getIsEnabledMessage() {
        Density density = this.FlutterError;
        return density.a_(this.ColorUtils.IsEnabledMessageCompanion(density));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsPaddingValues(insets=");
        sb.append(this.ColorUtils);
        sb.append(", density=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof InsetsPaddingValues)) {
            return false;
        }
        InsetsPaddingValues insetsPaddingValues = (InsetsPaddingValues) p0;
        return Intrinsics.areEqual(this.ColorUtils, insetsPaddingValues.ColorUtils) && Intrinsics.areEqual(this.FlutterError, insetsPaddingValues.FlutterError);
    }

    public final int hashCode() {
        return (this.ColorUtils.hashCode() * 31) + this.FlutterError.hashCode();
    }
}
