package androidx.view;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\u00138\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016"}, d2 = {"Landroidx/navigation/ActionOnlyNavDirections;", "Landroidx/navigation/NavDirections;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "ColorUtils", "IsEnabledMessageCompanion", "Landroid/os/Bundle;", "FlutterError", "Landroid/os/Bundle;", "()Landroid/os/Bundle;"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class ActionOnlyNavDirections implements NavDirections {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Bundle ColorUtils = new Bundle();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    public ActionOnlyNavDirections(int i) {
        this.IsEnabledMessageCompanion = i;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return p0 != null && Intrinsics.areEqual(getClass(), p0.getClass()) && getIsEnabledMessageCompanion() == ((ActionOnlyNavDirections) p0).getIsEnabledMessageCompanion();
    }

    public final int hashCode() {
        return getIsEnabledMessageCompanion() + 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionOnlyNavDirections(actionId=");
        sb.append(getIsEnabledMessageCompanion());
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.view.NavDirections
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Bundle getColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.view.NavDirections
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
