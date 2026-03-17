package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.productoperations.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemAcquisitionInfoBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final TextView ColorUtils;
    public final TextView ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ItemAcquisitionInfoBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = textView;
        this.ColorUtils = textView2;
    }

    public static ItemAcquisitionInfoBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(layoutInflater);
            obj.hashCode();
            throw null;
        }
        ItemAcquisitionInfoBinding itemAcquisitionInfoBindingColorUtils = ColorUtils(layoutInflater);
        int i3 = IsEnabledMessageCompanion + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return itemAcquisitionInfoBindingColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private static ItemAcquisitionInfoBinding ColorUtils(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ICustomTabsService;
            z = true;
        } else {
            i = R.layout.ICustomTabsService;
            z = false;
        }
        ItemAcquisitionInfoBinding itemAcquisitionInfoBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return itemAcquisitionInfoBindingColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.TextView) = (r2v2 android.widget.TextView), (r2v6 android.widget.TextView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding ColorUtilsCompanion(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding.FlutterError
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplBase2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r3 = 11
            int r3 = r3 / 0
            if (r2 == 0) goto L46
            goto L27
        L1d:
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplBase2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L46
        L27:
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplBase3
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L46
            br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding r1 = new br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1.<init>(r4, r2, r3)
            int r4 = br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding.IsEnabledMessageCompanion
            int r4 = r4 + 87
            int r2 = r4 % 128
            br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding.FlutterError = r2
            int r4 = r4 % r0
            if (r4 == 0) goto L44
            return r1
        L44:
            r4 = 0
            throw r4
        L46:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding.ColorUtilsCompanion(android.view.View):br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
