package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPCopyableItem;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewHomeTedBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final TextView ColorUtils;
    public final XPCopyableItem ColorUtilsCompanion;
    public final TextView FlutterError;
    public final View IsEnabledMessage;
    public final XPCopyableItem IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final TextView ToggleMessage;
    private final ConstraintLayout ToggleMessageCompanion;
    public final View WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ViewHomeTedBinding(ConstraintLayout constraintLayout, XPCopyableItem xPCopyableItem, XPCopyableItem xPCopyableItem2, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view2) {
        this.ToggleMessageCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = xPCopyableItem;
        this.ColorUtilsCompanion = xPCopyableItem2;
        this.IsEnabledMessage = view;
        this.FlutterError = textView;
        this.ColorUtils = textView2;
        this.ToggleMessage = textView3;
        this.Messages_gKt = textView4;
        this.WakelockPlusApiCompanion = view2;
    }

    public static ViewHomeTedBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ViewHomeTedBinding viewHomeTedBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i4 = WakelockPlusApi + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 53 / 0;
        }
        return viewHomeTedBindingIsEnabledMessage;
    }

    private static ViewHomeTedBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        return IsEnabledMessage(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.MediaBrowserCompatMediaBrowserImplApi21 : R.layout.MediaBrowserCompatMediaBrowserImplApi21, (ViewGroup) null, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0081 A[PHI: r0
      0x0081: PHI (r0v4 android.widget.TextView) = (r0v3 android.widget.TextView), (r0v7 android.widget.TextView) binds: [B:20:0x007f, B:17:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewHomeTedBinding IsEnabledMessage(android.view.View r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewHomeTedBinding.WakelockPlusApi
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewHomeTedBinding.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r5 = r2
            br.com.xp.components.XPCopyableItem r5 = (br.com.xp.components.XPCopyableItem) r5
            if (r5 == 0) goto L94
            int r1 = br.com.xp.dynamic.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r6 = r2
            br.com.xp.components.XPCopyableItem r6 = (br.com.xp.components.XPCopyableItem) r6
            if (r6 == 0) goto L94
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompat
            android.view.View r7 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            if (r7 == 0) goto L94
            int r1 = br.com.xp.dynamic.databinding.ViewHomeTedBinding.WakelockPlusApi
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewHomeTedBinding.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatCustomActionCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L94
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatItemCallbackItemCallbackApi23
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L94
            int r1 = br.com.xp.dynamic.databinding.ViewHomeTedBinding.WakelockPlusApi
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewHomeTedBinding.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImpl
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L94
            int r1 = br.com.xp.dynamic.databinding.ViewHomeTedBinding.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewHomeTedBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L77
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaItem
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r2 = 13
            int r2 = r2 / 0
            if (r0 == 0) goto L94
            goto L81
        L77:
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaItem
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L94
        L81:
            r11 = r0
            int r1 = br.com.xp.dynamic.R.id.RatingCompatStyle
            android.view.View r12 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            if (r12 == 0) goto L94
            br.com.xp.dynamic.databinding.ViewHomeTedBinding r0 = new br.com.xp.dynamic.databinding.ViewHomeTedBinding
            r4 = r13
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
        L94:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r13 = r1.concat(r13)
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewHomeTedBinding.IsEnabledMessage(android.view.View):br.com.xp.dynamic.databinding.ViewHomeTedBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        int i5 = i3 + 121;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
