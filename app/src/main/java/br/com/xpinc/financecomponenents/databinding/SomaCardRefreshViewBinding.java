package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SomaCardRefreshViewBinding extends ViewDataBinding {
    public final SomaTextView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final AppCompatImageView IsEnabledMessageCompanion;

    protected SomaCardRefreshViewBinding(Object obj, View view, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = somaTextView;
    }
}
