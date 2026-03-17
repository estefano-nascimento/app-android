package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewSomaXpBannerButtonBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final LinearLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i3 = Messages_gKt + 29;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutColorUtils;
    }

    private ViewSomaXpBannerButtonBinding(LinearLayout linearLayout, SomaButton somaButton, ImageView imageView, LinearLayout linearLayout2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.WakelockPlusApi = linearLayout;
        this.ColorUtilsCompanion = somaButton;
        this.FlutterError = imageView;
        this.IsEnabledMessage = linearLayout2;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static ViewSomaXpBannerButtonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanioncodec2, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpBannerButtonBinding viewSomaXpBannerButtonBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpBannerButtonBindingColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[PHI: r0 r2
      0x003e: PHI (r0v4 android.widget.LinearLayout) = (r0v3 android.widget.LinearLayout), (r0v7 android.widget.LinearLayout) binds: [B:12:0x004c, B:9:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r2v6 com.xpinc.soma.typography.SomaTextView) = (r2v5 com.xpinc.soma.typography.SomaTextView), (r2v8 com.xpinc.soma.typography.SomaTextView) binds: [B:12:0x004c, B:9:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding ColorUtilsCompanion(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding.WakelockPlusApiCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding.Messages_gKt = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r5 = r2
            com.xpinc.soma.buttons.SomaButton r5 = (com.xpinc.soma.buttons.SomaButton) r5
            if (r5 == 0) goto L62
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ICustomTabsCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L62
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding.Messages_gKt
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L41
            r0 = r10
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.INotificationSideChannelDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            r3 = 42
            int r3 = r3 / 0
            if (r2 == 0) goto L62
        L3e:
            r7 = r0
            r8 = r2
            goto L4f
        L41:
            r0 = r10
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.INotificationSideChannelDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L62
            goto L3e
        L4f:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityService_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r9 = r0
            com.xpinc.soma.typography.SomaTextView r9 = (com.xpinc.soma.typography.SomaTextView) r9
            if (r9 == 0) goto L62
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding r10 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding
            r3 = r10
            r4 = r7
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r10
        L62:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerButtonBinding");
    }

    private LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
