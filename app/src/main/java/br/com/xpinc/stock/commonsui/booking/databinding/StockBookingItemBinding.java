package br.com.xpinc.stock.commonsui.booking.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.booking.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class StockBookingItemBinding extends ViewDataBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;

    protected StockBookingItemBinding(Object obj, View view, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, ConstraintLayout constraintLayout) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaTextView;
        this.ColorUtils = somaTextView2;
        this.ColorUtilsCompanion = somaTextView3;
        this.FlutterError = somaTextView4;
        this.IsEnabledMessageCompanion = constraintLayout;
    }

    public static StockBookingItemBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockBookingItemBinding stockBookingItemBindingFlutterError = FlutterError(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessage + 13;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stockBookingItemBindingFlutterError;
    }

    @Deprecated
    private static StockBookingItemBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        return (StockBookingItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessageCompanion, viewGroup, i2 % 2 != 0, obj);
    }
}
