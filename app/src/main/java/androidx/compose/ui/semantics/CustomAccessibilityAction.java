package androidx.compose.ui.semantics;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0010\u0010\u000f"}, d2 = {"Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "", "", "p0", "Lkotlin/Function0;", "", "p1", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Lkotlin/jvm/functions/Function0;", "ColorUtilsCompanion", "()Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CustomAccessibilityAction {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function0<Boolean> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    public CustomAccessibilityAction(String str, Function0<Boolean> function0) {
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = function0;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof CustomAccessibilityAction)) {
            return false;
        }
        CustomAccessibilityAction customAccessibilityAction = (CustomAccessibilityAction) p0;
        return Intrinsics.areEqual(this.ColorUtils, customAccessibilityAction.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, customAccessibilityAction.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return (this.ColorUtils.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomAccessibilityAction(label=");
        sb.append(this.ColorUtils);
        sb.append(", action=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final String getColorUtils() {
        return this.ColorUtils;
    }

    public final Function0<Boolean> ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
