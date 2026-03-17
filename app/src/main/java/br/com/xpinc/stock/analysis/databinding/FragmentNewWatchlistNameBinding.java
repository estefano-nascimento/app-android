package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentNewWatchlistNameBinding extends ViewDataBinding {
    public final TextInputLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final TextInputEditText FlutterError;
    public final TextInputEditText IsEnabledMessage;

    @Bindable
    protected CreateWatchListViewModel IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessageCompanion;

    public abstract void ColorUtils(CreateWatchListViewModel createWatchListViewModel);

    protected FragmentNewWatchlistNameBinding(Object obj, View view, TextInputLayout textInputLayout, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.ColorUtils = textInputLayout;
        this.FlutterError = textInputEditText;
        this.IsEnabledMessage = textInputEditText2;
        this.ColorUtilsCompanion = somaTextView;
        this.ToggleMessageCompanion = somaTextView2;
    }
}
