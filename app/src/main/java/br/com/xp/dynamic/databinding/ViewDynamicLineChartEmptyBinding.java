package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicLineChartEmptyBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final TextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final XPUnderButton IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 63;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private ViewDynamicLineChartEmptyBinding(ConstraintLayout constraintLayout, XPUnderButton xPUnderButton, ImageView imageView, TextView textView, View view) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = xPUnderButton;
        this.FlutterError = imageView;
        this.ColorUtils = textView;
        this.IsEnabledMessageCompanion = view;
    }

    public static ViewDynamicLineChartEmptyBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(layoutInflater);
            throw null;
        }
        ViewDynamicLineChartEmptyBinding viewDynamicLineChartEmptyBindingColorUtils = ColorUtils(layoutInflater);
        int i3 = Messages_gKt + 3;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 85 / 0;
        }
        return viewDynamicLineChartEmptyBindingColorUtils;
    }

    private static ViewDynamicLineChartEmptyBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicLineChartEmptyBinding viewDynamicLineChartEmptyBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.IEngagementSignalsCallback, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 111;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicLineChartEmptyBindingIsEnabledMessage;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r2
      0x0032: PHI (r2v4 android.widget.ImageView) = (r2v3 android.widget.ImageView), (r2v8 android.widget.ImageView) binds: [B:10:0x0030, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding IsEnabledMessage(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.R.id.ArtificialStackFrames
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r5 = r2
            br.com.xp.components.XPUnderButton r5 = (br.com.xp.components.XPUnderButton) r5
            if (r5 == 0) goto L59
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding.Messages_gKt
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L28
            int r1 = br.com.xp.dynamic.R.id.ITrustedWebActivityCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 97
            int r3 = r3 / 0
            if (r2 == 0) goto L59
            goto L32
        L28:
            int r1 = br.com.xp.dynamic.R.id.ITrustedWebActivityCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L59
        L32:
            r6 = r2
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L59
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding.ToggleMessageCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding.Messages_gKt = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.MediaDescriptionCompatBuilder
            android.view.View r8 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r8 == 0) goto L59
            br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding r0 = new br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding
            r4 = r9
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r0
        L59:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding.IsEnabledMessage(android.view.View):br.com.xp.dynamic.databinding.ViewDynamicLineChartEmptyBinding");
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return constraintLayout;
    }
}
