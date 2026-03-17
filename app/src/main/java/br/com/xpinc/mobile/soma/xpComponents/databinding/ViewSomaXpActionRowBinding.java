package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.badgenotification.SomaXpBadgeNotification;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.toggles.SomaSwitch;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpActionRowBinding implements ViewBinding {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final ConstraintLayout ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaXpBadgeNotification FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaSwitch ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private ViewSomaXpActionRowBinding(ConstraintLayout constraintLayout, SomaXpBadgeNotification somaXpBadgeNotification, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout3, SomaSwitch somaSwitch, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4) {
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        this.FlutterError = somaXpBadgeNotification;
        this.ColorUtils = constraintLayout2;
        this.IsEnabledMessage = appCompatImageView;
        this.IsEnabledMessageCompanion = appCompatImageView2;
        this.ColorUtilsCompanion = constraintLayout3;
        this.ToggleMessageCompanion = somaSwitch;
        this.ToggleMessage = somaTextView;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.WakelockPlusApi = somaTextView3;
        this.Messages_gKt = somaTextView4;
    }

    public static ViewSomaXpActionRowBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpActionRowBinding viewSomaXpActionRowBindingFlutterError = FlutterError(viewInflate);
        int i4 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpActionRowBindingFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048 A[PHI: r2
      0x0048: PHI (r2v6 androidx.appcompat.widget.AppCompatImageView) = (r2v5 androidx.appcompat.widget.AppCompatImageView), (r2v11 androidx.appcompat.widget.AppCompatImageView) binds: [B:14:0x0046, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding FlutterError(android.view.View r15) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            r5 = r2
            br.com.xpinc.mobile.soma.badgenotification.SomaXpBadgeNotification r5 = (br.com.xpinc.mobile.soma.badgenotification.SomaXpBadgeNotification) r5
            if (r5 == 0) goto La3
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            r6 = r2
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            if (r6 == 0) goto La3
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            r7 = r2
            androidx.appcompat.widget.AppCompatImageView r7 = (androidx.appcompat.widget.AppCompatImageView) r7
            if (r7 == 0) goto La3
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding.ArtificialStackFrames
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L3e
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.WakelockPlusApiCompanionExternalSyntheticLambda0
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            r3 = 18
            int r3 = r3 / 0
            if (r2 == 0) goto La3
            goto L48
        L3e:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.WakelockPlusApiCompanionExternalSyntheticLambda0
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            if (r2 == 0) goto La3
        L48:
            r8 = r2
            r9 = r15
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IEngagementSignalsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            r10 = r2
            com.xpinc.soma.toggles.SomaSwitch r10 = (com.xpinc.soma.toggles.SomaSwitch) r10
            if (r10 == 0) goto La3
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityServiceDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            r11 = r2
            com.xpinc.soma.typography.SomaTextView r11 = (com.xpinc.soma.typography.SomaTextView) r11
            if (r11 == 0) goto La3
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding.ArtificialStackFrames = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L96
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityCallback_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            r12 = r0
            com.xpinc.soma.typography.SomaTextView r12 = (com.xpinc.soma.typography.SomaTextView) r12
            if (r12 == 0) goto La3
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityServiceStubProxy
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            r13 = r0
            com.xpinc.soma.typography.SomaTextView r13 = (com.xpinc.soma.typography.SomaTextView) r13
            if (r13 == 0) goto La3
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.INotificationSideChannel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r1)
            r14 = r0
            com.xpinc.soma.typography.SomaTextView r14 = (com.xpinc.soma.typography.SomaTextView) r14
            if (r14 == 0) goto La3
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding r15 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding
            r3 = r15
            r4 = r9
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r15
        L96:
            int r0 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityCallback_Parcel
            android.view.View r15 = androidx.viewbinding.ViewBindings.findChildViewById(r15, r0)
            com.xpinc.soma.typography.SomaTextView r15 = (com.xpinc.soma.typography.SomaTextView) r15
            r15 = 0
            r15.hashCode()
            throw r15
        La3:
            android.content.res.Resources r15 = r15.getResources()
            java.lang.String r15 = r15.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding.FlutterError(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowBinding");
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
