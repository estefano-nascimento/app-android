package br.com.xpinc.finance.transference.lobby.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel;
import br.com.xpinc.financecomponenents.cell.FinanceCellBetweenMyXpAccountsView;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityBankTransferLobbyBinding extends ViewDataBinding {
    public final SomaToolbar ColorUtils;
    public final SomaCellItemView ColorUtilsCompanion;

    @Bindable
    protected BankTransferLobbyViewModel FlutterError;
    public final FinanceCellBetweenMyXpAccountsView IsEnabledMessage;
    public final SomaCellItemView IsEnabledMessageCompanion;

    public abstract void FlutterError(BankTransferLobbyViewModel bankTransferLobbyViewModel);

    protected ActivityBankTransferLobbyBinding(Object obj, View view, FinanceCellBetweenMyXpAccountsView financeCellBetweenMyXpAccountsView, SomaCellItemView somaCellItemView, SomaCellItemView somaCellItemView2, SomaToolbar somaToolbar) {
        super(obj, view, 5);
        this.IsEnabledMessage = financeCellBetweenMyXpAccountsView;
        this.ColorUtilsCompanion = somaCellItemView;
        this.IsEnabledMessageCompanion = somaCellItemView2;
        this.ColorUtils = somaToolbar;
    }
}
