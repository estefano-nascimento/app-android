package br.com.xp.xpviewcomponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.xpviewcomponents.R;

/* JADX INFO: loaded from: classes3.dex */
public final class LoginLegacyButtonXpBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;
    public final TextView ColorUtils;
    public final View ColorUtilsCompanion;
    private final FrameLayout IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        FrameLayout frameLayoutColorUtils = ColorUtils();
        int i3 = FlutterError + 87;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return frameLayoutColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private LoginLegacyButtonXpBinding(FrameLayout frameLayout, ImageView imageView, View view, TextView textView) {
        this.IsEnabledMessage = frameLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtilsCompanion = view;
        this.ColorUtils = textView;
    }

    public static LoginLegacyButtonXpBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout._CREATION, viewGroup, false);
        viewGroup.addView(viewInflate);
        LoginLegacyButtonXpBinding loginLegacyButtonXpBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = WakelockPlusApi + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return loginLegacyButtonXpBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036 A[PHI: r3
      0x0036: PHI (r3v2 android.view.View) = (r3v1 android.view.View), (r3v3 android.view.View) binds: [B:10:0x0034, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding ColorUtilsCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding.FlutterError
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.xpviewcomponents.R.id.ICustomTabsCallbackStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L51
            int r1 = br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding.FlutterError
            int r1 = r1 + 119
            int r3 = r1 % 128
            br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding.WakelockPlusApi = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L2e
            int r1 = br.com.xp.xpviewcomponents.R.id.IEngagementSignalsCallback_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            r4 = 24
            int r4 = r4 / 0
            if (r3 == 0) goto L51
            goto L36
        L2e:
            int r1 = br.com.xp.xpviewcomponents.R.id.IEngagementSignalsCallback_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            if (r3 == 0) goto L51
        L36:
            int r1 = br.com.xp.xpviewcomponents.R.id.MediaBrowserCompatItemCallback
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L51
            br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding r1 = new br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r1.<init>(r5, r2, r3, r4)
            int r5 = br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding.WakelockPlusApi
            int r5 = r5 + 67
            int r2 = r5 % 128
            br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding.FlutterError = r2
            int r5 = r5 % r0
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
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding.ColorUtilsCompanion(android.view.View):br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding");
    }

    public final FrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        FrameLayout frameLayout = this.IsEnabledMessage;
        int i5 = i3 + 117;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return frameLayout;
    }
}
