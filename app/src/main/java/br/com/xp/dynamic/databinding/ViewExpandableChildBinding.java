package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewExpandableChildBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final TextView FlutterError;
    public final TextView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = ColorUtils + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ViewExpandableChildBinding(ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = view;
        this.IsEnabledMessage = textView;
        this.FlutterError = textView2;
    }

    public static ViewExpandableChildBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewExpandableChildBinding viewExpandableChildBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = ToggleMessageCompanion + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return viewExpandableChildBindingColorUtilsCompanion;
    }

    private static ViewExpandableChildBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ViewExpandableChildBinding viewExpandableChildBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.MediaBrowserCompatCustomActionResultReceiver, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return viewExpandableChildBindingIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r2
      0x0023: PHI (r2v2 android.view.View) = (r2v1 android.view.View), (r2v3 android.view.View) binds: [B:8:0x0021, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewExpandableChildBinding IsEnabledMessageCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewExpandableChildBinding.ColorUtils
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewExpandableChildBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1b
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompat
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            r3 = 30
            int r3 = r3 / 0
            if (r2 == 0) goto L51
            goto L23
        L1b:
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompat
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            if (r2 == 0) goto L51
        L23:
            int r1 = br.com.xp.dynamic.databinding.ViewExpandableChildBinding.ColorUtils
            int r1 = r1 + 71
            int r3 = r1 % 128
            br.com.xp.dynamic.databinding.ViewExpandableChildBinding.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L51
            int r1 = br.com.xp.dynamic.databinding.ViewExpandableChildBinding.ColorUtils
            int r1 = r1 + 67
            int r4 = r1 % 128
            br.com.xp.dynamic.databinding.ViewExpandableChildBinding.ToggleMessageCompanion = r4
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatItemReceiver
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L51
            br.com.xp.dynamic.databinding.ViewExpandableChildBinding r1 = new br.com.xp.dynamic.databinding.ViewExpandableChildBinding
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1.<init>(r5, r2, r3, r0)
            return r1
        L51:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewExpandableChildBinding.IsEnabledMessageCompanion(android.view.View):br.com.xp.dynamic.databinding.ViewExpandableChildBinding");
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i4 = i3 + 31;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
