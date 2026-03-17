package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceViewCellFutureStatementItemBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    protected FinanceViewCellFutureStatementItemBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static FinanceViewCellFutureStatementItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FinanceViewCellFutureStatementItemBinding financeViewCellFutureStatementItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = FlutterError + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return financeViewCellFutureStatementItemBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static FinanceViewCellFutureStatementItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FinanceViewCellFutureStatementItemBinding financeViewCellFutureStatementItemBinding = (FinanceViewCellFutureStatementItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout._BOUNDARY, viewGroup, true, obj);
        int i4 = FlutterError + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return financeViewCellFutureStatementItemBinding;
    }
}
