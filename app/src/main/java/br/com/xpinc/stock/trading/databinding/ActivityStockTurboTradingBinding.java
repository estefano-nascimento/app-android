package br.com.xpinc.stock.trading.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStepper;
import br.com.xpinc.stock.widget.xpviewcomponents.XPTwoTextButtonView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityStockTurboTradingBinding extends ViewDataBinding {
    private static int ICustomTabsCallback_Parcel = 1;
    private static int ICustomTabsServiceDefault;
    public final XPStatusView ArtificialStackFrames;
    public final XPTwoTextButtonView ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final XPTwoTextButtonView CoroutineDebuggingKt;
    public final FrameLayout FlutterError;
    public final SomaButton ICustomTabsCallback;
    public final LinkText ICustomTabsCallbackDefault;
    public final SomaToolbar ICustomTabsCallbackStub;
    public final ConstraintLayout ICustomTabsCallbackStubProxy;
    public final XPUnlock ICustomTabsService;
    public final SomaButton IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final FrameLayout Messages_gKt;
    public final FrameLayout ToggleMessage;
    public final LinearLayout ToggleMessageCompanion;
    public final ConstraintLayout WakelockPlusApi;
    public final LinkText WakelockPlusApiCodec;
    public final SomaXpFeedbackMessageView WakelockPlusApiCompanion;
    public final ImageView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final XPProgressView WakelockPlusApiCompanioncodec2;
    public final NestedScrollView _BOUNDARY;
    public final XPStepper _CREATION;

    protected ActivityStockTurboTradingBinding(Object obj, View view, SomaButton somaButton, XPTwoTextButtonView xPTwoTextButtonView, SomaButton somaButton2, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, LinearLayout linearLayout, SomaXpFeedbackMessageView somaXpFeedbackMessageView, ConstraintLayout constraintLayout, FrameLayout frameLayout4, ImageView imageView, XPStatusView xPStatusView, LinkText linkText, ConstraintLayout constraintLayout2, XPProgressView xPProgressView, XPStepper xPStepper, SomaButton somaButton3, NestedScrollView nestedScrollView, XPTwoTextButtonView xPTwoTextButtonView2, LinkText linkText2, SomaToolbar somaToolbar, ConstraintLayout constraintLayout3, XPUnlock xPUnlock) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaButton;
        this.ColorUtils = xPTwoTextButtonView;
        this.IsEnabledMessageCompanion = somaButton2;
        this.FlutterError = frameLayout;
        this.ColorUtilsCompanion = frameLayout2;
        this.Messages_gKt = frameLayout3;
        this.ToggleMessageCompanion = linearLayout;
        this.WakelockPlusApiCompanion = somaXpFeedbackMessageView;
        this.WakelockPlusApi = constraintLayout;
        this.ToggleMessage = frameLayout4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = imageView;
        this.ArtificialStackFrames = xPStatusView;
        this.WakelockPlusApiCodec = linkText;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout2;
        this.WakelockPlusApiCompanioncodec2 = xPProgressView;
        this._CREATION = xPStepper;
        this.ICustomTabsCallback = somaButton3;
        this._BOUNDARY = nestedScrollView;
        this.CoroutineDebuggingKt = xPTwoTextButtonView2;
        this.ICustomTabsCallbackDefault = linkText2;
        this.ICustomTabsCallbackStub = somaToolbar;
        this.ICustomTabsCallbackStubProxy = constraintLayout3;
        this.ICustomTabsService = xPUnlock;
    }

    public static ActivityStockTurboTradingBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 65;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        DataBindingComponent defaultComponent = DataBindingUtil.getDefaultComponent();
        if (i3 != 0) {
            return ColorUtilsCompanion(layoutInflater, defaultComponent);
        }
        ColorUtilsCompanion(layoutInflater, defaultComponent);
        throw null;
    }

    @Deprecated
    private static ActivityStockTurboTradingBinding ColorUtilsCompanion(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 111;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = (ActivityStockTurboTradingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessage, null, false, obj);
        int i4 = ICustomTabsCallback_Parcel + 31;
        ICustomTabsServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return activityStockTurboTradingBinding;
    }
}
