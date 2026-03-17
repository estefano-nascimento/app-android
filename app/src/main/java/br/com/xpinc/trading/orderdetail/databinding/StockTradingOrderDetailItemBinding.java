package br.com.xpinc.trading.orderdetail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.trading.orderdetail.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;
    public final View ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 52 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private StockTradingOrderDetailItemBinding(ConstraintLayout constraintLayout, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = somaTextView2;
    }

    public static StockTradingOrderDetailItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailItemBinding stockTradingOrderDetailItemBindingFlutterError = FlutterError(layoutInflater);
        int i4 = ColorUtils + 71;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return stockTradingOrderDetailItemBindingFlutterError;
    }

    private static StockTradingOrderDetailItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ColorUtilsCompanion;
            z = true;
        } else {
            i = R.layout.ColorUtilsCompanion;
            z = false;
        }
        StockTradingOrderDetailItemBinding stockTradingOrderDetailItemBindingColorUtils = ColorUtils(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = ColorUtils + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderDetailItemBindingColorUtils;
        }
        throw null;
    }

    private static StockTradingOrderDetailItemBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ViewBindings.findChildViewById(view, R.id.ColorUtils);
            throw null;
        }
        int i3 = R.id.ColorUtils;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
        if (viewFindChildViewById != null) {
            int i4 = WakelockPlusApi + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            i3 = R.id.ICustomTabsServiceDefault;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
            if (somaTextView != null) {
                int i6 = ColorUtils + 3;
                WakelockPlusApi = i6 % 128;
                if (i6 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                i3 = R.id.ICustomTabsCallbackStubProxy;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView2 != null) {
                    return new StockTradingOrderDetailItemBinding((ConstraintLayout) view, viewFindChildViewById, somaTextView, somaTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i5 = i2 + 93;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
