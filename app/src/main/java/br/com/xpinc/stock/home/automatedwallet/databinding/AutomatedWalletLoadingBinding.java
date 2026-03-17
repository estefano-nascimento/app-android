package br.com.xpinc.stock.home.automatedwallet.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.cards.SomaCardService;

/* JADX INFO: loaded from: classes3.dex */
public final class AutomatedWalletLoadingBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    public final View ColorUtils;
    public final SomaCardService ColorUtilsCompanion;
    public final SomaCardService FlutterError;
    public final SomaCardService IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    private final LinearLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutIsEnabledMessageCompanion;
    }

    private AutomatedWalletLoadingBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaCardService somaCardService, SomaCardService somaCardService2, SomaCardService somaCardService3, View view) {
        this.WakelockPlusApi = linearLayout;
        this.IsEnabledMessageCompanion = linearLayout2;
        this.IsEnabledMessage = somaCardService;
        this.FlutterError = somaCardService2;
        this.ColorUtilsCompanion = somaCardService3;
        this.ColorUtils = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r1 r3
      0x002d: PHI (r1v6 android.widget.LinearLayout) = (r1v5 android.widget.LinearLayout), (r1v13 android.widget.LinearLayout) binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r3v2 com.xpinc.soma.cards.SomaCardService) = (r3v1 com.xpinc.soma.cards.SomaCardService), (r3v4 com.xpinc.soma.cards.SomaCardService) binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding IsEnabledMessage(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding.Messages_gKt
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L20
            r1 = r11
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            int r2 = br.com.xpinc.stock.home.automatedwallet.R.id.IsEnabledMessage
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r2)
            com.xpinc.soma.cards.SomaCardService r3 = (com.xpinc.soma.cards.SomaCardService) r3
            r4 = 18
            int r4 = r4 / 0
            if (r3 == 0) goto L6a
            goto L2d
        L20:
            r1 = r11
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            int r2 = br.com.xpinc.stock.home.automatedwallet.R.id.IsEnabledMessage
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r2)
            com.xpinc.soma.cards.SomaCardService r3 = (com.xpinc.soma.cards.SomaCardService) r3
            if (r3 == 0) goto L6a
        L2d:
            r6 = r1
            r7 = r3
            int r2 = br.com.xpinc.stock.home.automatedwallet.R.id.IsEnabledMessageCompanion
            android.view.View r1 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r2)
            r8 = r1
            com.xpinc.soma.cards.SomaCardService r8 = (com.xpinc.soma.cards.SomaCardService) r8
            if (r8 == 0) goto L6a
            int r1 = br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding.Messages_gKt
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L60
            int r2 = br.com.xpinc.stock.home.automatedwallet.R.id.Messages_gKt
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r2)
            r9 = r0
            com.xpinc.soma.cards.SomaCardService r9 = (com.xpinc.soma.cards.SomaCardService) r9
            if (r9 == 0) goto L6a
            int r2 = br.com.xpinc.stock.home.automatedwallet.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r10 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r2)
            if (r10 == 0) goto L6a
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding r11 = new br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding
            r4 = r11
            r5 = r6
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r11
        L60:
            int r0 = br.com.xpinc.stock.home.automatedwallet.R.id.Messages_gKt
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            com.xpinc.soma.cards.SomaCardService r11 = (com.xpinc.soma.cards.SomaCardService) r11
            r11 = 0
            throw r11
        L6a:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding.IsEnabledMessage(android.view.View):br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletLoadingBinding");
    }

    private LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.WakelockPlusApi;
        int i5 = i3 + 31;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
        return linearLayout;
    }
}
