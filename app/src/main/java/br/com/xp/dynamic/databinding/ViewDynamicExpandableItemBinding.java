package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicExpandableItemBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final View ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final TextView FlutterError;
    public final ImageView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewDynamicExpandableItemBinding(ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, View view, TextView textView, TextView textView2) {
        this.WakelockPlusApi = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.ColorUtilsCompanion = linearLayout;
        this.ColorUtils = view;
        this.IsEnabledMessageCompanion = textView;
        this.FlutterError = textView2;
    }

    public static ViewDynamicExpandableItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicExpandableItemBinding viewDynamicExpandableItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = Messages_gKt + 23;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicExpandableItemBindingIsEnabledMessageCompanion;
    }

    private static ViewDynamicExpandableItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ViewDynamicExpandableItemBinding viewDynamicExpandableItemBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ICustomTabsServiceDefault, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicExpandableItemBindingColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.ImageView) = (r2v2 android.widget.ImageView), (r2v11 android.widget.ImageView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding ColorUtils(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding.Messages_gKt
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xp.dynamic.R.id.IEngagementSignalsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 40
            int r3 = r3 / 0
            if (r2 == 0) goto L8b
            goto L27
        L1d:
            int r1 = br.com.xp.dynamic.R.id.IEngagementSignalsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L8b
        L27:
            r5 = r2
            int r1 = br.com.xp.dynamic.R.id.INotificationSideChannelDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            if (r6 == 0) goto L8b
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompat
            android.view.View r7 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            if (r7 == 0) goto L8b
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding.WakelockPlusApiCompanion
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding.Messages_gKt = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L8b
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding.WakelockPlusApiCompanion
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L7e
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatItemReceiver
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L8b
            br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding r1 = new br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding
            r4 = r10
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            int r10 = br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding.WakelockPlusApiCompanion
            int r10 = r10 + 3
            int r2 = r10 % 128
            br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding.Messages_gKt = r2
            int r10 = r10 % r0
            if (r10 == 0) goto L7d
            r10 = 53
            int r10 = r10 / 0
        L7d:
            return r1
        L7e:
            int r0 = br.com.xp.dynamic.R.id.MediaBrowserCompatItemReceiver
            android.view.View r10 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r0)
            android.widget.TextView r10 = (android.widget.TextView) r10
            r10 = 0
            r10.hashCode()
            throw r10
        L8b:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding.ColorUtils(android.view.View):br.com.xp.dynamic.databinding.ViewDynamicExpandableItemBinding");
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApi;
        int i5 = i3 + 51;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
