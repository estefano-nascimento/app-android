package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPAdditionallyInformationView;
import com.robinhood.ticker.TickerView;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewDynamicChartHeaderBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final TextView ColorUtils;
    public final TickerView ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final XPAdditionallyInformationView IsEnabledMessageCompanion;
    private final LinearLayout Messages_gKt;
    public final View ToggleMessageCompanion;
    public final ViewFlipper WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutColorUtilsCompanion;
    }

    private ViewDynamicChartHeaderBinding(LinearLayout linearLayout, XPAdditionallyInformationView xPAdditionallyInformationView, LinearLayout linearLayout2, ImageView imageView, TextView textView, TickerView tickerView, ViewFlipper viewFlipper, View view) {
        this.Messages_gKt = linearLayout;
        this.IsEnabledMessageCompanion = xPAdditionallyInformationView;
        this.IsEnabledMessage = linearLayout2;
        this.FlutterError = imageView;
        this.ColorUtils = textView;
        this.ColorUtilsCompanion = tickerView;
        this.WakelockPlusApi = viewFlipper;
        this.ToggleMessageCompanion = view;
    }

    public static ViewDynamicChartHeaderBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(layoutInflater);
        }
        IsEnabledMessage(layoutInflater);
        throw null;
    }

    private static ViewDynamicChartHeaderBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicChartHeaderBinding viewDynamicChartHeaderBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout._BOUNDARY, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicChartHeaderBindingIsEnabledMessage;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[PHI: r2
      0x0025: PHI (r2v3 br.com.xp.dynamic.component.XPAdditionallyInformationView) = 
      (r2v2 br.com.xp.dynamic.component.XPAdditionallyInformationView)
      (r2v11 br.com.xp.dynamic.component.XPAdditionallyInformationView)
     binds: [B:8:0x0023, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding IsEnabledMessage(android.view.View r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding.ToggleMessage
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1b
            int r1 = br.com.xp.dynamic.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            br.com.xp.dynamic.component.XPAdditionallyInformationView r2 = (br.com.xp.dynamic.component.XPAdditionallyInformationView) r2
            r3 = 0
            int r3 = r3 / r3
            if (r2 == 0) goto L83
            goto L25
        L1b:
            int r1 = br.com.xp.dynamic.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            br.com.xp.dynamic.component.XPAdditionallyInformationView r2 = (br.com.xp.dynamic.component.XPAdditionallyInformationView) r2
            if (r2 == 0) goto L83
        L25:
            r5 = r2
            r6 = r12
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            int r1 = br.com.xp.dynamic.R.id.ITrustedWebActivityService
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r7 = r2
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L83
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi216
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L83
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r9 = r2
            com.robinhood.ticker.TickerView r9 = (com.robinhood.ticker.TickerView) r9
            if (r9 == 0) goto L83
            int r1 = br.com.xp.dynamic.R.id.RatingCompatApi19Impl
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r10 = r2
            android.widget.ViewFlipper r10 = (android.widget.ViewFlipper) r10
            if (r10 == 0) goto L83
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding.WakelockPlusApiCompanion
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L79
            int r1 = br.com.xp.dynamic.R.id.RatingCompat1
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            if (r11 == 0) goto L83
            br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding r12 = new br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding
            r3 = r12
            r4 = r6
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding.ToggleMessage
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            return r12
        L79:
            int r0 = br.com.xp.dynamic.R.id.RatingCompat1
            androidx.viewbinding.ViewBindings.findChildViewById(r12, r0)
            r12 = 0
            r12.hashCode()
            throw r12
        L83:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding.IsEnabledMessage(android.view.View):br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding");
    }

    public final LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        LinearLayout linearLayout = this.Messages_gKt;
        int i4 = i3 + 123;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayout;
    }
}
