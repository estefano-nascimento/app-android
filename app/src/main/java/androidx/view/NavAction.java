package androidx.view;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\u000fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\f\u0010\u0011"}, d2 = {"Landroidx/navigation/NavAction;", "", "", "p0", "Landroidx/navigation/NavOptions;", "p1", "Landroid/os/Bundle;", "p2", "<init>", "(ILandroidx/navigation/NavOptions;Landroid/os/Bundle;)V", "IsEnabledMessageCompanion", "Landroid/os/Bundle;", "IsEnabledMessage", "FlutterError", "I", "()I", "ColorUtilsCompanion", "Landroidx/navigation/NavOptions;"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavAction {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    NavOptions FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Bundle IsEnabledMessage;

    private NavAction(int i, NavOptions navOptions, Bundle bundle) {
        this.ColorUtilsCompanion = i;
        this.FlutterError = navOptions;
        this.IsEnabledMessage = bundle;
    }

    public /* synthetic */ NavAction(int i, NavOptions navOptions, Bundle bundle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : navOptions, (i2 & 4) != 0 ? null : bundle);
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
