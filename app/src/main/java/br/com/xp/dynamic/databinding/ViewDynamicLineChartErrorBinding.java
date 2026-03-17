package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicLineChartErrorBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final ProgressBar ColorUtils;
    public final View ColorUtilsCompanion;
    public final ViewFlipper FlutterError;
    public final TextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    private final RelativeLayout Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private ViewDynamicLineChartErrorBinding(RelativeLayout relativeLayout, ImageView imageView, ProgressBar progressBar, TextView textView, View view, ViewFlipper viewFlipper) {
        this.Messages_gKt = relativeLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtils = progressBar;
        this.IsEnabledMessage = textView;
        this.ColorUtilsCompanion = view;
        this.FlutterError = viewFlipper;
    }

    public static ViewDynamicLineChartErrorBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicLineChartErrorBinding viewDynamicLineChartErrorBindingFlutterError = FlutterError(layoutInflater);
        int i4 = WakelockPlusApi + 23;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicLineChartErrorBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicLineChartErrorBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicLineChartErrorBinding viewDynamicLineChartErrorBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IPostMessageService, (ViewGroup) null, false));
        int i4 = WakelockPlusApi + 49;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicLineChartErrorBindingIsEnabledMessageCompanion;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        if (r3 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r3 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        r1 = new br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding((android.widget.RelativeLayout) r11, r6, r7, r8, r9, r3);
        r11 = br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.WakelockPlusApi + 99;
        br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.ToggleMessageCompanion = r11 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        if ((r11 % 2) == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding IsEnabledMessageCompanion(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.WakelockPlusApi
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L9c
            int r1 = br.com.xp.dynamic.R.id.ITrustedWebActivityCallback
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r6 = r3
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L88
            int r1 = br.com.xp.dynamic.R.id.AudioAttributesImplApi21Parcelizer
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r7 = r3
            android.widget.ProgressBar r7 = (android.widget.ProgressBar) r7
            if (r7 == 0) goto L88
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.ToggleMessageCompanion
            int r1 = r1 + 63
            int r3 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.WakelockPlusApi = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L7f
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r8 = r3
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L88
            int r1 = br.com.xp.dynamic.R.id.MediaDescriptionCompatBuilder
            android.view.View r9 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            if (r9 == 0) goto L88
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.WakelockPlusApi
            int r1 = r1 + 87
            int r3 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L5e
            int r1 = br.com.xp.dynamic.R.id.MediaMetadataCompat1
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.ViewFlipper r3 = (android.widget.ViewFlipper) r3
            r4 = 86
            int r4 = r4 / 0
            if (r3 == 0) goto L88
        L5c:
            r10 = r3
            goto L69
        L5e:
            int r1 = br.com.xp.dynamic.R.id.MediaMetadataCompat1
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.ViewFlipper r3 = (android.widget.ViewFlipper) r3
            if (r3 == 0) goto L88
            goto L5c
        L69:
            br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding r1 = new br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding
            r5 = r11
            android.widget.RelativeLayout r5 = (android.widget.RelativeLayout) r5
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            int r11 = br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.WakelockPlusApi
            int r11 = r11 + 99
            int r3 = r11 % 128
            br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.ToggleMessageCompanion = r3
            int r11 = r11 % r0
            if (r11 == 0) goto L7e
            return r1
        L7e:
            throw r2
        L7f:
            int r0 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            android.widget.TextView r11 = (android.widget.TextView) r11
            throw r2
        L88:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        L9c:
            int r0 = br.com.xp.dynamic.R.id.ITrustedWebActivityCallback
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding.IsEnabledMessageCompanion(android.view.View):br.com.xp.dynamic.databinding.ViewDynamicLineChartErrorBinding");
    }

    public final RelativeLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        RelativeLayout relativeLayout = this.Messages_gKt;
        int i5 = i3 + 61;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 37 / 0;
        }
        return relativeLayout;
    }
}
