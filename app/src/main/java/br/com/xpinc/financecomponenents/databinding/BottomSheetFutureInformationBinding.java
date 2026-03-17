package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomSheetFutureInformationBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    public final FinanceViewTitleAndDescriptionBinding ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final FinanceViewTitleAndDescriptionBinding FlutterError;
    public final FinanceViewTitleAndDescriptionBinding IsEnabledMessage;
    public final FinanceViewTitleAndDescriptionBinding IsEnabledMessageCompanion;
    public final SomaTextView WakelockPlusApiCompanion;

    protected BottomSheetFutureInformationBinding(Object obj, View view, ImageView imageView, FinanceViewTitleAndDescriptionBinding financeViewTitleAndDescriptionBinding, FinanceViewTitleAndDescriptionBinding financeViewTitleAndDescriptionBinding2, FinanceViewTitleAndDescriptionBinding financeViewTitleAndDescriptionBinding3, FinanceViewTitleAndDescriptionBinding financeViewTitleAndDescriptionBinding4, SomaTextView somaTextView) {
        super(obj, view, 4);
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessageCompanion = financeViewTitleAndDescriptionBinding;
        this.IsEnabledMessage = financeViewTitleAndDescriptionBinding2;
        this.FlutterError = financeViewTitleAndDescriptionBinding3;
        this.ColorUtils = financeViewTitleAndDescriptionBinding4;
        this.WakelockPlusApiCompanion = somaTextView;
    }

    public static BottomSheetFutureInformationBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessage = i2 % 128;
        return IsEnabledMessage(layoutInflater, viewGroup, i2 % 2 != 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static BottomSheetFutureInformationBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetFutureInformationBinding bottomSheetFutureInformationBinding = (BottomSheetFutureInformationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtilsCompanion, viewGroup, false, obj);
        int i4 = ToggleMessage + 79;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return bottomSheetFutureInformationBinding;
    }
}
