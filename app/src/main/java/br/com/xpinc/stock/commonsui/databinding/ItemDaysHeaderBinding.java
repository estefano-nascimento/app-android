package br.com.xpinc.stock.commonsui.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemDaysHeaderBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final View FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private ItemDaysHeaderBinding(ConstraintLayout constraintLayout, View view, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5, SomaTextView somaTextView6, SomaTextView somaTextView7) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.FlutterError = view;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
        this.ColorUtils = somaTextView3;
        this.IsEnabledMessageCompanion = somaTextView4;
        this.ToggleMessage = somaTextView5;
        this.WakelockPlusApi = somaTextView6;
        this.Messages_gKt = somaTextView7;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[PHI: r2
      0x003a: PHI (r2v4 com.xpinc.soma.typography.SomaTextView) = (r2v3 com.xpinc.soma.typography.SomaTextView), (r2v13 com.xpinc.soma.typography.SomaTextView) binds: [B:12:0x0038, B:9:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.commonsui.databinding.ItemDaysHeaderBinding FlutterError(android.view.View r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commonsui.R.id.CoroutineDebuggingKt
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            if (r4 == 0) goto L8c
            int r1 = br.com.xpinc.stock.commonsui.R.id.ICustomTabsServiceDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r5 = r2
            com.xpinc.soma.typography.SomaTextView r5 = (com.xpinc.soma.typography.SomaTextView) r5
            if (r5 == 0) goto L8c
            int r1 = br.com.xpinc.stock.commonsui.databinding.ItemDaysHeaderBinding.ToggleMessageCompanion
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.databinding.ItemDaysHeaderBinding.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L30
            int r1 = br.com.xpinc.stock.commonsui.R.id.ICustomTabsServiceStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            r3 = 19
            int r3 = r3 / 0
            if (r2 == 0) goto L8c
            goto L3a
        L30:
            int r1 = br.com.xpinc.stock.commonsui.R.id.ICustomTabsServiceStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L8c
        L3a:
            r6 = r2
            int r1 = br.com.xpinc.stock.commonsui.R.id.IEngagementSignalsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r7 = r2
            com.xpinc.soma.typography.SomaTextView r7 = (com.xpinc.soma.typography.SomaTextView) r7
            if (r7 == 0) goto L8c
            int r1 = br.com.xpinc.stock.commonsui.R.id.IEngagementSignalsCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r8 = r2
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto L8c
            int r1 = br.com.xpinc.stock.commonsui.R.id.IEngagementSignalsCallback_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r9 = r2
            com.xpinc.soma.typography.SomaTextView r9 = (com.xpinc.soma.typography.SomaTextView) r9
            if (r9 == 0) goto L8c
            int r1 = br.com.xpinc.stock.commonsui.R.id.IPostMessageService
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r10 = r2
            com.xpinc.soma.typography.SomaTextView r10 = (com.xpinc.soma.typography.SomaTextView) r10
            if (r10 == 0) goto L8c
            int r1 = br.com.xpinc.stock.commonsui.R.id.IEngagementSignalsCallbackStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r11 = r2
            com.xpinc.soma.typography.SomaTextView r11 = (com.xpinc.soma.typography.SomaTextView) r11
            if (r11 == 0) goto L8c
            br.com.xpinc.stock.commonsui.databinding.ItemDaysHeaderBinding r1 = new br.com.xpinc.stock.commonsui.databinding.ItemDaysHeaderBinding
            r3 = r12
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            int r12 = br.com.xpinc.stock.commonsui.databinding.ItemDaysHeaderBinding.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r12 = r12 + 91
            int r2 = r12 % 128
            br.com.xpinc.stock.commonsui.databinding.ItemDaysHeaderBinding.ToggleMessageCompanion = r2
            int r12 = r12 % r0
            if (r12 != 0) goto L87
            return r1
        L87:
            r12 = 0
            r12.hashCode()
            throw r12
        L8c:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.databinding.ItemDaysHeaderBinding.FlutterError(android.view.View):br.com.xpinc.stock.commonsui.databinding.ItemDaysHeaderBinding");
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i4 = i3 + 15;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
