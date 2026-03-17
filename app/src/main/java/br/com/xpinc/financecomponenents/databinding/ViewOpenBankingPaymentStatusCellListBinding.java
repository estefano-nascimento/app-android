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
public abstract class ViewOpenBankingPaymentStatusCellListBinding extends ViewDataBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView IsEnabledMessageCompanion;

    protected ViewOpenBankingPaymentStatusCellListBinding(Object obj, View view, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
    }

    public static ViewOpenBankingPaymentStatusCellListBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtils(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static ViewOpenBankingPaymentStatusCellListBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        return (ViewOpenBankingPaymentStatusCellListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ITrustedWebActivityCallbackStub, viewGroup, i2 % 2 != 0, obj);
    }
}
