package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.cell.FinanceCellBetweenMyXpAccountsView;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.google.android.material.appbar.AppBarLayout;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityBankContactsBinding extends ViewDataBinding {
    public final LinearLayout ArtificialStackFrames;
    public final FinanceCellBetweenMyXpAccountsView ColorUtils;
    public final SomaXpErrorView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final AppBarLayout IsEnabledMessage;
    public final SomaXpSimpleFilterView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;

    @Bindable
    protected BankContactsViewModel ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final RecyclerView WakelockPlusApi;
    public final SomaToolbar WakelockPlusApiCodec;
    public final RecyclerView WakelockPlusApiCompanion;
    public final ViewFlipper WakelockPlusApiCompanionExternalSyntheticLambda0;

    public abstract void IsEnabledMessage(BankContactsViewModel bankContactsViewModel);

    protected ActivityBankContactsBinding(Object obj, View view, AppBarLayout appBarLayout, SomaXpErrorView somaXpErrorView, LinearLayout linearLayout, SomaXpSimpleFilterView somaXpSimpleFilterView, FinanceCellBetweenMyXpAccountsView financeCellBetweenMyXpAccountsView, RecyclerView recyclerView, RecyclerView recyclerView2, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar, ViewFlipper viewFlipper, LinearLayout linearLayout2) {
        super(obj, view, 3);
        this.IsEnabledMessage = appBarLayout;
        this.ColorUtilsCompanion = somaXpErrorView;
        this.FlutterError = linearLayout;
        this.IsEnabledMessageCompanion = somaXpSimpleFilterView;
        this.ColorUtils = financeCellBetweenMyXpAccountsView;
        this.WakelockPlusApi = recyclerView;
        this.WakelockPlusApiCompanion = recyclerView2;
        this.ToggleMessageCompanion = somaTextView;
        this.Messages_gKt = somaTextView2;
        this.WakelockPlusApiCodec = somaToolbar;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = viewFlipper;
        this.ArtificialStackFrames = linearLayout2;
    }
}
