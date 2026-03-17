package br.com.xpinc.mobile.soma.sliders.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewSomaXpPresentationAdapterBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    public final SomaButton ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessage;
    public final ConstraintLayout ToggleMessageCompanion;
    public final LottieAnimationView WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ViewSomaXpPresentationAdapterBinding(ConstraintLayout constraintLayout, SomaButton somaButton, ConstraintLayout constraintLayout2, SomaTextView somaTextView, ImageView imageView, ImageView imageView2, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout3, SomaTextView somaTextView2) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.ColorUtils = somaButton;
        this.ColorUtilsCompanion = constraintLayout2;
        this.IsEnabledMessage = somaTextView;
        this.FlutterError = imageView;
        this.IsEnabledMessageCompanion = imageView2;
        this.WakelockPlusApi = lottieAnimationView;
        this.ToggleMessageCompanion = constraintLayout3;
        this.ToggleMessage = somaTextView2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038 A[PHI: r1 r3
      0x0038: PHI (r1v9 androidx.constraintlayout.widget.ConstraintLayout) = (r1v8 androidx.constraintlayout.widget.ConstraintLayout), (r1v26 androidx.constraintlayout.widget.ConstraintLayout) binds: [B:10:0x0036, B:7:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r3v2 com.xpinc.soma.typography.SomaTextView) = (r3v1 com.xpinc.soma.typography.SomaTextView), (r3v5 com.xpinc.soma.typography.SomaTextView) binds: [B:10:0x0036, B:7:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099 A[PHI: r2
      0x0099: PHI (r2v11 int) = (r2v2 int), (r2v12 int) binds: [B:10:0x0036, B:7:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding IsEnabledMessage(android.view.View r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.sliders.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r5 = r2
            com.xpinc.soma.buttons.SomaButton r5 = (com.xpinc.soma.buttons.SomaButton) r5
            if (r5 == 0) goto L9a
            int r1 = br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L2b
            r1 = r13
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r2 = br.com.xpinc.mobile.soma.sliders.R.id.IsEnabledMessageCompanion
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r2)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            r4 = 8
            int r4 = r4 / 0
            if (r3 == 0) goto L99
            goto L38
        L2b:
            r1 = r13
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r2 = br.com.xpinc.mobile.soma.sliders.R.id.IsEnabledMessageCompanion
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r2)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            if (r3 == 0) goto L99
        L38:
            r6 = r1
            r7 = r3
            int r1 = br.com.xpinc.mobile.soma.sliders.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r8 = r2
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            if (r8 == 0) goto L9a
            int r1 = br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding.Messages_gKt = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.mobile.soma.sliders.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r9 = r2
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L9a
            int r1 = br.com.xpinc.mobile.soma.sliders.R.id.ArtificialStackFrames
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r10 = r2
            com.airbnb.lottie.LottieAnimationView r10 = (com.airbnb.lottie.LottieAnimationView) r10
            if (r10 == 0) goto L9a
            int r1 = br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding.Messages_gKt
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.mobile.soma.sliders.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r11 = r2
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            if (r11 == 0) goto L9a
            int r1 = br.com.xpinc.mobile.soma.sliders.R.id.WakelockPlusApiCodec
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r12 = r2
            com.xpinc.soma.typography.SomaTextView r12 = (com.xpinc.soma.typography.SomaTextView) r12
            if (r12 == 0) goto L9a
            br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding r13 = new br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding
            r3 = r13
            r4 = r6
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            int r1 = br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding.Messages_gKt
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L98
            r0 = 6
            int r0 = r0 / 0
        L98:
            return r13
        L99:
            r1 = r2
        L9a:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r13 = r1.concat(r13)
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding.IsEnabledMessage(android.view.View):br.com.xpinc.mobile.soma.sliders.databinding.ViewSomaXpPresentationAdapterBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i5 = i3 + 19;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
        return constraintLayout;
    }
}
