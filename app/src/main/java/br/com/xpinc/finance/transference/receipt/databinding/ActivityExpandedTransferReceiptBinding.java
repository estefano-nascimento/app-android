package br.com.xpinc.finance.transference.receipt.databinding;

import android.view.View;
import android.widget.ListView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel;
import br.com.xpinc.financecomponenents.headerView.HeaderView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityExpandedTransferReceiptBinding extends ViewDataBinding {

    @Bindable
    protected ExpandedTransferReceiptViewModel ColorUtils;
    public final HeaderView ColorUtilsCompanion;
    public final SomaToolbar FlutterError;
    public final SomaLoadingButton IsEnabledMessage;
    public final ListView IsEnabledMessageCompanion;

    public abstract void FlutterError(ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel);

    protected ActivityExpandedTransferReceiptBinding(Object obj, View view, HeaderView headerView, ListView listView, SomaLoadingButton somaLoadingButton, SomaToolbar somaToolbar) {
        super(obj, view, 2);
        this.ColorUtilsCompanion = headerView;
        this.IsEnabledMessageCompanion = listView;
        this.IsEnabledMessage = somaLoadingButton;
        this.FlutterError = somaToolbar;
    }
}
