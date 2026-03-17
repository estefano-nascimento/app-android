package androidx.compose.foundation.layout;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\r\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u0019R+\u0010\u0012\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001a8A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\r\u0010\u001d\"\u0004\b\u0012\u0010\u001eR+\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001f\u0010 \"\u0004\b\r\u0010!R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\u001a\u0010\u001f\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b\u001b\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/layout/AndroidWindowInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "", "p0", "", "p1", "<init>", "(ILjava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/unit/Density;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;)I", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I", "IsEnabledMessage", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Landroidx/core/view/WindowInsetsCompat;", "", "(Landroidx/core/view/WindowInsetsCompat;I)V", "Landroidx/core/graphics/Insets;", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "()Landroidx/core/graphics/Insets;", "(Landroidx/core/graphics/Insets;)V", "FlutterError", "()Z", "(Z)V", "Ljava/lang/String;", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidWindowInsets implements WindowInsets {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Insets.ColorUtilsCompanion, null, 2, null);
    private final MutableState ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
    private final int FlutterError;
    private final String IsEnabledMessageCompanion;

    public AndroidWindowInsets(int i, String str) {
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Insets IsEnabledMessageCompanion() {
        return (Insets) this.IsEnabledMessage.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean FlutterError() {
        return ((Boolean) this.ColorUtilsCompanion.getIsEnabledMessage()).booleanValue();
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int ColorUtilsCompanion(Density p0, LayoutDirection p1) {
        return IsEnabledMessageCompanion().IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessage(Density p0) {
        return IsEnabledMessageCompanion().IsEnabledMessage;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0, LayoutDirection p1) {
        return IsEnabledMessageCompanion().FlutterError;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int IsEnabledMessageCompanion(Density p0) {
        return IsEnabledMessageCompanion().ColorUtils;
    }

    public final void IsEnabledMessageCompanion(WindowInsetsCompat p0, int p1) {
        if (p1 == 0 || (p1 & this.FlutterError) != 0) {
            IsEnabledMessage(p0.IsEnabledMessageCompanion(this.FlutterError));
            IsEnabledMessageCompanion(p0.IsEnabledMessage(this.FlutterError));
        }
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof AndroidWindowInsets) && this.FlutterError == ((AndroidWindowInsets) p0).FlutterError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessageCompanion);
        sb.append('(');
        sb.append(IsEnabledMessageCompanion().IsEnabledMessageCompanion);
        sb.append(", ");
        sb.append(IsEnabledMessageCompanion().IsEnabledMessage);
        sb.append(", ");
        sb.append(IsEnabledMessageCompanion().FlutterError);
        sb.append(", ");
        sb.append(IsEnabledMessageCompanion().ColorUtils);
        sb.append(')');
        return sb.toString();
    }

    public final void IsEnabledMessage(Insets insets) {
        this.IsEnabledMessage.IsEnabledMessage(insets);
    }

    private final void IsEnabledMessageCompanion(boolean z) {
        this.ColorUtilsCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final int hashCode() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }
}
