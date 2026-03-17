package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewHomeUpdatedAtBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ImageView ColorUtils;
    public final ViewFlipper ColorUtilsCompanion;
    public final ProgressBar FlutterError;
    private final RelativeLayout IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return relativeLayoutIsEnabledMessage;
    }

    private ViewHomeUpdatedAtBinding(RelativeLayout relativeLayout, ImageView imageView, ProgressBar progressBar, TextView textView, ViewFlipper viewFlipper) {
        this.IsEnabledMessage = relativeLayout;
        this.ColorUtils = imageView;
        this.FlutterError = progressBar;
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtilsCompanion = viewFlipper;
    }

    public static ViewHomeUpdatedAtBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewHomeUpdatedAtBinding viewHomeUpdatedAtBindingColorUtils = ColorUtils(layoutInflater);
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 45;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return viewHomeUpdatedAtBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewHomeUpdatedAtBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewHomeUpdatedAtBinding viewHomeUpdatedAtBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.MediaBrowserCompatMediaBrowserImplApi211, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewHomeUpdatedAtBindingColorUtils;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[PHI: r0
      0x0046: PHI (r0v4 android.widget.TextView) = (r0v3 android.widget.TextView), (r0v8 android.widget.TextView) binds: [B:12:0x0044, B:9:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding ColorUtils(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding.ToggleMessageCompanion
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.ITrustedWebActivityCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r5 = r2
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            if (r5 == 0) goto L5c
            int r1 = br.com.xp.dynamic.R.id.AudioAttributesImplApi21Parcelizer
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r6 = r2
            android.widget.ProgressBar r6 = (android.widget.ProgressBar) r6
            if (r6 == 0) goto L5c
            int r1 = br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding.WakelockPlusApiCompanion
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L3c
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r2 = 34
            int r2 = r2 / 0
            if (r0 == 0) goto L5c
            goto L46
        L3c:
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L5c
        L46:
            r7 = r0
            int r1 = br.com.xp.dynamic.R.id.MediaMetadataCompat1
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r0
            android.widget.ViewFlipper r8 = (android.widget.ViewFlipper) r8
            if (r8 == 0) goto L5c
            br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding r0 = new br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding
            r4 = r9
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r0
        L5c:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding.ColorUtils(android.view.View):br.com.xp.dynamic.databinding.ViewHomeUpdatedAtBinding");
    }

    public final RelativeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        RelativeLayout relativeLayout = this.IsEnabledMessage;
        int i5 = i3 + 51;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return relativeLayout;
        }
        throw null;
    }
}
