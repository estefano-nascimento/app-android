package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.HomeItemVO;
import br.com.xp.dynamic.presentation.adapter.renderers.HomeItemControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicTitleItemBinding extends ViewDataBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final ConstraintLayout ColorUtils;

    @Bindable
    protected HomeItemControl ColorUtilsCompanion;
    public final TextView FlutterError;

    @Bindable
    protected HomeItemVO IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final View ToggleMessage;
    public final TextView WakelockPlusApi;
    public final ViewFlipper WakelockPlusApiCompanion;

    public abstract void ColorUtilsCompanion(HomeItemVO homeItemVO);

    public abstract void FlutterError(HomeItemControl homeItemControl);

    protected ViewDynamicTitleItemBinding(Object obj, View view, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, View view2, ViewFlipper viewFlipper, View view3) {
        super(obj, view, 1);
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtils = constraintLayout;
        this.FlutterError = textView;
        this.WakelockPlusApi = textView2;
        this.Messages_gKt = view2;
        this.WakelockPlusApiCompanion = viewFlipper;
        this.ToggleMessage = view3;
    }

    public static ViewDynamicTitleItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicTitleItemBinding viewDynamicTitleItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return viewDynamicTitleItemBindingColorUtilsCompanion;
    }

    @Deprecated
    private static ViewDynamicTitleItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicTitleItemBinding viewDynamicTitleItemBinding = (ViewDynamicTitleItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.MediaBrowserCompatApi21Impl, null, false, obj);
        int i4 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicTitleItemBinding;
    }
}
