package br.com.xpinc.stock.management.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityOrderpositionOrderatableBinding extends ViewDataBinding {
    public final SomaTextView ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaToolbar IsEnabledMessageCompanion;

    protected ActivityOrderpositionOrderatableBinding(Object obj, View view, SomaButton somaButton, RecyclerView recyclerView, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.FlutterError = somaButton;
        this.ColorUtilsCompanion = recyclerView;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = somaToolbar;
    }
}
