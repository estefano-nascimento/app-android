package br.com.xpinc.termspolicy.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.termspolicy.ui.R;

/* JADX INFO: loaded from: classes9.dex */
public final class ActivityTermsPolicyDetailBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    public final TextView ColorUtils;
    public final NestedScrollView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    public final Toolbar ToggleMessage;
    public final LinearLayout ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApi;
    public final FrameLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutFlutterError = FlutterError();
            int i3 = 4 / 0;
        } else {
            constraintLayoutFlutterError = FlutterError();
        }
        int i4 = Messages_gKt + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private ActivityTermsPolicyDetailBinding(ConstraintLayout constraintLayout, NestedScrollView nestedScrollView, TextView textView, TextView textView2, TextView textView3, FrameLayout frameLayout, LinearLayout linearLayout, FrameLayout frameLayout2, Toolbar toolbar) {
        this.WakelockPlusApi = constraintLayout;
        this.ColorUtilsCompanion = nestedScrollView;
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtils = textView2;
        this.FlutterError = textView3;
        this.IsEnabledMessage = frameLayout;
        this.ToggleMessageCompanion = linearLayout;
        this.WakelockPlusApiCompanion = frameLayout2;
        this.ToggleMessage = toolbar;
    }

    public static ActivityTermsPolicyDetailBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(layoutInflater);
        }
        IsEnabledMessage(layoutInflater);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ActivityTermsPolicyDetailBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ColorUtils;
            z = true;
        } else {
            i = R.layout.ColorUtils;
            z = false;
        }
        return IsEnabledMessage(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0072 A[PHI: r2
      0x0072: PHI (r2v10 android.widget.FrameLayout) = (r2v9 android.widget.FrameLayout), (r2v14 android.widget.FrameLayout) binds: [B:20:0x0070, B:17:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding IsEnabledMessage(android.view.View r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.termspolicy.ui.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r5 = r2
            androidx.core.widget.NestedScrollView r5 = (androidx.core.widget.NestedScrollView) r5
            if (r5 == 0) goto L91
            int r1 = br.com.xpinc.termspolicy.ui.R.id.ColorUtilsCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r6 = r2
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L91
            int r1 = br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding.Messages_gKt = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.termspolicy.ui.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L91
            int r1 = br.com.xpinc.termspolicy.ui.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L91
            int r1 = br.com.xpinc.termspolicy.ui.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r9 = r2
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            if (r9 == 0) goto L91
            int r1 = br.com.xpinc.termspolicy.ui.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r10 = r2
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            if (r10 == 0) goto L91
            int r1 = br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding.Messages_gKt
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L68
            int r1 = br.com.xpinc.termspolicy.ui.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            r3 = 71
            int r3 = r3 / 0
            if (r2 == 0) goto L91
            goto L72
        L68:
            int r1 = br.com.xpinc.termspolicy.ui.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            if (r2 == 0) goto L91
        L72:
            r11 = r2
            int r1 = br.com.xpinc.termspolicy.ui.R.id.ICustomTabsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r12 = r2
            androidx.appcompat.widget.Toolbar r12 = (androidx.appcompat.widget.Toolbar) r12
            if (r12 == 0) goto L91
            br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding r1 = new br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding
            r4 = r13
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            int r13 = br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r13 = r13 + 19
            int r2 = r13 % 128
            br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding.Messages_gKt = r2
            int r13 = r13 % r0
            return r1
        L91:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r13 = r1.concat(r13)
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding.IsEnabledMessage(android.view.View):br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding");
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApi;
        }
        throw null;
    }
}
