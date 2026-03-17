package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityAddSymbolBinding extends ViewDataBinding {
    public final SomaToolbar ColorUtilsCompanion;
    public final FrameLayout FlutterError;
    public final SomaLoadingButton IsEnabledMessage;

    @Bindable
    protected AddSymbolViewModel IsEnabledMessageCompanion;

    public abstract void IsEnabledMessageCompanion(AddSymbolViewModel addSymbolViewModel);

    protected ActivityAddSymbolBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, FrameLayout frameLayout, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaLoadingButton;
        this.FlutterError = frameLayout;
        this.ColorUtilsCompanion = somaToolbar;
    }
}
