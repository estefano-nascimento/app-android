package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewFinanceItemContactHeaderBinding extends ViewDataBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;

    protected ViewFinanceItemContactHeaderBinding(Object obj, View view, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        super(obj, view, 0);
        this.FlutterError = imageView;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
        this.ColorUtils = somaTextView3;
    }

    public static ViewFinanceItemContactHeaderBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewFinanceItemContactHeaderBinding viewFinanceItemContactHeaderBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = IsEnabledMessageCompanion + 83;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewFinanceItemContactHeaderBindingIsEnabledMessage;
    }

    @Deprecated
    private static ViewFinanceItemContactHeaderBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewFinanceItemContactHeaderBinding viewFinanceItemContactHeaderBinding = (ViewFinanceItemContactHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.FlutterError, viewGroup, false, obj);
        int i4 = IsEnabledMessageCompanion + 81;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewFinanceItemContactHeaderBinding;
        }
        throw null;
    }
}
