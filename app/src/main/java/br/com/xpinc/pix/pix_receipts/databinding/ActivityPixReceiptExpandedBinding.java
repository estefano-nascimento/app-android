package br.com.xpinc.pix.pix_receipts.databinding;

import android.view.View;
import android.widget.ListView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.headerView.HeaderView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityPixReceiptExpandedBinding extends ViewDataBinding {

    @Bindable
    protected PixReceiptExpandedViewModel ColorUtils;
    public final SomaXpErrorView ColorUtilsCompanion;
    public final SomaLoadingButton FlutterError;
    public final ListView IsEnabledMessage;
    public final HeaderView IsEnabledMessageCompanion;
    public final SomaToolbar ToggleMessage;

    public abstract void IsEnabledMessageCompanion(PixReceiptExpandedViewModel pixReceiptExpandedViewModel);

    protected ActivityPixReceiptExpandedBinding(Object obj, View view, HeaderView headerView, ListView listView, SomaLoadingButton somaLoadingButton, SomaXpErrorView somaXpErrorView, SomaToolbar somaToolbar) {
        super(obj, view, 2);
        this.IsEnabledMessageCompanion = headerView;
        this.IsEnabledMessage = listView;
        this.FlutterError = somaLoadingButton;
        this.ColorUtilsCompanion = somaXpErrorView;
        this.ToggleMessage = somaToolbar;
    }
}
