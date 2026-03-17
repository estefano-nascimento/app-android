package br.com.xpinc.stock.commonsui.booking.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.booking.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class StockBookingFragmentBinding extends ViewDataBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final RecyclerView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final XPProgressView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApiCompanion;

    protected StockBookingFragmentBinding(Object obj, View view, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, XPProgressView xPProgressView, RecyclerView recyclerView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = constraintLayout2;
        this.IsEnabledMessageCompanion = xPProgressView;
        this.ColorUtils = recyclerView;
        this.IsEnabledMessage = somaTextView;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.ToggleMessageCompanion = somaTextView3;
        this.Messages_gKt = somaTextView4;
    }

    public static StockBookingFragmentBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockBookingFragmentBinding stockBookingFragmentBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessage + 125;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stockBookingFragmentBindingIsEnabledMessage;
    }

    @Deprecated
    private static StockBookingFragmentBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        WakelockPlusApi = i2 % 128;
        return (StockBookingFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, i2 % 2 == 0, obj);
    }
}
