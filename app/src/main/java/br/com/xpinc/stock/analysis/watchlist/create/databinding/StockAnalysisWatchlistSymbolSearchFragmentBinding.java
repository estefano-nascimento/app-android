package br.com.xpinc.stock.analysis.watchlist.create.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.analysis.watchlist.create.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisWatchlistSymbolSearchFragmentBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    public final RecyclerView ColorUtils;
    public final View ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final RecyclerView IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 115;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private StockAnalysisWatchlistSymbolSearchFragmentBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, ConstraintLayout constraintLayout2, RecyclerView recyclerView, RecyclerView recyclerView2, View view) {
        this.ToggleMessage = constraintLayout;
        this.FlutterError = somaTextView;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.IsEnabledMessage = recyclerView;
        this.ColorUtils = recyclerView2;
        this.ColorUtilsCompanion = view;
    }

    public static StockAnalysisWatchlistSymbolSearchFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(layoutInflater);
            throw null;
        }
        StockAnalysisWatchlistSymbolSearchFragmentBinding stockAnalysisWatchlistSymbolSearchFragmentBindingColorUtils = ColorUtils(layoutInflater);
        int i3 = Messages_gKt + 41;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return stockAnalysisWatchlistSymbolSearchFragmentBindingColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private static StockAnalysisWatchlistSymbolSearchFragmentBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistSymbolSearchFragmentBinding stockAnalysisWatchlistSymbolSearchFragmentBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 5;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stockAnalysisWatchlistSymbolSearchFragmentBindingFlutterError;
    }

    private static StockAnalysisWatchlistSymbolSearchFragmentBinding FlutterError(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessage;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i4 = R.id.ArtificialStackFrames;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i4);
            if (recyclerView != null) {
                int i5 = ToggleMessageCompanion + 43;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i4);
                if (recyclerView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i4 = R.id.CoroutineDebuggingKt))) != null) {
                    return new StockAnalysisWatchlistSymbolSearchFragmentBinding(constraintLayout, somaTextView, constraintLayout, recyclerView, recyclerView2, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 45;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i5 = i2 + 83;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
