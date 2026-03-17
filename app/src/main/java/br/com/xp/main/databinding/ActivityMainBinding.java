package br.com.xp.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityMainBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ConstraintLayout ColorUtilsCompanion;
    public final FragmentContainerView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ActivityMainBinding(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = fragmentContainerView;
    }

    public static ActivityMainBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(layoutInflater);
        }
        FlutterError(layoutInflater);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ActivityMainBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ActivityMainBinding activityMainBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ColorUtils, (ViewGroup) null, false));
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return activityMainBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static ActivityMainBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.ColorUtils;
            FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(view, i3);
            if (fragmentContainerView != null) {
                ActivityMainBinding activityMainBinding = new ActivityMainBinding((ConstraintLayout) view, fragmentContainerView);
                int i4 = IsEnabledMessage + 17;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return activityMainBinding;
                }
                throw null;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return constraintLayout;
    }
}
