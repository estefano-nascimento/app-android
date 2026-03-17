package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.ViewFlipper;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentWatchlistsBottomSheetBinding extends ViewDataBinding {
    public final SomaButton ColorUtils;
    public final ProgressBar ColorUtilsCompanion;

    @Bindable
    protected String FlutterError;

    @Bindable
    protected WatchlistBottomSheetViewModel IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;
    public final ViewFlipper ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    public abstract void ColorUtils(WatchlistBottomSheetViewModel watchlistBottomSheetViewModel);

    public abstract void ColorUtilsCompanion(String str);

    protected FragmentWatchlistsBottomSheetBinding(Object obj, View view, SomaButton somaButton, ProgressBar progressBar, RecyclerView recyclerView, SomaTextView somaTextView, SomaTextView somaTextView2, View view2, ViewFlipper viewFlipper) {
        super(obj, view, 0);
        this.ColorUtils = somaButton;
        this.ColorUtilsCompanion = progressBar;
        this.IsEnabledMessageCompanion = recyclerView;
        this.WakelockPlusApiCompanion = somaTextView;
        this.ToggleMessageCompanion = somaTextView2;
        this.WakelockPlusApi = view2;
        this.ToggleMessage = viewFlipper;
    }
}
