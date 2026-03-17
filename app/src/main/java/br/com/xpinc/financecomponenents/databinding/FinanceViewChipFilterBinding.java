package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.google.android.material.chip.ChipGroup;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceViewChipFilterBinding extends ViewDataBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final HorizontalScrollView ColorUtilsCompanion;
    public final ChipGroup IsEnabledMessage;

    protected FinanceViewChipFilterBinding(Object obj, View view, HorizontalScrollView horizontalScrollView, ChipGroup chipGroup) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = horizontalScrollView;
        this.IsEnabledMessage = chipGroup;
    }

    public static FinanceViewChipFilterBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        FinanceViewChipFilterBinding financeViewChipFilterBindingIsEnabledMessage = i2 % 2 != 0 ? IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent()) : IsEnabledMessage(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i3 = IsEnabledMessageCompanion + 71;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return financeViewChipFilterBindingIsEnabledMessage;
        }
        throw null;
    }

    @Deprecated
    private static FinanceViewChipFilterBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i;
        boolean z2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 47;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout._CREATION;
            z2 = false;
        } else {
            i = R.layout._CREATION;
            z2 = true;
        }
        FinanceViewChipFilterBinding financeViewChipFilterBinding = (FinanceViewChipFilterBinding) ViewDataBinding.inflateInternal(layoutInflater, i, viewGroup, z2, obj);
        int i4 = FlutterError + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return financeViewChipFilterBinding;
    }
}
