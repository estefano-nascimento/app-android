package br.com.xp.carteira.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.rico.mobile.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivitySplashBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final ConstraintLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private ActivitySplashBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = constraintLayout2;
    }

    public static ActivitySplashBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivitySplashBinding activitySplashBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
        return activitySplashBindingColorUtils;
    }

    private static ActivitySplashBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ActivitySplashBinding activitySplashBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.activity_splash, (ViewGroup) null, false));
        int i4 = IsEnabledMessageCompanion + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
        return activitySplashBindingIsEnabledMessageCompanion;
    }

    private static ActivitySplashBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imageViewXP);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                ActivitySplashBinding activitySplashBinding = new ActivitySplashBinding(constraintLayout, imageView, constraintLayout);
                int i3 = IsEnabledMessageCompanion + 109;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return activitySplashBinding;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.imageViewXP)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return constraintLayout;
    }
}
