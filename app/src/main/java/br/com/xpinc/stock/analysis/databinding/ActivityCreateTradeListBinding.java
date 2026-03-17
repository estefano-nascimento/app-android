package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityCreateTradeListBinding extends ViewDataBinding {
    public final FrameLayout ColorUtils;
    public final SomaLoadingButton ColorUtilsCompanion;

    @Bindable
    protected CreateWatchListViewModel FlutterError;
    public final ProgressBar IsEnabledMessage;
    public final SomaToolbar IsEnabledMessageCompanion;

    public abstract void ColorUtils(CreateWatchListViewModel createWatchListViewModel);

    protected ActivityCreateTradeListBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, FrameLayout frameLayout, ProgressBar progressBar, SomaToolbar somaToolbar) {
        super(obj, view, 1);
        this.ColorUtilsCompanion = somaLoadingButton;
        this.ColorUtils = frameLayout;
        this.IsEnabledMessage = progressBar;
        this.IsEnabledMessageCompanion = somaToolbar;
    }
}
