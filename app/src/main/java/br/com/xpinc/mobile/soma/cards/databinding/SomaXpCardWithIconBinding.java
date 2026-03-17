package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.badgenotification.SomaXpBadgeNotification;
import br.com.xpinc.mobile.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardWithIconBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final CardView IsEnabledMessage;
    public final SomaXpBadgeNotification IsEnabledMessageCompanion;
    public final LinearLayout Messages_gKt;
    public final AppCompatImageView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    private final LinearLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 52 / 0;
        }
        return linearLayoutColorUtilsCompanion;
    }

    private SomaXpCardWithIconBinding(LinearLayout linearLayout, AppCompatImageView appCompatImageView, SomaXpBadgeNotification somaXpBadgeNotification, CardView cardView, SomaTextView somaTextView, SomaTextView somaTextView2, LinearLayout linearLayout2, AppCompatImageView appCompatImageView2, SomaTextView somaTextView3) {
        this.WakelockPlusApiCompanion = linearLayout;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessageCompanion = somaXpBadgeNotification;
        this.IsEnabledMessage = cardView;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
        this.Messages_gKt = linearLayout2;
        this.ToggleMessage = appCompatImageView2;
        this.ToggleMessageCompanion = somaTextView3;
    }

    public static SomaXpCardWithIconBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApi = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup, false) : layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup, false);
        viewGroup.addView(viewInflate);
        return IsEnabledMessage(viewInflate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0082, code lost:
    
        if (r0 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008d, code lost:
    
        if (r0 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
    
        return new br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding(r10, r5, r6, r7, r8, r9, r10, r11, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c A[PHI: r2
      0x005c: PHI (r2v8 com.xpinc.soma.typography.SomaTextView) = (r2v7 com.xpinc.soma.typography.SomaTextView), (r2v14 com.xpinc.soma.typography.SomaTextView) binds: [B:16:0x005a, B:13:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding IsEnabledMessage(android.view.View r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r5 = r2
            androidx.appcompat.widget.AppCompatImageView r5 = (androidx.appcompat.widget.AppCompatImageView) r5
            if (r5 == 0) goto L98
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r6 = r2
            br.com.xpinc.mobile.soma.badgenotification.SomaXpBadgeNotification r6 = (br.com.xpinc.mobile.soma.badgenotification.SomaXpBadgeNotification) r6
            if (r6 == 0) goto L98
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.WakelockPlusApiCompanionExternalSyntheticLambda0
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r7 = r2
            androidx.cardview.widget.CardView r7 = (androidx.cardview.widget.CardView) r7
            if (r7 == 0) goto L98
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.WakelockPlusApiCodec
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r8 = r2
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto L98
            int r1 = br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L52
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            r3 = 15
            int r3 = r3 / 0
            if (r2 == 0) goto L98
            goto L5c
        L52:
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L98
        L5c:
            r9 = r2
            r10 = r13
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.IEngagementSignalsCallbackStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r11 = r2
            androidx.appcompat.widget.AppCompatImageView r11 = (androidx.appcompat.widget.AppCompatImageView) r11
            if (r11 == 0) goto L98
            int r1 = br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L85
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.MediaBrowserCompatMediaBrowserImplApi213
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            r2 = 53
            int r2 = r2 / 0
            if (r0 == 0) goto L98
            goto L8f
        L85:
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.MediaBrowserCompatMediaBrowserImplApi213
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L98
        L8f:
            r12 = r0
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding r13 = new br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding
            r3 = r13
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
        L98:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r13 = r1.concat(r13)
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding.IsEnabledMessage(android.view.View):br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding");
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
