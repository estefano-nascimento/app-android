package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSimpleFilter;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.guide.GuideLineView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.simplebar.SimpleBarChartView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityWatchlistDetailBinding extends ViewDataBinding {
    private static int IEngagementSignalsCallback_Parcel = 1;
    private static int IPostMessageService;
    public final ImageView ArtificialStackFrames;
    public final ImageView ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final ImageView CoroutineDebuggingKt;
    public final LayoutDescriptionChartBinding FlutterError;
    public final LineChartView ICustomTabsCallback;

    @Bindable
    protected WatchlistDetailViewModel ICustomTabsCallbackDefault;
    public final MotionLayout ICustomTabsCallbackStub;
    public final SomaTextView ICustomTabsCallbackStubProxy;
    public final XPProgressView ICustomTabsCallback_Parcel;
    public final XPProgressView ICustomTabsService;
    public final RecyclerView ICustomTabsServiceDefault;
    public final SomaTextView ICustomTabsServiceStub;
    public final SimpleBarChartView ICustomTabsServiceStubProxy;
    public final XPSimpleFilter ICustomTabsService_Parcel;
    public final SomaTextView IEngagementSignalsCallback;
    public final SomaToolbar IEngagementSignalsCallbackDefault;
    public final ViewFlipper IEngagementSignalsCallbackStub;
    public final ViewFlipper IEngagementSignalsCallbackStubProxy;
    public final CandleChartView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final ConstraintLayout Messages_gKt;
    public final ViewFlipper ToggleMessage;
    public final SomaButton ToggleMessageCompanion;
    public final FrameLayout WakelockPlusApi;
    public final GuideLineView WakelockPlusApiCodec;
    public final ConstraintLayout WakelockPlusApiCompanion;
    public final IncludeDetailHeaderWatchlistBinding WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final FrameLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final View WakelockPlusApiCompanioncodec2;
    public final XPStatusView _BOUNDARY;
    public final LayoutLineDescriptionChartBinding _CREATION;

    public abstract void IsEnabledMessage(WatchlistDetailViewModel watchlistDetailViewModel);

    protected ActivityWatchlistDetailBinding(Object obj, View view, ImageView imageView, FrameLayout frameLayout, CandleChartView candleChartView, ImageView imageView2, LayoutDescriptionChartBinding layoutDescriptionChartBinding, ViewFlipper viewFlipper, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaButton somaButton, FrameLayout frameLayout2, View view2, GuideLineView guideLineView, FrameLayout frameLayout3, IncludeDetailHeaderWatchlistBinding includeDetailHeaderWatchlistBinding, ImageView imageView3, ImageView imageView4, XPStatusView xPStatusView, LineChartView lineChartView, LayoutLineDescriptionChartBinding layoutLineDescriptionChartBinding, SomaTextView somaTextView, MotionLayout motionLayout, XPProgressView xPProgressView, XPProgressView xPProgressView2, RecyclerView recyclerView, SimpleBarChartView simpleBarChartView, SomaTextView somaTextView2, SomaTextView somaTextView3, XPSimpleFilter xPSimpleFilter, SomaToolbar somaToolbar, ViewFlipper viewFlipper2, ViewFlipper viewFlipper3) {
        super(obj, view, 27);
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtilsCompanion = frameLayout;
        this.IsEnabledMessage = candleChartView;
        this.ColorUtils = imageView2;
        this.FlutterError = layoutDescriptionChartBinding;
        this.ToggleMessage = viewFlipper;
        this.Messages_gKt = constraintLayout;
        this.WakelockPlusApiCompanion = constraintLayout2;
        this.ToggleMessageCompanion = somaButton;
        this.WakelockPlusApi = frameLayout2;
        this.WakelockPlusApiCompanioncodec2 = view2;
        this.WakelockPlusApiCodec = guideLineView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = frameLayout3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = includeDetailHeaderWatchlistBinding;
        this.ArtificialStackFrames = imageView3;
        this.CoroutineDebuggingKt = imageView4;
        this._BOUNDARY = xPStatusView;
        this.ICustomTabsCallback = lineChartView;
        this._CREATION = layoutLineDescriptionChartBinding;
        this.ICustomTabsCallbackStubProxy = somaTextView;
        this.ICustomTabsCallbackStub = motionLayout;
        this.ICustomTabsCallback_Parcel = xPProgressView;
        this.ICustomTabsService = xPProgressView2;
        this.ICustomTabsServiceDefault = recyclerView;
        this.ICustomTabsServiceStubProxy = simpleBarChartView;
        this.IEngagementSignalsCallback = somaTextView2;
        this.ICustomTabsServiceStub = somaTextView3;
        this.ICustomTabsService_Parcel = xPSimpleFilter;
        this.IEngagementSignalsCallbackDefault = somaToolbar;
        this.IEngagementSignalsCallbackStubProxy = viewFlipper2;
        this.IEngagementSignalsCallbackStub = viewFlipper3;
    }

    public static ActivityWatchlistDetailBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 33;
        IPostMessageService = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(layoutInflater, DataBindingUtil.getDefaultComponent());
            throw null;
        }
        ActivityWatchlistDetailBinding activityWatchlistDetailBindingFlutterError = FlutterError(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i3 = IPostMessageService + 125;
        IEngagementSignalsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return activityWatchlistDetailBindingFlutterError;
    }

    @Deprecated
    private static ActivityWatchlistDetailBinding FlutterError(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback_Parcel + 33;
        IPostMessageService = i2 % 128;
        int i3 = i2 % 2;
        return (ActivityWatchlistDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessage, null, false, obj);
    }
}
