package br.com.xpinc.stock.management.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ViewFlipper;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStockPositionBinding extends ViewDataBinding {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;
    public final FrameLayout ColorUtils;
    public final IncludeStockPositionFooterBinding ColorUtilsCompanion;
    public final IncludeStockPositionHeaderBinding FlutterError;
    public final SomaXpFeedbackMessageView IsEnabledMessage;
    public final ViewPositionDiaologDescriptionBinding IsEnabledMessageCompanion;
    public final ViewFlipper Messages_gKt;
    public final XPStatusView ToggleMessage;
    public final SomaDialog ToggleMessageCompanion;

    @Bindable
    protected StockPositionFragmentViewModel WakelockPlusApi;
    public final FragmentStockPositionLoadingStateBinding WakelockPlusApiCompanion;
    public final FrameLayout WakelockPlusApiCompanionExternalSyntheticLambda1;

    public abstract void FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel);

    protected FragmentStockPositionBinding(Object obj, View view, FrameLayout frameLayout, ViewPositionDiaologDescriptionBinding viewPositionDiaologDescriptionBinding, SomaXpFeedbackMessageView somaXpFeedbackMessageView, IncludeStockPositionFooterBinding includeStockPositionFooterBinding, IncludeStockPositionHeaderBinding includeStockPositionHeaderBinding, XPStatusView xPStatusView, FragmentStockPositionLoadingStateBinding fragmentStockPositionLoadingStateBinding, SomaDialog somaDialog, ViewFlipper viewFlipper, FrameLayout frameLayout2) {
        super(obj, view, 4);
        this.ColorUtils = frameLayout;
        this.IsEnabledMessageCompanion = viewPositionDiaologDescriptionBinding;
        this.IsEnabledMessage = somaXpFeedbackMessageView;
        this.ColorUtilsCompanion = includeStockPositionFooterBinding;
        this.FlutterError = includeStockPositionHeaderBinding;
        this.ToggleMessage = xPStatusView;
        this.WakelockPlusApiCompanion = fragmentStockPositionLoadingStateBinding;
        this.ToggleMessageCompanion = somaDialog;
        this.Messages_gKt = viewFlipper;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = frameLayout2;
    }

    public static FragmentStockPositionBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FragmentStockPositionBinding fragmentStockPositionBindingFlutterError = FlutterError(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
        return fragmentStockPositionBindingFlutterError;
    }

    @Deprecated
    private static FragmentStockPositionBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FragmentStockPositionBinding fragmentStockPositionBinding = (FragmentStockPositionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, false, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentStockPositionBinding;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
