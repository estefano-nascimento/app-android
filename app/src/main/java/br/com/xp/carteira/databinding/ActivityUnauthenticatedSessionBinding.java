package br.com.xp.carteira.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import br.com.rico.mobile.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityUnauthenticatedSessionBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final CoordinatorLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CoordinatorLayout coordinatorLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return coordinatorLayoutColorUtils;
    }

    private ActivityUnauthenticatedSessionBinding(CoordinatorLayout coordinatorLayout) {
        this.FlutterError = coordinatorLayout;
    }

    public static ActivityUnauthenticatedSessionBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityUnauthenticatedSessionBinding activityUnauthenticatedSessionBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return activityUnauthenticatedSessionBindingIsEnabledMessageCompanion;
    }

    private static ActivityUnauthenticatedSessionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        ActivityUnauthenticatedSessionBinding activityUnauthenticatedSessionBindingColorUtilsCompanion = ColorUtilsCompanion(i2 % 2 != 0 ? layoutInflater.inflate(R.layout.activity_unauthenticated_session, (ViewGroup) null, true) : layoutInflater.inflate(R.layout.activity_unauthenticated_session, (ViewGroup) null, false));
        int i3 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 83 / 0;
        }
        return activityUnauthenticatedSessionBindingColorUtilsCompanion;
    }

    private static ActivityUnauthenticatedSessionBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ActivityUnauthenticatedSessionBinding activityUnauthenticatedSessionBinding = new ActivityUnauthenticatedSessionBinding((CoordinatorLayout) view);
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return activityUnauthenticatedSessionBinding;
    }

    public final CoordinatorLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        CoordinatorLayout coordinatorLayout = this.FlutterError;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return coordinatorLayout;
    }
}
