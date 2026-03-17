package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPCircularProgress;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewProductDetailPreviewBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final RelativeLayout ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final XPCircularProgress FlutterError;
    public final RecyclerView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayoutIsEnabledMessageCompanion;
    }

    private ViewProductDetailPreviewBinding(RelativeLayout relativeLayout, XPCircularProgress xPCircularProgress, RecyclerView recyclerView, TextView textView) {
        this.ColorUtils = relativeLayout;
        this.FlutterError = xPCircularProgress;
        this.IsEnabledMessage = recyclerView;
        this.ColorUtilsCompanion = textView;
    }

    public static ViewProductDetailPreviewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewProductDetailPreviewBinding viewProductDetailPreviewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = WakelockPlusApiCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return viewProductDetailPreviewBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static ViewProductDetailPreviewBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ViewProductDetailPreviewBinding viewProductDetailPreviewBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.MediaBrowserCompatMediaBrowserImplApi214, (ViewGroup) null, false));
        int i4 = IsEnabledMessageCompanion + 97;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewProductDetailPreviewBindingFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c A[PHI: r0
      0x003c: PHI (r0v5 androidx.recyclerview.widget.RecyclerView) = (r0v4 androidx.recyclerview.widget.RecyclerView), (r0v7 androidx.recyclerview.widget.RecyclerView) binds: [B:12:0x003a, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding FlutterError(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding.WakelockPlusApiCompanion
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L62
            int r1 = br.com.xp.dynamic.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            br.com.xp.components.XPCircularProgress r2 = (br.com.xp.components.XPCircularProgress) r2
            if (r2 == 0) goto L4e
            int r1 = br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding.IsEnabledMessageCompanion
            int r1 = r1 + 51
            int r3 = r1 % 128
            br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L32
            int r1 = br.com.xp.dynamic.R.id.AudioAttributesImplApi26Parcelizer
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r3 = 97
            int r3 = r3 / 0
            if (r0 == 0) goto L4e
            goto L3c
        L32:
            int r1 = br.com.xp.dynamic.R.id.AudioAttributesImplApi26Parcelizer
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            if (r0 == 0) goto L4e
        L3c:
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBase2
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L4e
            br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding r1 = new br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4
            r1.<init>(r4, r2, r0, r3)
            return r1
        L4e:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        L62:
            int r0 = br.com.xp.dynamic.R.id.ColorUtils
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r0)
            br.com.xp.components.XPCircularProgress r4 = (br.com.xp.components.XPCircularProgress) r4
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding.FlutterError(android.view.View):br.com.xp.dynamic.databinding.ViewProductDetailPreviewBinding");
    }

    public final RelativeLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayout = this.ColorUtils;
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
        return relativeLayout;
    }
}
