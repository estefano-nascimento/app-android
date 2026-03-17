package br.com.xpinc.credit.component.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.credit.component.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewContractItemBodyInfoBinding extends ViewDataBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;

    protected ViewContractItemBodyInfoBinding(Object obj, View view, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = somaTextView;
        this.FlutterError = somaTextView2;
    }

    public static ViewContractItemBodyInfoBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtilsCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static ViewContractItemBodyInfoBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        ViewContractItemBodyInfoBinding viewContractItemBodyInfoBinding = (ViewContractItemBodyInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 == 0 ? R.layout.IsEnabledMessage : R.layout.IsEnabledMessage, viewGroup, false, obj);
        int i3 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return viewContractItemBodyInfoBinding;
    }
}
