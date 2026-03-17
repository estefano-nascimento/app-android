package androidx.compose.ui.semantics;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000*\u000e\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0004B\u001b\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0014\u001a\u0004\u0018\u00018\u00008\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010"}, d2 = {"Landroidx/compose/ui/semantics/AccessibilityAction;", "Lkotlin/Function;", "", "T", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Lkotlin/Function;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Lkotlin/Function;", "()Lkotlin/Function;", "FlutterError", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AccessibilityAction<T extends Function<? extends Boolean>> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final T FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public AccessibilityAction(String str, T t) {
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = t;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof AccessibilityAction)) {
            return false;
        }
        AccessibilityAction accessibilityAction = (AccessibilityAction) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, accessibilityAction.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, accessibilityAction.FlutterError);
    }

    public final int hashCode() {
        String str = this.IsEnabledMessageCompanion;
        int iHashCode = str != null ? str.hashCode() : 0;
        T t = this.FlutterError;
        return (iHashCode * 31) + (t != null ? t.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityAction(label=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", action=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final String getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final T ColorUtils() {
        return this.FlutterError;
    }
}
