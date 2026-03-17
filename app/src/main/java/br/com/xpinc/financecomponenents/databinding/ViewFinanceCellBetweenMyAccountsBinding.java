package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewFinanceCellBetweenMyAccountsBinding extends ViewDataBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;

    protected ViewFinanceCellBetweenMyAccountsBinding(Object obj, View view, LinearLayout linearLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = appCompatImageView;
        this.IsEnabledMessage = appCompatImageView2;
        this.ColorUtils = somaTextView;
        this.FlutterError = somaTextView2;
    }

    public static ViewFinanceCellBetweenMyAccountsBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewFinanceCellBetweenMyAccountsBinding viewFinanceCellBetweenMyAccountsBindingFlutterError = FlutterError(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return viewFinanceCellBetweenMyAccountsBindingFlutterError;
    }

    @Deprecated
    private static ViewFinanceCellBetweenMyAccountsBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        WakelockPlusApiCompanion = i2 % 128;
        return (ViewFinanceCellBetweenMyAccountsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ITrustedWebActivityService, viewGroup, i2 % 2 != 0, obj);
    }
}
