package br.com.xpinc.finance.digitalaccount.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel;
import br.com.xpinc.financecomponenents.balanceWidget.FinanceXpBalanceCardView;
import br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView;
import br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSM;
import com.xpinc.soma.toggles.SomaEyeToggle;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentDigitalAccountHomeBinding extends ViewDataBinding {
    public final FinanceXpBalanceCardView ArtificialStackFrames;
    public final SomaEyeToggle ColorUtils;

    @Bindable
    protected DigitalAccountHomeViewModel ColorUtilsCompanion;
    public final ViewFlipper CoroutineDebuggingKt;
    public final SomaXpErrorView FlutterError;
    public final FinanceBalanceWidgetView IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final SomaXpProgressPullToRefreshView Messages_gKt;
    public final SomaButton ToggleMessage;
    public final RelativeLayout ToggleMessageCompanion;
    public final RecyclerView WakelockPlusApi;
    public final LinkText WakelockPlusApiCodec;
    public final NestedScrollView WakelockPlusApiCompanion;
    public final SomaXpBannerButtonView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaDialog WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaShortcutSM WakelockPlusApiCompanioncodec2;
    public final SomaToolbar _CREATION;

    public abstract void ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel);

    protected FragmentDigitalAccountHomeBinding(Object obj, View view, ConstraintLayout constraintLayout, SomaXpErrorView somaXpErrorView, SomaEyeToggle somaEyeToggle, FinanceBalanceWidgetView financeBalanceWidgetView, NestedScrollView nestedScrollView, SomaXpProgressPullToRefreshView somaXpProgressPullToRefreshView, RecyclerView recyclerView, RelativeLayout relativeLayout, SomaButton somaButton, SomaShortcutSM somaShortcutSM, SomaDialog somaDialog, LinkText linkText, SomaXpBannerButtonView somaXpBannerButtonView, FinanceXpBalanceCardView financeXpBalanceCardView, SomaToolbar somaToolbar, ViewFlipper viewFlipper) {
        super(obj, view, 5);
        this.IsEnabledMessageCompanion = constraintLayout;
        this.FlutterError = somaXpErrorView;
        this.ColorUtils = somaEyeToggle;
        this.IsEnabledMessage = financeBalanceWidgetView;
        this.WakelockPlusApiCompanion = nestedScrollView;
        this.Messages_gKt = somaXpProgressPullToRefreshView;
        this.WakelockPlusApi = recyclerView;
        this.ToggleMessageCompanion = relativeLayout;
        this.ToggleMessage = somaButton;
        this.WakelockPlusApiCompanioncodec2 = somaShortcutSM;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaDialog;
        this.WakelockPlusApiCodec = linkText;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaXpBannerButtonView;
        this.ArtificialStackFrames = financeXpBalanceCardView;
        this._CREATION = somaToolbar;
        this.CoroutineDebuggingKt = viewFlipper;
    }
}
