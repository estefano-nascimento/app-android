package br.com.xpinc.pix.withdraw.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesViewModel;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityPixWithdrawPlacesBinding extends ViewDataBinding {

    @Bindable
    protected PixWithdrawPlacesViewModel FlutterError;
    public final SomaToolbar IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;

    public abstract void FlutterError(PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel);

    protected ActivityPixWithdrawPlacesBinding(Object obj, View view, RecyclerView recyclerView, SomaToolbar somaToolbar) {
        super(obj, view, 1);
        this.IsEnabledMessageCompanion = recyclerView;
        this.IsEnabledMessage = somaToolbar;
    }
}
