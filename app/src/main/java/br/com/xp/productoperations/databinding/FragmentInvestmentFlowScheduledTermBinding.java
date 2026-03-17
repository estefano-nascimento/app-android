package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentInvestmentFlowScheduledTermBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final TextView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final TextView FlutterError;
    public final TextView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    private final ConstraintLayout ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 37 / 0;
        } else {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private FragmentInvestmentFlowScheduledTermBinding(ConstraintLayout constraintLayout, SomaButton somaButton, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.ToggleMessage = constraintLayout;
        this.ColorUtilsCompanion = somaButton;
        this.ColorUtils = textView;
        this.IsEnabledMessage = textView2;
        this.FlutterError = textView3;
        this.IsEnabledMessageCompanion = textView4;
        this.Messages_gKt = textView5;
    }

    public static FragmentInvestmentFlowScheduledTermBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentFlowScheduledTermBinding fragmentInvestmentFlowScheduledTermBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout._BOUNDARY, viewGroup, false));
        int i4 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentInvestmentFlowScheduledTermBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r2
      0x0032: PHI (r2v4 android.widget.TextView) = (r2v3 android.widget.TextView), (r2v11 android.widget.TextView) binds: [B:10:0x0030, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding FlutterError(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r5 = r2
            com.xpinc.soma.buttons.SomaButton r5 = (com.xpinc.soma.buttons.SomaButton) r5
            if (r5 == 0) goto L8a
            int r1 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding.ToggleMessageCompanion
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L28
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r3 = 75
            int r3 = r3 / 0
            if (r2 == 0) goto L8a
            goto L32
        L28:
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L8a
        L32:
            r6 = r2
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatItemCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L8a
            int r1 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding.WakelockPlusApi
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L7d
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L8a
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatItemReceiver
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L8a
            int r1 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding.ToggleMessageCompanion
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImpl
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r10 = r0
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L8a
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding r0 = new br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding
            r4 = r11
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r0
        L7d:
            int r0 = br.com.xp.productoperations.R.id.MediaBrowserCompatMediaBrowserImplApi211
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            android.widget.TextView r11 = (android.widget.TextView) r11
            r11 = 0
            r11.hashCode()
            throw r11
        L8a:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding.FlutterError(android.view.View):br.com.xp.productoperations.databinding.FragmentInvestmentFlowScheduledTermBinding");
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i5 = i3 + 75;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return constraintLayout;
    }
}
