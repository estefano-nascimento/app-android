package br.com.xpinc.stock.analysis.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentWatchlistsBottomSheetListButtonBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final XPUnderButtonStock IsEnabledMessageCompanion;

    protected FragmentWatchlistsBottomSheetListButtonBinding(Object obj, View view, XPUnderButtonStock xPUnderButtonStock) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = xPUnderButtonStock;
    }

    public static FragmentWatchlistsBottomSheetListButtonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        return i2 % 2 != 0 ? ColorUtilsCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent()) : ColorUtilsCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static FragmentWatchlistsBottomSheetListButtonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        FragmentWatchlistsBottomSheetListButtonBinding fragmentWatchlistsBottomSheetListButtonBinding = (FragmentWatchlistsBottomSheetListButtonBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 == 0 ? R.layout.ToggleMessageCompanion : R.layout.ToggleMessageCompanion, viewGroup, false, obj);
        int i3 = ColorUtilsCompanion + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return fragmentWatchlistsBottomSheetListButtonBinding;
    }
}
