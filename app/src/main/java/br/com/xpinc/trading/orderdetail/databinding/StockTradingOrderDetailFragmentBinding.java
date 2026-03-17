package br.com.xpinc.trading.orderdetail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.statuschip.StatusChipView;
import br.com.xpinc.trading.orderdetail.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailFragmentBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaLoadingButton ColorUtils;
    public final SomaDialog ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    public final LinearLayoutCompat IsEnabledMessage;
    public final SomaLoadingButton IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;
    public final SomaTextView WakelockPlusApi;
    public final StatusChipView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private StockTradingOrderDetailFragmentBinding(ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, SomaDialog somaDialog, SomaLoadingButton somaLoadingButton, RecyclerView recyclerView, SomaLoadingButton somaLoadingButton2, SomaTextView somaTextView, StatusChipView statusChipView) {
        this.ToggleMessage = constraintLayout;
        this.IsEnabledMessage = linearLayoutCompat;
        this.ColorUtilsCompanion = somaDialog;
        this.IsEnabledMessageCompanion = somaLoadingButton;
        this.FlutterError = recyclerView;
        this.ColorUtils = somaLoadingButton2;
        this.WakelockPlusApi = somaTextView;
        this.WakelockPlusApiCompanion = statusChipView;
    }

    public static StockTradingOrderDetailFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 69;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ColorUtils;
            z = true;
        } else {
            i = R.layout.ColorUtils;
            z = false;
        }
        StockTradingOrderDetailFragmentBinding stockTradingOrderDetailFragmentBindingColorUtils = ColorUtils(layoutInflater.inflate(i, viewGroup, z));
        int i4 = ToggleMessageCompanion + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderDetailFragmentBindingColorUtils;
    }

    private static StockTradingOrderDetailFragmentBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i4);
        if (linearLayoutCompat != null) {
            i4 = R.id.Messages_gKt;
            SomaDialog somaDialog = (SomaDialog) ViewBindings.findChildViewById(view, i4);
            if (somaDialog != null) {
                i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                SomaLoadingButton somaLoadingButton = (SomaLoadingButton) ViewBindings.findChildViewById(view, i4);
                if (somaLoadingButton != null) {
                    int i5 = ToggleMessageCompanion + 117;
                    Messages_gKt = i5 % 128;
                    int i6 = i5 % 2;
                    i4 = R.id.WakelockPlusApiCodec;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i4);
                    if (recyclerView != null) {
                        int i7 = Messages_gKt + 105;
                        ToggleMessageCompanion = i7 % 128;
                        int i8 = i7 % 2;
                        i4 = R.id._CREATION;
                        SomaLoadingButton somaLoadingButton2 = (SomaLoadingButton) ViewBindings.findChildViewById(view, i4);
                        if (somaLoadingButton2 != null) {
                            i4 = R.id.ICustomTabsCallback;
                            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                            if (somaTextView != null) {
                                i4 = R.id._BOUNDARY;
                                StatusChipView statusChipView = (StatusChipView) ViewBindings.findChildViewById(view, i4);
                                if (statusChipView != null) {
                                    return new StockTradingOrderDetailFragmentBinding((ConstraintLayout) view, linearLayoutCompat, somaDialog, somaLoadingButton, recyclerView, somaLoadingButton2, somaTextView, statusChipView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 47;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i5 = i2 + 75;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
