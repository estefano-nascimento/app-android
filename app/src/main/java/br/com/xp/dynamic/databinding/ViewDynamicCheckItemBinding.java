package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicCheckItemBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    public final ConstraintLayout ColorUtils;
    public final TextView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final ImageView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 17;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private ViewDynamicCheckItemBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, TextView textView) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.ColorUtils = constraintLayout2;
        this.ColorUtilsCompanion = textView;
    }

    public static ViewDynamicCheckItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicCheckItemBinding viewDynamicCheckItemBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        if (i3 != 0) {
            int i4 = 65 / 0;
        }
        return viewDynamicCheckItemBindingIsEnabledMessage;
    }

    private static ViewDynamicCheckItemBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        IsEnabledMessageCompanion = i2 % 128;
        return ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 != 0 ? R.layout._CREATION : R.layout._CREATION, (ViewGroup) null, false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (r3 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        return new br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding(r0, r2, r0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r3 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding ColorUtilsCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding.IsEnabledMessageCompanion
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L5c
            int r1 = br.com.xp.dynamic.R.id._BOUNDARY
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L48
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding.IsEnabledMessageCompanion
            int r1 = r1 + 59
            int r3 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding.Messages_gKt = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L35
            r0 = r5
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r4 = 67
            int r4 = r4 / 0
            if (r3 == 0) goto L48
            goto L42
        L35:
            r0 = r5
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L48
        L42:
            br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding r5 = new br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding
            r5.<init>(r0, r2, r0, r3)
            return r5
        L48:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        L5c:
            int r0 = br.com.xp.dynamic.R.id._BOUNDARY
            android.view.View r5 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r0)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding.ColorUtilsCompanion(android.view.View):br.com.xp.dynamic.databinding.ViewDynamicCheckItemBinding");
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i3 + 69;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
