package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.cell.futurestatement.view.FinanceCellFutureStatementItemView;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceViewFutureInformationBinding extends ViewDataBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final FinanceCellFutureStatementItemView ColorUtils;
    public final FinanceCellFutureStatementItemView ColorUtilsCompanion;
    public final FinanceCellFutureStatementItemView FlutterError;
    public final ImageView IsEnabledMessage;
    public final FinanceCellFutureStatementItemView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final LinearLayout ToggleMessage;
    public final LinkText WakelockPlusApiCompanion;

    protected FinanceViewFutureInformationBinding(Object obj, View view, FinanceCellFutureStatementItemView financeCellFutureStatementItemView, FinanceCellFutureStatementItemView financeCellFutureStatementItemView2, FinanceCellFutureStatementItemView financeCellFutureStatementItemView3, FinanceCellFutureStatementItemView financeCellFutureStatementItemView4, ImageView imageView, LinearLayout linearLayout, LinkText linkText, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = financeCellFutureStatementItemView;
        this.FlutterError = financeCellFutureStatementItemView2;
        this.ColorUtils = financeCellFutureStatementItemView3;
        this.IsEnabledMessageCompanion = financeCellFutureStatementItemView4;
        this.IsEnabledMessage = imageView;
        this.ToggleMessage = linearLayout;
        this.WakelockPlusApiCompanion = linkText;
        this.Messages_gKt = somaTextView;
    }

    public static FinanceViewFutureInformationBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FinanceViewFutureInformationBinding financeViewFutureInformationBindingColorUtils = ColorUtils(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessageCompanion + 81;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return financeViewFutureInformationBindingColorUtils;
    }

    @Deprecated
    private static FinanceViewFutureInformationBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        WakelockPlusApi = i2 % 128;
        FinanceViewFutureInformationBinding financeViewFutureInformationBinding = (FinanceViewFutureInformationBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 == 0 ? R.layout.ICustomTabsCallbackStub : R.layout.ICustomTabsCallbackStub, viewGroup, true, obj);
        int i3 = WakelockPlusApi + 3;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return financeViewFutureInformationBinding;
        }
        throw null;
    }
}
