package br.com.xpinc.pix.withdraw.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityPixWithdrawLandingInfoBinding extends ViewDataBinding {
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaToolbar IsEnabledMessageCompanion;

    protected ActivityPixWithdrawLandingInfoBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.IsEnabledMessageCompanion = somaToolbar;
    }
}
