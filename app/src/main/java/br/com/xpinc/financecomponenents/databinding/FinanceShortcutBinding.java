package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.shortcuts.lg.SomaShortcutLG;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceShortcutBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final SomaShortcutLG IsEnabledMessageCompanion;

    protected FinanceShortcutBinding(Object obj, View view, SomaShortcutLG somaShortcutLG) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaShortcutLG;
    }

    public static FinanceShortcutBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        FinanceShortcutBinding financeShortcutBindingColorUtils = ColorUtils(layoutInflater, viewGroup, i2 % 2 != 0, DataBindingUtil.getDefaultComponent());
        int i3 = FlutterError + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return financeShortcutBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static FinanceShortcutBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        FinanceShortcutBinding financeShortcutBinding = (FinanceShortcutBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 != 0 ? R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1 : R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, viewGroup, false, obj);
        int i3 = FlutterError + 33;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 91 / 0;
        }
        return financeShortcutBinding;
    }

    public static FinanceShortcutBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
            throw null;
        }
        FinanceShortcutBinding financeShortcutBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i3 = FlutterError + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return financeShortcutBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static FinanceShortcutBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return (FinanceShortcutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, null, false, obj);
    }
}
