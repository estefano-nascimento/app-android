package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpBannerBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 77;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private ViewSomaXpBannerBinding(ConstraintLayout constraintLayout, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = imageView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static ViewSomaXpBannerBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ColorUtils = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, viewGroup, false) : layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpBannerBinding viewSomaXpBannerBindingFlutterError = FlutterError(viewInflate);
        int i3 = ColorUtils + 11;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return viewSomaXpBannerBindingFlutterError;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (r0 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r0 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        return new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding((androidx.constraintlayout.widget.ConstraintLayout) r5, r3, r2, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding FlutterError(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding.ColorUtils
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L77
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ICustomTabsCallback_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 == 0) goto L63
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding.ToggleMessageCompanion
            int r1 = r1 + 67
            int r4 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding.ColorUtils = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L5a
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityServiceStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L63
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding.ToggleMessageCompanion
            int r1 = r1 + 47
            int r4 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding.ColorUtils = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L48
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityService_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            r4 = 55
            int r4 = r4 / 0
            if (r0 == 0) goto L63
            goto L52
        L48:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityService_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L63
        L52:
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding r1 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1.<init>(r5, r3, r2, r0)
            return r1
        L5a:
            int r0 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityServiceStubProxy
            android.view.View r5 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r0)
            com.xpinc.soma.typography.SomaTextView r5 = (com.xpinc.soma.typography.SomaTextView) r5
            throw r2
        L63:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        L77:
            int r0 = br.com.xpinc.mobile.soma.xpComponents.R.id.ICustomTabsCallback_Parcel
            android.view.View r5 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r0)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding.FlutterError(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding");
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
