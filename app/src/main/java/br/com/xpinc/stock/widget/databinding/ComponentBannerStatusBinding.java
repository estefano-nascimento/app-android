package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.widget.R;

/* JADX INFO: loaded from: classes9.dex */
public final class ComponentBannerStatusBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    public final ConstraintLayout ColorUtilsCompanion;
    private final LinearLayout FlutterError;
    public final ImageView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
        return linearLayoutColorUtilsCompanion;
    }

    private ComponentBannerStatusBinding(LinearLayout linearLayout, ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.IsEnabledMessageCompanion = textView;
    }

    public static ComponentBannerStatusBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false);
        viewGroup.addView(viewInflate);
        ComponentBannerStatusBinding componentBannerStatusBindingColorUtils = ColorUtils(viewInflate);
        int i4 = ColorUtils + 11;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return componentBannerStatusBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 androidx.constraintlayout.widget.ConstraintLayout) = (r2v2 androidx.constraintlayout.widget.ConstraintLayout), (r2v6 androidx.constraintlayout.widget.ConstraintLayout) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding ColorUtils(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding.Messages_gKt
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.stock.widget.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            r3 = 77
            int r3 = r3 / 0
            if (r2 == 0) goto L4c
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.widget.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            if (r2 == 0) goto L4c
        L27:
            int r1 = br.com.xpinc.stock.widget.R.id.IEngagementSignalsCallback_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 == 0) goto L4c
            int r1 = br.com.xpinc.stock.widget.R.id.MediaBrowserCompatMediaItem1
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L4c
            br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding r1 = new br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r1.<init>(r5, r2, r3, r4)
            int r5 = br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding.ColorUtils
            int r5 = r5 + 71
            int r2 = r5 % 128
            br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding.Messages_gKt = r2
            int r5 = r5 % r0
            return r1
        L4c:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding.ColorUtils(android.view.View):br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding");
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.FlutterError;
        int i5 = i3 + 123;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return linearLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
