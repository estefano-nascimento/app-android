package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityRenameTradeListBinding extends ViewDataBinding {
    public final SomaLoadingButton ColorUtils;
    public final TextInputEditText ColorUtilsCompanion;
    public final TextInputEditText FlutterError;

    @Bindable
    protected RenameWatchlistViewModel IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final SomaToolbar ToggleMessageCompanion;

    public abstract void ColorUtilsCompanion(RenameWatchlistViewModel renameWatchlistViewModel);

    protected ActivityRenameTradeListBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, ConstraintLayout constraintLayout, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, SomaToolbar somaToolbar) {
        super(obj, view, 2);
        this.ColorUtils = somaLoadingButton;
        this.IsEnabledMessageCompanion = constraintLayout;
        this.FlutterError = textInputEditText;
        this.ColorUtilsCompanion = textInputEditText2;
        this.ToggleMessageCompanion = somaToolbar;
    }
}
