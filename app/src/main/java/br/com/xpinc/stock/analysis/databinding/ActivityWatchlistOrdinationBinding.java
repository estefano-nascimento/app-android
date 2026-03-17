package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityWatchlistOrdinationBinding extends ViewDataBinding {
    public final SomaToolbar ColorUtils;
    public final SomaLoadingButton ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;

    @Bindable
    protected WatchlistOrdinationViewModel IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;

    public abstract void ColorUtilsCompanion(WatchlistOrdinationViewModel watchlistOrdinationViewModel);

    protected ActivityWatchlistOrdinationBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, RecyclerView recyclerView, ConstraintLayout constraintLayout, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaLoadingButton;
        this.IsEnabledMessageCompanion = recyclerView;
        this.FlutterError = constraintLayout;
        this.ColorUtils = somaToolbar;
    }
}
