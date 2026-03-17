package br.com.xpinc.stock.commonsui.characteristic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.characteristic.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class StockCharacteristicItemBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    protected StockCharacteristicItemBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static StockCharacteristicItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockCharacteristicItemBinding stockCharacteristicItemBindingFlutterError = FlutterError(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = FlutterError + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
        return stockCharacteristicItemBindingFlutterError;
    }

    @Deprecated
    private static StockCharacteristicItemBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        return (StockCharacteristicItemBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 != 0 ? R.layout.IsEnabledMessageCompanion : R.layout.IsEnabledMessageCompanion, viewGroup, false, obj);
    }
}
