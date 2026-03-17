package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentSymbolSearchBinding extends ViewDataBinding {
    public final RecyclerView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final RecyclerView FlutterError;

    @Bindable
    protected SymbolSearchViewModel IsEnabledMessage;
    public final XPStatusView IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessage;
    public final View ToggleMessageCompanion;

    public abstract void ColorUtilsCompanion(SymbolSearchViewModel symbolSearchViewModel);

    protected FragmentSymbolSearchBinding(Object obj, View view, XPStatusView xPStatusView, RecyclerView recyclerView, RecyclerView recyclerView2, ConstraintLayout constraintLayout, SomaTextView somaTextView, View view2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = xPStatusView;
        this.ColorUtils = recyclerView;
        this.FlutterError = recyclerView2;
        this.ColorUtilsCompanion = constraintLayout;
        this.ToggleMessage = somaTextView;
        this.ToggleMessageCompanion = view2;
    }
}
