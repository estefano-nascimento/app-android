package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.productoperations.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemCustomerAccountBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final TextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final View FlutterError;
    public final TextView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    private final LinearLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = ToggleMessage + 35;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 76 / 0;
        }
        return linearLayoutIsEnabledMessage;
    }

    private ItemCustomerAccountBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, View view) {
        this.WakelockPlusApiCompanion = linearLayout;
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = textView;
        this.IsEnabledMessageCompanion = textView2;
        this.IsEnabledMessage = textView3;
        this.FlutterError = view;
    }

    public static ItemCustomerAccountBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ItemCustomerAccountBinding itemCustomerAccountBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = ToggleMessage + 35;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return itemCustomerAccountBindingColorUtilsCompanion;
    }

    private static ItemCustomerAccountBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ItemCustomerAccountBinding itemCustomerAccountBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ICustomTabsServiceDefault, (ViewGroup) null, false));
        int i4 = ToggleMessage + 53;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return itemCustomerAccountBindingIsEnabledMessage;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.ImageView) = (r2v2 android.widget.ImageView), (r2v10 android.widget.ImageView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.productoperations.databinding.ItemCustomerAccountBinding IsEnabledMessage(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.databinding.ItemCustomerAccountBinding.WakelockPlusApi
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.ItemCustomerAccountBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xp.productoperations.R.id.ITrustedWebActivityCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 45
            int r3 = r3 / 0
            if (r2 == 0) goto L6d
            goto L27
        L1d:
            int r1 = br.com.xp.productoperations.R.id.ITrustedWebActivityCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L6d
        L27:
            r5 = r2
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplApi212
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r6 = r2
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L6d
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplApi215
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L6d
            int r1 = br.com.xp.productoperations.databinding.ItemCustomerAccountBinding.WakelockPlusApi
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.ItemCustomerAccountBinding.ToggleMessage = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplApi216
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L6d
            int r1 = br.com.xp.productoperations.databinding.ItemCustomerAccountBinding.ToggleMessage
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.ItemCustomerAccountBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaItem1
            android.view.View r9 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            if (r9 == 0) goto L6d
            br.com.xp.productoperations.databinding.ItemCustomerAccountBinding r0 = new br.com.xp.productoperations.databinding.ItemCustomerAccountBinding
            r4 = r10
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r0
        L6d:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.databinding.ItemCustomerAccountBinding.IsEnabledMessage(android.view.View):br.com.xp.productoperations.databinding.ItemCustomerAccountBinding");
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = this.WakelockPlusApiCompanion;
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return linearLayout;
    }
}
