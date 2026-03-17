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
public abstract class ViewOpenBankingCellListBinding extends ViewDataBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final SomaTextView WakelockPlusApi;

    protected ViewOpenBankingCellListBinding(Object obj, View view, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.IsEnabledMessage = appCompatImageView2;
        this.ColorUtilsCompanion = somaTextView;
        this.FlutterError = somaTextView2;
        this.ColorUtils = somaTextView3;
        this.WakelockPlusApi = somaTextView4;
    }

    public static ViewOpenBankingCellListBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewOpenBankingCellListBinding viewOpenBankingCellListBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewOpenBankingCellListBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static ViewOpenBankingCellListBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i2 % 128;
        return (ViewOpenBankingCellListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ITrustedWebActivityCallbackStubProxy, viewGroup, i2 % 2 != 0, obj);
    }
}
