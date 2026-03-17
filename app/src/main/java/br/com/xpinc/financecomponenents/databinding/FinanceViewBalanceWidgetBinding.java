package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceViewBalanceWidgetBinding extends ViewDataBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaHideableTextView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final SomaTextView IsEnabledMessage;

    protected FinanceViewBalanceWidgetBinding(Object obj, View view, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaHideableTextView somaHideableTextView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtils = somaHideableTextView;
    }

    public static FinanceViewBalanceWidgetBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessage(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static FinanceViewBalanceWidgetBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FinanceViewBalanceWidgetBinding financeViewBalanceWidgetBinding = (FinanceViewBalanceWidgetBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.WakelockPlusApiCompanioncodec2, viewGroup, true, obj);
        int i4 = IsEnabledMessageCompanion + 61;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return financeViewBalanceWidgetBinding;
    }
}
