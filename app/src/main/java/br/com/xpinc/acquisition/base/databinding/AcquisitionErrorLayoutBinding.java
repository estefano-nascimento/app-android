package br.com.xpinc.acquisition.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.acquisition.base.R;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionErrorLayoutBinding implements ViewBinding {
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final SomaTextView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaFeedback IsEnabledMessage;
    public final ScrollView IsEnabledMessageCompanion;
    public final LinkText Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final LinearLayout ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionErrorLayoutBinding(ConstraintLayout constraintLayout, ScrollView scrollView, ConstraintLayout constraintLayout2, SomaTextView somaTextView, SomaFeedback somaFeedback, ImageView imageView, LinkText linkText, SomaTextView somaTextView2, LinearLayout linearLayout) {
        this.WakelockPlusApi = constraintLayout;
        this.IsEnabledMessageCompanion = scrollView;
        this.ColorUtilsCompanion = constraintLayout2;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaFeedback;
        this.FlutterError = imageView;
        this.Messages_gKt = linkText;
        this.ToggleMessage = somaTextView2;
        this.ToggleMessageCompanion = linearLayout;
    }

    public static AcquisitionErrorLayoutBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        AcquisitionErrorLayoutBinding acquisitionErrorLayoutBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionErrorLayoutBindingColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d A[PHI: r2
      0x003d: PHI (r2v6 com.xpinc.soma.feedback.SomaFeedback) = (r2v5 com.xpinc.soma.feedback.SomaFeedback), (r2v18 com.xpinc.soma.feedback.SomaFeedback) binds: [B:14:0x0047, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079 A[PHI: r2
      0x0079: PHI (r2v12 com.xpinc.soma.typography.SomaTextView) = (r2v11 com.xpinc.soma.typography.SomaTextView), (r2v16 com.xpinc.soma.typography.SomaTextView) binds: [B:26:0x0083, B:23:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding ColorUtilsCompanion(android.view.View r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.R.id.ColorUtilsCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r5 = r2
            android.widget.ScrollView r5 = (android.widget.ScrollView) r5
            if (r5 == 0) goto Laa
            int r1 = br.com.xpinc.acquisition.base.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r6 = r2
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            if (r6 == 0) goto Laa
            int r1 = br.com.xpinc.acquisition.base.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r7 = r2
            com.xpinc.soma.typography.SomaTextView r7 = (com.xpinc.soma.typography.SomaTextView) r7
            if (r7 == 0) goto Laa
            int r1 = br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding.WakelockPlusApiCompanion
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L3f
            int r1 = br.com.xpinc.acquisition.base.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.feedback.SomaFeedback r2 = (com.xpinc.soma.feedback.SomaFeedback) r2
            r3 = 26
            int r3 = r3 / 0
            if (r2 == 0) goto Laa
        L3d:
            r8 = r2
            goto L4a
        L3f:
            int r1 = br.com.xpinc.acquisition.base.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.feedback.SomaFeedback r2 = (com.xpinc.soma.feedback.SomaFeedback) r2
            if (r2 == 0) goto Laa
            goto L3d
        L4a:
            int r1 = br.com.xpinc.acquisition.base.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r9 = r2
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto Laa
            int r1 = br.com.xpinc.acquisition.base.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r10 = r2
            com.xpinc.soma.typography.LinkText r10 = (com.xpinc.soma.typography.LinkText) r10
            if (r10 == 0) goto Laa
            int r1 = br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L7b
            int r1 = br.com.xpinc.acquisition.base.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            r3 = 87
            int r3 = r3 / 0
            if (r2 == 0) goto Laa
        L79:
            r11 = r2
            goto L86
        L7b:
            int r1 = br.com.xpinc.acquisition.base.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto Laa
            goto L79
        L86:
            int r1 = br.com.xpinc.acquisition.base.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r12 = r2
            android.widget.LinearLayout r12 = (android.widget.LinearLayout) r12
            if (r12 == 0) goto Laa
            br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding r1 = new br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding
            r4 = r13
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            int r13 = br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r13 = r13 + 45
            int r2 = r13 % 128
            br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding.WakelockPlusApiCompanion = r2
            int r13 = r13 % r0
            if (r13 == 0) goto La9
            r13 = 12
            int r13 = r13 / 0
        La9:
            return r1
        Laa:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r13 = r1.concat(r13)
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.acquisition.base.databinding.AcquisitionErrorLayoutBinding");
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApi;
        int i5 = i3 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
