package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceViewCellListOneLineDefaultBinding extends ViewDataBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final AppCompatImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final AppCompatImageView IsEnabledMessageCompanion;

    protected FinanceViewCellListOneLineDefaultBinding(Object obj, View view, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = appCompatImageView;
        this.IsEnabledMessageCompanion = appCompatImageView2;
        this.FlutterError = somaTextView;
    }

    public static FinanceViewCellListOneLineDefaultBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FinanceViewCellListOneLineDefaultBinding financeViewCellListOneLineDefaultBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return financeViewCellListOneLineDefaultBindingIsEnabledMessage;
    }

    @Deprecated
    private static FinanceViewCellListOneLineDefaultBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        FinanceViewCellListOneLineDefaultBinding financeViewCellListOneLineDefaultBinding = (FinanceViewCellListOneLineDefaultBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 != 0 ? R.layout.ICustomTabsCallback : R.layout.ICustomTabsCallback, viewGroup, true, obj);
        int i3 = IsEnabledMessage + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return financeViewCellListOneLineDefaultBinding;
    }
}
