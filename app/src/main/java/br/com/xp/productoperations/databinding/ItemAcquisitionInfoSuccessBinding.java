package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.productoperations.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemAcquisitionInfoSuccessBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final TextView ColorUtils;
    private final ConstraintLayout FlutterError;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 22 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private ItemAcquisitionInfoSuccessBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = textView;
        this.IsEnabledMessageCompanion = textView2;
    }

    public static ItemAcquisitionInfoSuccessBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ICustomTabsCallbackStub;
            z = true;
        } else {
            i = R.layout.ICustomTabsCallbackStub;
            z = false;
        }
        return FlutterError(layoutInflater.inflate(i, viewGroup, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.TextView) = (r2v2 android.widget.TextView), (r2v6 android.widget.TextView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding FlutterError(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding.ColorUtilsCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplBase2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r3 = 37
            int r3 = r3 / 0
            if (r2 == 0) goto L48
            goto L27
        L1d:
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplBase2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L48
        L27:
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplBase3
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L48
            br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding r1 = new br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1.<init>(r4, r2, r3)
            int r4 = br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding.IsEnabledMessage
            int r4 = r4 + 113
            int r2 = r4 % 128
            br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding.ColorUtilsCompanion = r2
            int r4 = r4 % r0
            if (r4 == 0) goto L47
            r4 = 44
            int r4 = r4 / 0
        L47:
            return r1
        L48:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding.FlutterError(android.view.View):br.com.xp.productoperations.databinding.ItemAcquisitionInfoSuccessBinding");
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.FlutterError;
        int i4 = i3 + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
