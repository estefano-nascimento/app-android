package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;
import br.com.xpinc.stock.widget.xpviewcomponents.banner.ServiceDialog;
import com.xpinc.soma.infoview.SomaInfoView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentWatchlistBinding extends ViewDataBinding {
    public final View ArtificialStackFrames;
    public final ServiceDialog ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final RecyclerView CoroutineDebuggingKt;
    public final XPUnderButtonStock FlutterError;
    public final SomaTextView ICustomTabsCallback;
    public final NestedScrollView ICustomTabsCallbackDefault;
    public final SomaTextView ICustomTabsCallbackStub;
    public final WatchlistFragmentLoadingStateBinding ICustomTabsCallbackStubProxy;
    public final SomaInfoView ICustomTabsCallback_Parcel;
    public final ViewFlipper ICustomTabsServiceDefault;
    public final LinearLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final SomaXpFeedbackMessageView Messages_gKt;
    public final ImageView ToggleMessage;
    public final ImageView ToggleMessageCompanion;
    public final XPStatusView WakelockPlusApi;
    public final ImageView WakelockPlusApiCodec;
    public final ConstraintLayout WakelockPlusApiCompanion;
    public final ServiceDialog WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Bindable
    protected WatchlistViewModel WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final ViewFlipper WakelockPlusApiCompanioncodec2;
    public final OptionPreviewWithButtonView _BOUNDARY;
    public final SomaTextView _CREATION;

    public abstract void IsEnabledMessageCompanion(WatchlistViewModel watchlistViewModel);

    protected FragmentWatchlistBinding(Object obj, View view, XPUnderButtonStock xPUnderButtonStock, ServiceDialog serviceDialog, ConstraintLayout constraintLayout, View view2, LinearLayout linearLayout, ConstraintLayout constraintLayout2, SomaXpFeedbackMessageView somaXpFeedbackMessageView, ImageView imageView, ImageView imageView2, XPStatusView xPStatusView, ImageView imageView3, ViewFlipper viewFlipper, ServiceDialog serviceDialog2, View view3, OptionPreviewWithButtonView optionPreviewWithButtonView, RecyclerView recyclerView, NestedScrollView nestedScrollView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaInfoView somaInfoView, ViewFlipper viewFlipper2, WatchlistFragmentLoadingStateBinding watchlistFragmentLoadingStateBinding) {
        super(obj, view, 3);
        this.FlutterError = xPUnderButtonStock;
        this.ColorUtils = serviceDialog;
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = view2;
        this.IsEnabledMessage = linearLayout;
        this.WakelockPlusApiCompanion = constraintLayout2;
        this.Messages_gKt = somaXpFeedbackMessageView;
        this.ToggleMessageCompanion = imageView;
        this.ToggleMessage = imageView2;
        this.WakelockPlusApi = xPStatusView;
        this.WakelockPlusApiCodec = imageView3;
        this.WakelockPlusApiCompanioncodec2 = viewFlipper;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = serviceDialog2;
        this.ArtificialStackFrames = view3;
        this._BOUNDARY = optionPreviewWithButtonView;
        this.CoroutineDebuggingKt = recyclerView;
        this.ICustomTabsCallbackDefault = nestedScrollView;
        this._CREATION = somaTextView;
        this.ICustomTabsCallback = somaTextView2;
        this.ICustomTabsCallbackStub = somaTextView3;
        this.ICustomTabsCallback_Parcel = somaInfoView;
        this.ICustomTabsServiceDefault = viewFlipper2;
        this.ICustomTabsCallbackStubProxy = watchlistFragmentLoadingStateBinding;
    }
}
