package br.com.xpinc.finance.investment.account.home.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.finance.investment.account.home.R;
import br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView;
import br.com.xpinc.financecomponenents.cell.futureinformation.FinanceFutureInformationView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.sheetaction.ActionView;
import br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.toggles.SomaEyeToggle;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityInvestmentAccountHomeBinding implements ViewBinding {
    private static int ICustomTabsCallbackDefault = 1;
    private static int _BOUNDARY;
    public final SomaTextView ArtificialStackFrames;
    public final LinearLayout ColorUtils;
    public final FinanceBalanceWidgetView ColorUtilsCompanion;
    private final ConstraintLayout CoroutineDebuggingKt;
    public final ActionView FlutterError;
    public final ViewFlipper ICustomTabsCallback;
    public final SomaEyeToggle IsEnabledMessage;
    public final SomaXpErrorView IsEnabledMessageCompanion;
    public final SomaXpProgressPullToRefreshView Messages_gKt;
    public final ImageView ToggleMessage;
    public final SomaHideableTextView ToggleMessageCompanion;
    public final RecyclerView WakelockPlusApi;
    public final SomaDialog WakelockPlusApiCodec;
    public final FinanceFutureInformationView WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaHideableTextView WakelockPlusApiCompanioncodec2;
    public final SomaToolbar _CREATION;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 15;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = ICustomTabsCallbackDefault + 7;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            return constraintLayoutColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private ActivityInvestmentAccountHomeBinding(ConstraintLayout constraintLayout, ActionView actionView, LinearLayout linearLayout, SomaXpErrorView somaXpErrorView, SomaEyeToggle somaEyeToggle, FinanceBalanceWidgetView financeBalanceWidgetView, FinanceFutureInformationView financeFutureInformationView, SomaHideableTextView somaHideableTextView, ImageView imageView, SomaXpProgressPullToRefreshView somaXpProgressPullToRefreshView, RecyclerView recyclerView, SomaDialog somaDialog, SomaTextView somaTextView, SomaHideableTextView somaHideableTextView2, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaToolbar somaToolbar, ViewFlipper viewFlipper) {
        this.CoroutineDebuggingKt = constraintLayout;
        this.FlutterError = actionView;
        this.ColorUtils = linearLayout;
        this.IsEnabledMessageCompanion = somaXpErrorView;
        this.IsEnabledMessage = somaEyeToggle;
        this.ColorUtilsCompanion = financeBalanceWidgetView;
        this.WakelockPlusApiCompanion = financeFutureInformationView;
        this.ToggleMessageCompanion = somaHideableTextView;
        this.ToggleMessage = imageView;
        this.Messages_gKt = somaXpProgressPullToRefreshView;
        this.WakelockPlusApi = recyclerView;
        this.WakelockPlusApiCodec = somaDialog;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView;
        this.WakelockPlusApiCompanioncodec2 = somaHideableTextView2;
        this.ArtificialStackFrames = somaTextView2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaTextView3;
        this._CREATION = somaToolbar;
        this.ICustomTabsCallback = viewFlipper;
    }

    public static ActivityInvestmentAccountHomeBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 81;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(layoutInflater);
        }
        ColorUtilsCompanion(layoutInflater);
        throw null;
    }

    private static ActivityInvestmentAccountHomeBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 105;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ActivityInvestmentAccountHomeBinding activityInvestmentAccountHomeBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false));
        int i4 = ICustomTabsCallbackDefault + 21;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return activityInvestmentAccountHomeBindingIsEnabledMessage;
    }

    private static ActivityInvestmentAccountHomeBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 45;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i3 = R.id.IsEnabledMessageCompanion;
        ActionView actionView = (ActionView) ViewBindings.findChildViewById(view, i3);
        if (actionView != null) {
            int i4 = ICustomTabsCallbackDefault + 85;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            i3 = R.id.ColorUtils;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i3);
            if (linearLayout != null) {
                i3 = R.id.ColorUtilsCompanion;
                SomaXpErrorView somaXpErrorView = (SomaXpErrorView) ViewBindings.findChildViewById(view, i3);
                if (somaXpErrorView != null) {
                    i3 = R.id.FlutterError;
                    SomaEyeToggle somaEyeToggle = (SomaEyeToggle) ViewBindings.findChildViewById(view, i3);
                    if (somaEyeToggle != null) {
                        i3 = R.id.IsEnabledMessage;
                        FinanceBalanceWidgetView financeBalanceWidgetView = (FinanceBalanceWidgetView) ViewBindings.findChildViewById(view, i3);
                        if (financeBalanceWidgetView != null) {
                            int i5 = ICustomTabsCallbackDefault + 81;
                            _BOUNDARY = i5 % 128;
                            if (i5 % 2 != 0) {
                                throw null;
                            }
                            i3 = R.id.Messages_gKt;
                            FinanceFutureInformationView financeFutureInformationView = (FinanceFutureInformationView) ViewBindings.findChildViewById(view, i3);
                            if (financeFutureInformationView != null) {
                                i3 = R.id.WakelockPlusApi;
                                SomaHideableTextView somaHideableTextView = (SomaHideableTextView) ViewBindings.findChildViewById(view, i3);
                                if (somaHideableTextView != null) {
                                    int i6 = _BOUNDARY + 69;
                                    ICustomTabsCallbackDefault = i6 % 128;
                                    int i7 = i6 % 2;
                                    i3 = R.id.WakelockPlusApiCompanion;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
                                    if (imageView != null) {
                                        i3 = R.id.ToggleMessage;
                                        SomaXpProgressPullToRefreshView somaXpProgressPullToRefreshView = (SomaXpProgressPullToRefreshView) ViewBindings.findChildViewById(view, i3);
                                        if (somaXpProgressPullToRefreshView != null) {
                                            i3 = R.id.ToggleMessageCompanion;
                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i3);
                                            if (recyclerView != null) {
                                                i3 = R.id.ArtificialStackFrames;
                                                SomaDialog somaDialog = (SomaDialog) ViewBindings.findChildViewById(view, i3);
                                                if (somaDialog != null) {
                                                    i3 = R.id.WakelockPlusApiCompanioncodec2;
                                                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                                                    if (somaTextView != null) {
                                                        int i8 = _BOUNDARY + 9;
                                                        ICustomTabsCallbackDefault = i8 % 128;
                                                        if (i8 % 2 == 0) {
                                                            throw null;
                                                        }
                                                        i3 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                                                        SomaHideableTextView somaHideableTextView2 = (SomaHideableTextView) ViewBindings.findChildViewById(view, i3);
                                                        if (somaHideableTextView2 != null) {
                                                            i3 = R.id.WakelockPlusApiCodec;
                                                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                                                            if (somaTextView2 != null) {
                                                                int i9 = ICustomTabsCallbackDefault + 105;
                                                                _BOUNDARY = i9 % 128;
                                                                if (i9 % 2 != 0) {
                                                                    obj.hashCode();
                                                                    throw null;
                                                                }
                                                                i3 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                                                                if (somaTextView3 != null) {
                                                                    int i10 = _BOUNDARY + 21;
                                                                    ICustomTabsCallbackDefault = i10 % 128;
                                                                    int i11 = i10 % 2;
                                                                    i3 = R.id.ICustomTabsCallbackDefault;
                                                                    SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i3);
                                                                    if (somaToolbar != null) {
                                                                        i3 = R.id.CoroutineDebuggingKt;
                                                                        ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i3);
                                                                        if (viewFlipper != null) {
                                                                            return new ActivityInvestmentAccountHomeBinding((ConstraintLayout) view, actionView, linearLayout, somaXpErrorView, somaEyeToggle, financeBalanceWidgetView, financeFutureInformationView, somaHideableTextView, imageView, somaXpProgressPullToRefreshView, recyclerView, somaDialog, somaTextView, somaHideableTextView2, somaTextView2, somaTextView3, somaToolbar, viewFlipper);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 43;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.CoroutineDebuggingKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
