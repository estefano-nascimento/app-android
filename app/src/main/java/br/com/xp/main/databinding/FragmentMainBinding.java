package br.com.xp.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.main.R;
import com.xpinc.soma.bottomnavigation.SomaBottomNavigation;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentMainBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    public final CoordinatorLayout ColorUtils;
    public final SomaBottomNavigation ColorUtilsCompanion;
    public final FrameLayout FlutterError;
    private final CoordinatorLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FragmentMainBinding(CoordinatorLayout coordinatorLayout, SomaBottomNavigation somaBottomNavigation, CoordinatorLayout coordinatorLayout2, FrameLayout frameLayout) {
        this.IsEnabledMessageCompanion = coordinatorLayout;
        this.ColorUtilsCompanion = somaBottomNavigation;
        this.ColorUtils = coordinatorLayout2;
        this.FlutterError = frameLayout;
    }

    public static FragmentMainBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FragmentMainBinding fragmentMainBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.FlutterError, viewGroup, false));
        int i4 = WakelockPlusApi + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return fragmentMainBindingIsEnabledMessageCompanion;
    }

    private static FragmentMainBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = R.id.FlutterError;
            SomaBottomNavigation somaBottomNavigation = (SomaBottomNavigation) ViewBindings.findChildViewById(view, i3);
            if (somaBottomNavigation != null) {
                int i4 = IsEnabledMessage + 91;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 != 0) {
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                    int i5 = R.id.WakelockPlusApiCompanion;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i5);
                    if (frameLayout != null) {
                        FragmentMainBinding fragmentMainBinding = new FragmentMainBinding(coordinatorLayout, somaBottomNavigation, coordinatorLayout, frameLayout);
                        int i6 = IsEnabledMessage + 19;
                        WakelockPlusApi = i6 % 128;
                        if (i6 % 2 != 0) {
                            return fragmentMainBinding;
                        }
                        obj.hashCode();
                        throw null;
                    }
                    i3 = i5;
                } else {
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final CoordinatorLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        CoordinatorLayout coordinatorLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 25;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 36 / 0;
        }
        return coordinatorLayout;
    }
}
