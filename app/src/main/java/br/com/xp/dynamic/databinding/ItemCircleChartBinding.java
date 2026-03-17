package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPCircularProgress;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemCircleChartBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final XPCircularProgress ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final Guideline IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final TextView WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ToggleMessageCompanion + 87;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ItemCircleChartBinding(ConstraintLayout constraintLayout, XPCircularProgress xPCircularProgress, ConstraintLayout constraintLayout2, Guideline guideline, ImageView imageView, TextView textView, TextView textView2, View view) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.ColorUtils = xPCircularProgress;
        this.FlutterError = constraintLayout2;
        this.IsEnabledMessage = guideline;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtilsCompanion = textView;
        this.WakelockPlusApi = textView2;
        this.Messages_gKt = view;
    }

    public static ItemCircleChartBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(layoutInflater);
        }
        FlutterError(layoutInflater);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ItemCircleChartBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        ToggleMessageCompanion = i2 % 128;
        ItemCircleChartBinding itemCircleChartBindingColorUtils = ColorUtils(i2 % 2 == 0 ? layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, true) : layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false));
        int i3 = ToggleMessageCompanion + 87;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 50 / 0;
        }
        return itemCircleChartBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[PHI: r2
      0x0040: PHI (r2v5 android.widget.ImageView) = (r2v4 android.widget.ImageView), (r2v11 android.widget.ImageView) binds: [B:12:0x003e, B:9:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ItemCircleChartBinding ColorUtils(android.view.View r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r5 = r2
            br.com.xp.components.XPCircularProgress r5 = (br.com.xp.components.XPCircularProgress) r5
            if (r5 == 0) goto L88
            r6 = r12
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            int r1 = br.com.xp.dynamic.R.id.ICustomTabsServiceDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r7 = r2
            androidx.constraintlayout.widget.Guideline r7 = (androidx.constraintlayout.widget.Guideline) r7
            if (r7 == 0) goto L88
            int r1 = br.com.xp.dynamic.databinding.ItemCircleChartBinding.ToggleMessageCompanion
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L36
            int r1 = br.com.xp.dynamic.R.id.IPostMessageService
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 52
            int r3 = r3 / 0
            if (r2 == 0) goto L88
            goto L40
        L36:
            int r1 = br.com.xp.dynamic.R.id.IPostMessageService
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L88
        L40:
            r8 = r2
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBase3
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L88
            int r1 = br.com.xp.dynamic.databinding.ItemCircleChartBinding.ToggleMessage
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L7b
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBase4
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L88
            int r1 = br.com.xp.dynamic.R.id.MediaMetadataCompat
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            if (r11 == 0) goto L88
            br.com.xp.dynamic.databinding.ItemCircleChartBinding r12 = new br.com.xp.dynamic.databinding.ItemCircleChartBinding
            r3 = r12
            r4 = r6
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            int r1 = br.com.xp.dynamic.databinding.ItemCircleChartBinding.ToggleMessageCompanion
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartBinding.ToggleMessage = r2
            int r1 = r1 % r0
            return r12
        L7b:
            int r0 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBase4
            android.view.View r12 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r0)
            android.widget.TextView r12 = (android.widget.TextView) r12
            r12 = 0
            r12.hashCode()
            throw r12
        L88:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ItemCircleChartBinding.ColorUtils(android.view.View):br.com.xp.dynamic.databinding.ItemCircleChartBinding");
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 95;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i5 = i2 + 67;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 35 / 0;
        }
        return constraintLayout;
    }
}
