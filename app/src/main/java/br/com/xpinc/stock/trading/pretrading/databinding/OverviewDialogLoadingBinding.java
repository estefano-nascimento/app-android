package br.com.xpinc.stock.trading.pretrading.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class OverviewDialogLoadingBinding extends ViewDataBinding {
    public final CardView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final CardView FlutterError;
    public final View IsEnabledMessage;

    protected OverviewDialogLoadingBinding(Object obj, View view, View view2, ConstraintLayout constraintLayout, CardView cardView, CardView cardView2) {
        super(obj, view, 0);
        this.IsEnabledMessage = view2;
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = cardView;
        this.FlutterError = cardView2;
    }
}
