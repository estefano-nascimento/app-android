package androidx.compose.foundation.layout;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R+\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028A@AX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0011\u0010\u001c\"\u0004\b\u0011\u0010\u001d"}, d2 = {"Landroidx/compose/foundation/layout/ValueInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "Landroidx/compose/foundation/layout/InsetsValues;", "p0", "", "p1", "<init>", "(Landroidx/compose/foundation/layout/InsetsValues;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/unit/Density;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;)I", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I", "IsEnabledMessage", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/foundation/layout/InsetsValues;", "(Landroidx/compose/foundation/layout/InsetsValues;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ValueInsets implements WindowInsets {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public ValueInsets(InsetsValues insetsValues, String str) {
        this.IsEnabledMessage = str;
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(insetsValues, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InsetsValues ColorUtilsCompanion() {
        return (InsetsValues) this.IsEnabledMessageCompanion.getIsEnabledMessage();
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int ColorUtilsCompanion(Density p0, LayoutDirection p1) {
        return ColorUtilsCompanion().getFlutterError();
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessage(Density p0) {
        return ColorUtilsCompanion().getColorUtilsCompanion();
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0, LayoutDirection p1) {
        return ColorUtilsCompanion().getIsEnabledMessageCompanion();
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0) {
        return ColorUtilsCompanion().getIsEnabledMessage();
    }

    public final boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 instanceof ValueInsets) {
            return Intrinsics.areEqual(ColorUtilsCompanion(), ((ValueInsets) p0).ColorUtilsCompanion());
        }
        return false;
    }

    public final int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessage);
        sb.append("(left=");
        sb.append(ColorUtilsCompanion().getFlutterError());
        sb.append(", top=");
        sb.append(ColorUtilsCompanion().getColorUtilsCompanion());
        sb.append(", right=");
        sb.append(ColorUtilsCompanion().getIsEnabledMessageCompanion());
        sb.append(", bottom=");
        sb.append(ColorUtilsCompanion().getIsEnabledMessage());
        sb.append(')');
        return sb.toString();
    }

    public final void ColorUtilsCompanion(InsetsValues insetsValues) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(insetsValues);
    }
}
