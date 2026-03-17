package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicStackItemBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    public final TextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final View FlutterError;
    public final TextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ViewDynamicStackItemBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, View view) {
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = textView;
        this.IsEnabledMessage = textView2;
        this.FlutterError = view;
    }

    public static ViewDynamicStackItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicStackItemBinding viewDynamicStackItemBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = IsEnabledMessageCompanion + 71;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicStackItemBindingColorUtils;
    }

    private static ViewDynamicStackItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicStackItemBinding viewDynamicStackItemBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.AudioAttributesImplApi21Parcelizer, (ViewGroup) null, false));
        int i4 = IsEnabledMessageCompanion + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewDynamicStackItemBindingIsEnabledMessage;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r5 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r5 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        r1 = new br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding((androidx.constraintlayout.widget.ConstraintLayout) r7, r2, r4, r5);
        r7 = br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding.IsEnabledMessageCompanion + 101;
        br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding.ToggleMessageCompanion = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        if ((r7 % 2) != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        r7 = 49 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[PHI: r4
      0x0030: PHI (r4v2 android.widget.TextView) = (r4v1 android.widget.TextView), (r4v4 android.widget.TextView) binds: [B:10:0x002e, B:7:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding IsEnabledMessage(android.view.View r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi213
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r7, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L65
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding.ToggleMessageCompanion
            int r1 = r1 + 11
            int r3 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L26
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r7, r1)
            android.widget.TextView r4 = (android.widget.TextView) r4
            int r5 = r3 / r3
            if (r4 == 0) goto L65
            goto L30
        L26:
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r7, r1)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L65
        L30:
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding.IsEnabledMessageCompanion
            int r1 = r1 + 111
            int r5 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding.ToggleMessageCompanion = r5
            int r1 = r1 % r0
            if (r1 != 0) goto L47
            int r1 = br.com.xp.dynamic.R.id.MediaMetadataCompatBuilder
            android.view.View r5 = androidx.viewbinding.ViewBindings.findChildViewById(r7, r1)
            r6 = 95
            int r6 = r6 / r3
            if (r5 == 0) goto L65
            goto L4f
        L47:
            int r1 = br.com.xp.dynamic.R.id.MediaMetadataCompatBuilder
            android.view.View r5 = androidx.viewbinding.ViewBindings.findChildViewById(r7, r1)
            if (r5 == 0) goto L65
        L4f:
            br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding r1 = new br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            r1.<init>(r7, r2, r4, r5)
            int r7 = br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding.IsEnabledMessageCompanion
            int r7 = r7 + 101
            int r2 = r7 % 128
            br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding.ToggleMessageCompanion = r2
            int r7 = r7 % r0
            if (r7 != 0) goto L64
            r7 = 49
            int r7 = r7 / r3
        L64:
            return r1
        L65:
            android.content.res.Resources r7 = r7.getResources()
            java.lang.String r7 = r7.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r7 = r1.concat(r7)
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding.IsEnabledMessage(android.view.View):br.com.xp.dynamic.databinding.ViewDynamicStackItemBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 25;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
