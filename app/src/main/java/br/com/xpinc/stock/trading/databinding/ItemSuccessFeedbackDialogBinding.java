package br.com.xpinc.stock.trading.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemSuccessFeedbackDialogBinding extends ViewDataBinding {
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ItemSuccessFeedbackDialogBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }
}
