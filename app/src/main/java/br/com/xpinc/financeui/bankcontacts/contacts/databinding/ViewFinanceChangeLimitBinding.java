package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewFinanceChangeLimitBinding extends ViewDataBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final LinkText IsEnabledMessageCompanion;

    protected ViewFinanceChangeLimitBinding(Object obj, View view, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = linkText;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
    }

    public static ViewFinanceChangeLimitBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewFinanceChangeLimitBinding viewFinanceChangeLimitBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return viewFinanceChangeLimitBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static ViewFinanceChangeLimitBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewFinanceChangeLimitBinding viewFinanceChangeLimitBinding = (ViewFinanceChangeLimitBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtilsCompanion, viewGroup, false, obj);
        int i4 = IsEnabledMessage + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return viewFinanceChangeLimitBinding;
    }
}
