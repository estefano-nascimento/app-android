package br.com.xpinc.stock.commonsui.onboarding.databinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider;
import br.com.xpinc.stock.commonsui.onboarding.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityStockOnboardingBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final SomaXpPresentationSlider IsEnabledMessageCompanion;

    protected ActivityStockOnboardingBinding(Object obj, View view, SomaXpPresentationSlider somaXpPresentationSlider) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaXpPresentationSlider;
    }

    public static ActivityStockOnboardingBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ActivityStockOnboardingBinding activityStockOnboardingBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i3 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return activityStockOnboardingBindingColorUtilsCompanion;
    }

    @Deprecated
    private static ActivityStockOnboardingBinding ColorUtilsCompanion(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockOnboardingBinding activityStockOnboardingBinding = (ActivityStockOnboardingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, null, false, obj);
        int i4 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return activityStockOnboardingBinding;
    }
}
