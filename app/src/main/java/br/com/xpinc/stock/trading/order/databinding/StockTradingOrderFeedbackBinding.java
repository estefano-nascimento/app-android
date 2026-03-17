package br.com.xpinc.stock.trading.order.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.trading.order.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderFeedbackBinding implements ViewBinding {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaTextView ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final LinearLayoutCompat FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private StockTradingOrderFeedbackBinding(ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, SomaTextView somaTextView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaButton somaButton, SomaTextView somaTextView2) {
        this.ToggleMessage = constraintLayout;
        this.FlutterError = linearLayoutCompat;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = appCompatImageView;
        this.ColorUtilsCompanion = appCompatImageView2;
        this.IsEnabledMessageCompanion = somaButton;
        this.ToggleMessageCompanion = somaTextView2;
    }

    public static StockTradingOrderFeedbackBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.FlutterError, viewGroup, false) : layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        StockTradingOrderFeedbackBinding stockTradingOrderFeedbackBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i3 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return stockTradingOrderFeedbackBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockTradingOrderFeedbackBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.ToggleMessage;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i3);
            if (linearLayoutCompat != null) {
                i3 = R.id.WakelockPlusApiCompanion;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    int i4 = WakelockPlusApiCompanion + 51;
                    WakelockPlusApi = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
                    if (appCompatImageView != null) {
                        i3 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
                        if (appCompatImageView2 != null) {
                            int i6 = WakelockPlusApiCompanion + 65;
                            WakelockPlusApi = i6 % 128;
                            int i7 = i6 % 2;
                            i3 = R.id.ICustomTabsService_Parcel;
                            SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i3);
                            if (somaButton != null) {
                                int i8 = WakelockPlusApiCompanion + 91;
                                WakelockPlusApi = i8 % 128;
                                if (i8 % 2 != 0) {
                                    i3 = R.id.ITrustedWebActivityCallback;
                                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                                    if (somaTextView2 != null) {
                                        return new StockTradingOrderFeedbackBinding((ConstraintLayout) view, linearLayoutCompat, somaTextView, appCompatImageView, appCompatImageView2, somaButton, somaTextView2);
                                    }
                                } else {
                                    throw null;
                                }
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
