package br.com.xpinc.stock.commonsui.characteristic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.characteristic.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class StockCharacteristicFragmentBinding extends ViewDataBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final SomaTextView ColorUtilsCompanion;
    public final RecyclerView IsEnabledMessage;

    protected StockCharacteristicFragmentBinding(Object obj, View view, SomaTextView somaTextView, RecyclerView recyclerView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = recyclerView;
    }

    public static StockCharacteristicFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        StockCharacteristicFragmentBinding stockCharacteristicFragmentBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, i2 % 2 == 0, DataBindingUtil.getDefaultComponent());
        int i3 = FlutterError + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockCharacteristicFragmentBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static StockCharacteristicFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockCharacteristicFragmentBinding stockCharacteristicFragmentBinding = (StockCharacteristicFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtilsCompanion, viewGroup, false, obj);
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
        return stockCharacteristicFragmentBinding;
    }
}
