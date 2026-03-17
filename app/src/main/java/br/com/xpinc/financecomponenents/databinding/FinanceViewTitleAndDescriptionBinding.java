package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceViewTitleAndDescriptionBinding extends ViewDataBinding {

    @Bindable
    protected String ColorUtils;
    public final SomaTextView ColorUtilsCompanion;

    @Bindable
    protected String IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    public abstract void ColorUtilsCompanion(String str);

    public abstract void IsEnabledMessageCompanion(String str);

    protected FinanceViewTitleAndDescriptionBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }
}
