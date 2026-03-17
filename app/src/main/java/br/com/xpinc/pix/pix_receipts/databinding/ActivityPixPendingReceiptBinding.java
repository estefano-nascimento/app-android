package br.com.xpinc.pix.pix_receipts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import br.com.xpinc.pix.pix_receipts.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityPixPendingReceiptBinding extends ViewDataBinding {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaXpInfoSheetView ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final ScrollView FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final SomaXpInfoSheetView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaXpInfoSheetView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaToolbar WakelockPlusApiCompanion;
    public final ImageView WakelockPlusApiCompanionExternalSyntheticLambda1;

    protected ActivityPixPendingReceiptBinding(Object obj, View view, LinearLayout linearLayout, LinearLayout linearLayout2, SomaButton somaButton, ScrollView scrollView, SomaXpInfoSheetView somaXpInfoSheetView, SomaXpInfoSheetView somaXpInfoSheetView2, SomaXpInfoSheetView somaXpInfoSheetView3, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar, ImageView imageView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessage = linearLayout2;
        this.IsEnabledMessageCompanion = somaButton;
        this.FlutterError = scrollView;
        this.ColorUtils = somaXpInfoSheetView;
        this.Messages_gKt = somaXpInfoSheetView2;
        this.ToggleMessageCompanion = somaXpInfoSheetView3;
        this.WakelockPlusApi = somaTextView;
        this.ToggleMessage = somaTextView2;
        this.WakelockPlusApiCompanion = somaToolbar;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = imageView;
    }

    public static ActivityPixPendingReceiptBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ActivityPixPendingReceiptBinding activityPixPendingReceiptBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCodec + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return activityPixPendingReceiptBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static ActivityPixPendingReceiptBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        ActivityPixPendingReceiptBinding activityPixPendingReceiptBinding = (ActivityPixPendingReceiptBinding) ViewDataBinding.inflateInternal(layoutInflater, i2 % 2 != 0 ? R.layout.IsEnabledMessage : R.layout.IsEnabledMessage, null, false, obj);
        int i3 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return activityPixPendingReceiptBinding;
    }
}
