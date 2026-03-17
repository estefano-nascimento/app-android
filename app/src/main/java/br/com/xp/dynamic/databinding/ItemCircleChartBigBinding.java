package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPCircularProgress;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemCircleChartBigBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    public final XPCircularProgress ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final Guideline IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;
    public final View WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 123;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private ItemCircleChartBigBinding(ConstraintLayout constraintLayout, XPCircularProgress xPCircularProgress, ConstraintLayout constraintLayout2, Guideline guideline, TextView textView, TextView textView2, View view) {
        this.ToggleMessage = constraintLayout;
        this.ColorUtils = xPCircularProgress;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.IsEnabledMessage = guideline;
        this.ColorUtilsCompanion = textView;
        this.FlutterError = textView2;
        this.WakelockPlusApiCompanion = view;
    }

    public static ItemCircleChartBigBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ItemCircleChartBigBinding itemCircleChartBigBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i4 = WakelockPlusApi + 103;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return itemCircleChartBigBindingIsEnabledMessage;
    }

    private static ItemCircleChartBigBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ItemCircleChartBigBinding itemCircleChartBigBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ColorUtilsCompanion, (ViewGroup) null, false));
        int i4 = WakelockPlusApi + 79;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return itemCircleChartBigBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c A[PHI: r2
      0x001c: PHI (r2v3 br.com.xp.components.XPCircularProgress) = (r2v2 br.com.xp.components.XPCircularProgress), (r2v11 br.com.xp.components.XPCircularProgress) binds: [B:8:0x0026, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ItemCircleChartBigBinding ColorUtils(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ItemCircleChartBigBinding.Messages_gKt
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartBigBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1e
            int r1 = br.com.xp.dynamic.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            br.com.xp.components.XPCircularProgress r2 = (br.com.xp.components.XPCircularProgress) r2
            r3 = 97
            int r3 = r3 / 0
            if (r2 == 0) goto L7f
        L1c:
            r5 = r2
            goto L29
        L1e:
            int r1 = br.com.xp.dynamic.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            br.com.xp.components.XPCircularProgress r2 = (br.com.xp.components.XPCircularProgress) r2
            if (r2 == 0) goto L7f
            goto L1c
        L29:
            int r1 = br.com.xp.dynamic.databinding.ItemCircleChartBigBinding.Messages_gKt
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartBigBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            r6 = r11
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            int r1 = br.com.xp.dynamic.R.id.ICustomTabsServiceDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r7 = r2
            androidx.constraintlayout.widget.Guideline r7 = (androidx.constraintlayout.widget.Guideline) r7
            if (r7 == 0) goto L7f
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBase3
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L7f
            int r1 = br.com.xp.dynamic.databinding.ItemCircleChartBigBinding.WakelockPlusApi
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartBigBinding.Messages_gKt = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBase4
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L7f
            int r1 = br.com.xp.dynamic.R.id.MediaMetadataCompat
            android.view.View r10 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            if (r10 == 0) goto L7f
            br.com.xp.dynamic.databinding.ItemCircleChartBigBinding r11 = new br.com.xp.dynamic.databinding.ItemCircleChartBigBinding
            r3 = r11
            r4 = r6
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            int r1 = br.com.xp.dynamic.databinding.ItemCircleChartBigBinding.WakelockPlusApi
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartBigBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L7a
            return r11
        L7a:
            r11 = 0
            r11.hashCode()
            throw r11
        L7f:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ItemCircleChartBigBinding.ColorUtils(android.view.View):br.com.xp.dynamic.databinding.ItemCircleChartBigBinding");
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 65;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i4 = i2 + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
