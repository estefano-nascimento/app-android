package br.com.xpinc.stock.trading.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toggles.SomaSwitchText;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityStockBaseTradeBinding extends ViewDataBinding {
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsCallback_Parcel = 1;
    public final XPProgressView ArtificialStackFrames;
    public final SomaButton ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final NestedScrollView CoroutineDebuggingKt;
    public final SomaButton FlutterError;
    public final View ICustomTabsCallback;
    public final SomaSwitchText ICustomTabsCallbackDefault;
    public final InputBottomSheetOptionsView ICustomTabsService;
    public final SomaToolbar ICustomTabsServiceDefault;
    public final FrameLayout IsEnabledMessage;
    public final FrameLayout IsEnabledMessageCompanion;
    public final LinearLayout Messages_gKt;
    public final FrameLayout ToggleMessage;
    public final SomaXpFeedbackMessageView ToggleMessageCompanion;
    public final FrameLayout WakelockPlusApi;
    public final FrameLayout WakelockPlusApiCodec;
    public final FrameLayout WakelockPlusApiCompanion;
    public final XPStatusView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final ImageView WakelockPlusApiCompanioncodec2;
    public final SomaTextView _BOUNDARY;
    public final SomaTextView _CREATION;

    protected ActivityStockBaseTradeBinding(Object obj, View view, SomaButton somaButton, SomaButton somaButton2, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, FrameLayout frameLayout5, FrameLayout frameLayout6, LinearLayout linearLayout, SomaXpFeedbackMessageView somaXpFeedbackMessageView, ConstraintLayout constraintLayout, FrameLayout frameLayout7, ImageView imageView, XPStatusView xPStatusView, XPProgressView xPProgressView, NestedScrollView nestedScrollView, View view2, SomaSwitchText somaSwitchText, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar, InputBottomSheetOptionsView inputBottomSheetOptionsView) {
        super(obj, view, 0);
        this.FlutterError = somaButton;
        this.ColorUtils = somaButton2;
        this.ColorUtilsCompanion = frameLayout;
        this.IsEnabledMessageCompanion = frameLayout2;
        this.IsEnabledMessage = frameLayout3;
        this.WakelockPlusApi = frameLayout4;
        this.ToggleMessage = frameLayout5;
        this.WakelockPlusApiCompanion = frameLayout6;
        this.Messages_gKt = linearLayout;
        this.ToggleMessageCompanion = somaXpFeedbackMessageView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout;
        this.WakelockPlusApiCodec = frameLayout7;
        this.WakelockPlusApiCompanioncodec2 = imageView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = xPStatusView;
        this.ArtificialStackFrames = xPProgressView;
        this.CoroutineDebuggingKt = nestedScrollView;
        this.ICustomTabsCallback = view2;
        this.ICustomTabsCallbackDefault = somaSwitchText;
        this._CREATION = somaTextView;
        this._BOUNDARY = somaTextView2;
        this.ICustomTabsServiceDefault = somaToolbar;
        this.ICustomTabsService = inputBottomSheetOptionsView;
    }

    public static ActivityStockBaseTradeBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 43;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = ICustomTabsCallbackStub + 47;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return activityStockBaseTradeBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static ActivityStockBaseTradeBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 93;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = (ActivityStockBaseTradeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, null, false, obj);
        int i4 = ICustomTabsCallback_Parcel + 93;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return activityStockBaseTradeBinding;
    }
}
