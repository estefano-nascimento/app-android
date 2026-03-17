package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesLandingPageActivityBinding implements ViewBinding {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCodec;
    public final ImageView ColorUtils;
    public final NewServicesTabLandingPageLoadingIncludeBinding ColorUtilsCompanion;
    public final ServicesLandingPageIncludeBinding FlutterError;
    public final TermoCheckboxIncludeBinding IsEnabledMessage;
    public final FeedbackStateLayoutIncludeBinding IsEnabledMessageCompanion;
    public final SomaProgressView Messages_gKt;
    public final SomaToolbar ToggleMessage;
    private final ConstraintLayout ToggleMessageCompanion;
    public final ViewFlipper WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 103;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private NewServicesLandingPageActivityBinding(ConstraintLayout constraintLayout, FeedbackStateLayoutIncludeBinding feedbackStateLayoutIncludeBinding, TermoCheckboxIncludeBinding termoCheckboxIncludeBinding, ImageView imageView, ServicesLandingPageIncludeBinding servicesLandingPageIncludeBinding, NewServicesTabLandingPageLoadingIncludeBinding newServicesTabLandingPageLoadingIncludeBinding, SomaProgressView somaProgressView, View view, SomaToolbar somaToolbar, ViewFlipper viewFlipper) {
        this.ToggleMessageCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = feedbackStateLayoutIncludeBinding;
        this.IsEnabledMessage = termoCheckboxIncludeBinding;
        this.ColorUtils = imageView;
        this.FlutterError = servicesLandingPageIncludeBinding;
        this.ColorUtilsCompanion = newServicesTabLandingPageLoadingIncludeBinding;
        this.Messages_gKt = somaProgressView;
        this.WakelockPlusApiCompanion = view;
        this.ToggleMessage = somaToolbar;
        this.WakelockPlusApi = viewFlipper;
    }

    public static NewServicesLandingPageActivityBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i4 = ArtificialStackFrames + 75;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return newServicesLandingPageActivityBindingIsEnabledMessage;
    }

    private static NewServicesLandingPageActivityBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 27;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.FlutterError, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCodec + 95;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return newServicesLandingPageActivityBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066 A[PHI: r1 r3
      0x0066: PHI (r1v12 br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageLoadingIncludeBinding) = 
      (r1v11 br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageLoadingIncludeBinding)
      (r1v20 br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageLoadingIncludeBinding)
     binds: [B:18:0x0064, B:15:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r3v3 com.xpinc.soma.progress.SomaProgressView) = (r3v2 com.xpinc.soma.progress.SomaProgressView), (r3v6 com.xpinc.soma.progress.SomaProgressView) binds: [B:18:0x0064, B:15:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0099 A[PHI: r2
      0x0099: PHI (r2v7 int) = (r2v5 int), (r2v8 int) binds: [B:18:0x0064, B:15:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding ColorUtils(android.view.View r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.R.id._BOUNDARY
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            if (r2 == 0) goto L9a
            br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding r5 = br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding.IsEnabledMessage(r2)
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            if (r2 == 0) goto L9a
            br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding r6 = br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.IsEnabledMessageCompanion(r2)
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r7 = r2
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L9a
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsService
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            if (r2 == 0) goto L9a
            br.com.xpinc.stock.services.databinding.ServicesLandingPageIncludeBinding r8 = br.com.xpinc.stock.services.databinding.ServicesLandingPageIncludeBinding.ColorUtils(r2)
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsCallback_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            if (r2 == 0) goto L9a
            int r1 = br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding.ArtificialStackFrames
            int r1 = r1 + 73
            int r3 = r1 % 128
            br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding.WakelockPlusApiCodec = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L58
            br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageLoadingIncludeBinding r1 = br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageLoadingIncludeBinding.IsEnabledMessage(r2)
            int r2 = br.com.xpinc.stock.services.R.id.IPostMessageServiceDefault
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r2)
            com.xpinc.soma.progress.SomaProgressView r3 = (com.xpinc.soma.progress.SomaProgressView) r3
            r4 = 68
            int r4 = r4 / 0
            if (r3 == 0) goto L99
            goto L66
        L58:
            br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageLoadingIncludeBinding r1 = br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageLoadingIncludeBinding.IsEnabledMessage(r2)
            int r2 = br.com.xpinc.stock.services.R.id.IPostMessageServiceDefault
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r2)
            com.xpinc.soma.progress.SomaProgressView r3 = (com.xpinc.soma.progress.SomaProgressView) r3
            if (r3 == 0) goto L99
        L66:
            r9 = r1
            r10 = r3
            int r1 = br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding.WakelockPlusApiCodec
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding.ArtificialStackFrames = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.services.R.id.IPostMessageService_Parcel
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            if (r11 == 0) goto L9a
            int r1 = br.com.xpinc.stock.services.R.id.INotificationSideChannelStubProxy
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r12 = r0
            com.xpinc.soma.toolbar.SomaToolbar r12 = (com.xpinc.soma.toolbar.SomaToolbar) r12
            if (r12 == 0) goto L9a
            int r1 = br.com.xpinc.stock.services.R.id.INotificationSideChannel_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r13 = r0
            android.widget.ViewFlipper r13 = (android.widget.ViewFlipper) r13
            if (r13 == 0) goto L9a
            br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding r0 = new br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding
            r4 = r14
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L99:
            r1 = r2
        L9a:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding.ColorUtils(android.view.View):br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return constraintLayout;
    }
}
