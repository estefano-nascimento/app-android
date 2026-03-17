package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardSenderReceiverInformationBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final Guideline FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanion + 9;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private SomaXpCardSenderReceiverInformationBinding(ConstraintLayout constraintLayout, Guideline guideline, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4) {
        this.ToggleMessage = constraintLayout;
        this.FlutterError = guideline;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.IsEnabledMessageCompanion = somaTextView3;
        this.ColorUtils = somaTextView4;
    }

    public static SomaXpCardSenderReceiverInformationBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaXpCardSenderReceiverInformationBinding somaXpCardSenderReceiverInformationBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return somaXpCardSenderReceiverInformationBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        if (r0 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        if (r0 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        return new br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding((androidx.constraintlayout.widget.ConstraintLayout) r11, r6, r7, r8, r9, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding IsEnabledMessageCompanion(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding.Messages_gKt
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L95
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.ICustomTabsCallback_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r6 = r3
            androidx.constraintlayout.widget.Guideline r6 = (androidx.constraintlayout.widget.Guideline) r6
            if (r6 == 0) goto L81
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.ITrustedWebActivityServiceStubProxy
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r7 = r3
            com.xpinc.soma.typography.SomaTextView r7 = (com.xpinc.soma.typography.SomaTextView) r7
            if (r7 == 0) goto L81
            int r1 = br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding.Messages_gKt
            int r1 = r1 + 59
            int r3 = r1 % 128
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L75
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.INotificationSideChannelStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r8 = r2
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto L81
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.read
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r9 = r2
            com.xpinc.soma.typography.SomaTextView r9 = (com.xpinc.soma.typography.SomaTextView) r9
            if (r9 == 0) goto L81
            int r1 = br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding.Messages_gKt
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L60
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.INotificationSideChannelStub
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            r2 = 90
            int r2 = r2 / 0
            if (r0 == 0) goto L81
            goto L6a
        L60:
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.INotificationSideChannelStub
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L81
        L6a:
            r10 = r0
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding r0 = new br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding
            r5 = r11
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r0
        L75:
            int r0 = br.com.xpinc.mobile.soma.cards.R.id.INotificationSideChannelStubProxy
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            com.xpinc.soma.typography.SomaTextView r11 = (com.xpinc.soma.typography.SomaTextView) r11
            r2.hashCode()
            throw r2
        L81:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        L95:
            int r0 = br.com.xpinc.mobile.soma.cards.R.id.ICustomTabsCallback_Parcel
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            androidx.constraintlayout.widget.Guideline r11 = (androidx.constraintlayout.widget.Guideline) r11
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSenderReceiverInformationBinding");
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 61;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i4 = i2 + 113;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
