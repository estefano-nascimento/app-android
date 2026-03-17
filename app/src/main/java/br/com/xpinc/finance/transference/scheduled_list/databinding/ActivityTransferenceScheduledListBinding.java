package br.com.xpinc.finance.transference.scheduled_list.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListViewModel;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityTransferenceScheduledListBinding extends ViewDataBinding {

    @Bindable
    protected TransferenceScheduledListViewModel ColorUtils;
    public final SomaToolbar ColorUtilsCompanion;
    public final SomaXpErrorView FlutterError;
    public final RecyclerView IsEnabledMessageCompanion;

    public abstract void FlutterError(TransferenceScheduledListViewModel transferenceScheduledListViewModel);

    protected ActivityTransferenceScheduledListBinding(Object obj, View view, SomaXpErrorView somaXpErrorView, RecyclerView recyclerView, SomaToolbar somaToolbar) {
        super(obj, view, 1);
        this.FlutterError = somaXpErrorView;
        this.IsEnabledMessageCompanion = recyclerView;
        this.ColorUtilsCompanion = somaToolbar;
    }
}
