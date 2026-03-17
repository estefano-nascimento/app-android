package br.com.xpinc.finance.transference.receipt.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityCollapsedTransferReceiptBinding extends ViewDataBinding {

    @Bindable
    protected CollapsedTransferReceiptViewModel ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaCellItemView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final ImageView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaToolbar WakelockPlusApiCompanion;

    public abstract void FlutterError(CollapsedTransferReceiptViewModel collapsedTransferReceiptViewModel);

    protected ActivityCollapsedTransferReceiptBinding(Object obj, View view, SomaCellItemView somaCellItemView, LinearLayout linearLayout, ConstraintLayout constraintLayout, SomaButton somaButton, SomaTextView somaTextView, SomaToolbar somaToolbar, ImageView imageView) {
        super(obj, view, 1);
        this.IsEnabledMessage = somaCellItemView;
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.ToggleMessage = somaTextView;
        this.WakelockPlusApiCompanion = somaToolbar;
        this.Messages_gKt = imageView;
    }
}
