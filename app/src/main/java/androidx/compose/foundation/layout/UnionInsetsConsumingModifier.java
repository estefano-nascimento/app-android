package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/foundation/layout/UnionInsetsConsumingModifier;", "Landroidx/compose/foundation/layout/InsetsConsumingModifier;", "Landroidx/compose/foundation/layout/WindowInsets;", "p0", "<init>", "(Landroidx/compose/foundation/layout/WindowInsets;)V", "FlutterError", "(Landroidx/compose/foundation/layout/WindowInsets;)Landroidx/compose/foundation/layout/WindowInsets;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "Landroidx/compose/foundation/layout/WindowInsets;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class UnionInsetsConsumingModifier extends InsetsConsumingModifier {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final WindowInsets ColorUtilsCompanion;

    public UnionInsetsConsumingModifier(WindowInsets windowInsets) {
        super(null);
        this.ColorUtilsCompanion = windowInsets;
    }

    @Override // androidx.compose.foundation.layout.InsetsConsumingModifier
    public final WindowInsets FlutterError(WindowInsets p0) {
        return WindowInsetsKt.FlutterError(this.ColorUtilsCompanion, p0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 instanceof UnionInsetsConsumingModifier) {
            return Intrinsics.areEqual(((UnionInsetsConsumingModifier) p0).ColorUtilsCompanion, this.ColorUtilsCompanion);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }
}
