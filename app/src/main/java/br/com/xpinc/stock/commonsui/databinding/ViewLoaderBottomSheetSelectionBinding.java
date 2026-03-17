package br.com.xpinc.stock.commonsui.databinding;

import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewLoaderBottomSheetSelectionBinding extends ViewDataBinding {
    public final SomaButton ColorUtils;

    @Bindable
    protected LoadingSelectionViewModel ColorUtilsCompanion;
    public final Group FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final ProgressBar IsEnabledMessageCompanion;
    public final RecyclerView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    public abstract void FlutterError(LoadingSelectionViewModel loadingSelectionViewModel);

    protected ViewLoaderBottomSheetSelectionBinding(Object obj, View view, SomaButton somaButton, ConstraintLayout constraintLayout, Group group, ProgressBar progressBar, RecyclerView recyclerView, SomaTextView somaTextView, SomaTextView somaTextView2, View view2) {
        super(obj, view, 0);
        this.ColorUtils = somaButton;
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = group;
        this.IsEnabledMessageCompanion = progressBar;
        this.ToggleMessage = recyclerView;
        this.WakelockPlusApi = somaTextView;
        this.ToggleMessageCompanion = somaTextView2;
        this.WakelockPlusApiCompanion = view2;
    }
}
