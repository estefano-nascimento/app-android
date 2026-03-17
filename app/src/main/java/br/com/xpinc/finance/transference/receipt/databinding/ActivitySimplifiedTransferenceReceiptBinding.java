package br.com.xpinc.finance.transference.receipt.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.cells.SomaXpStatusCell;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivitySimplifiedTransferenceReceiptBinding extends ViewDataBinding {
    public final ConstraintLayout ColorUtils;
    public final SomaXpStatusCell ColorUtilsCompanion;
    public final SomaXpInfoSheetView FlutterError;
    public final SomaDialog IsEnabledMessage;
    public final SomaXpInfoSheetView IsEnabledMessageCompanion;
    public final SomaButton Messages_gKt;
    public final ImageView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaToolbar WakelockPlusApiCompanion;

    protected ActivitySimplifiedTransferenceReceiptBinding(Object obj, View view, ConstraintLayout constraintLayout, SomaXpInfoSheetView somaXpInfoSheetView, SomaXpInfoSheetView somaXpInfoSheetView2, SomaDialog somaDialog, SomaXpStatusCell somaXpStatusCell, SomaTextView somaTextView, SomaToolbar somaToolbar, SomaButton somaButton, ImageView imageView) {
        super(obj, view, 0);
        this.ColorUtils = constraintLayout;
        this.FlutterError = somaXpInfoSheetView;
        this.IsEnabledMessageCompanion = somaXpInfoSheetView2;
        this.IsEnabledMessage = somaDialog;
        this.ColorUtilsCompanion = somaXpStatusCell;
        this.ToggleMessageCompanion = somaTextView;
        this.WakelockPlusApiCompanion = somaToolbar;
        this.Messages_gKt = somaButton;
        this.ToggleMessage = imageView;
    }
}
