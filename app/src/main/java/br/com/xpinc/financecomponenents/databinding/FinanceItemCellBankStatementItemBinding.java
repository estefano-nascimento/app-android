package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceItemCellBankStatementItemBinding extends ViewDataBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final Guideline FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessageCompanion;

    protected FinanceItemCellBankStatementItemBinding(Object obj, View view, View view2, Guideline guideline, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = view2;
        this.FlutterError = guideline;
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.Messages_gKt = somaTextView3;
        this.ToggleMessageCompanion = somaTextView4;
    }

    public static FinanceItemCellBankStatementItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        ToggleMessage = i2 % 128;
        return ColorUtilsCompanion(layoutInflater, viewGroup, i2 % 2 != 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static FinanceItemCellBankStatementItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FinanceItemCellBankStatementItemBinding financeItemCellBankStatementItemBinding = (FinanceItemCellBankStatementItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup, false, obj);
        int i4 = ToggleMessage + 25;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return financeItemCellBankStatementItemBinding;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
