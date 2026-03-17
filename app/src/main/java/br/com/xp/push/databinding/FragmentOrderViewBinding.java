package br.com.xp.push.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.push.R;
import br.com.xp.xpviewcomponents.databinding.ContainerWalletErrorWhiteBinding;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentOrderViewBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final ContainerWalletErrorWhiteBinding ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final Group FlutterError;
    public final SomaButton IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final TextView ToggleMessage;
    private final ConstraintLayout WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i3 = ToggleMessageCompanion + 123;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return constraintLayoutFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private FragmentOrderViewBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, ContainerWalletErrorWhiteBinding containerWalletErrorWhiteBinding, Group group, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.WakelockPlusApi = constraintLayout;
        this.IsEnabledMessage = somaButton;
        this.IsEnabledMessageCompanion = somaButton2;
        this.ColorUtils = containerWalletErrorWhiteBinding;
        this.FlutterError = group;
        this.ColorUtilsCompanion = recyclerView;
        this.ToggleMessage = textView;
        this.WakelockPlusApiCompanion = textView2;
    }

    public static FragmentOrderViewBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentOrderViewBinding fragmentOrderViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        int i5 = ToggleMessageCompanion + 119;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 56 / 0;
        }
        return fragmentOrderViewBindingColorUtilsCompanion;
    }

    private static FragmentOrderViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentOrderViewBinding fragmentOrderViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.WakelockPlusApi, (ViewGroup) null, false));
        int i4 = Messages_gKt + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentOrderViewBindingColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e A[PHI: r3
      0x003e: PHI (r3v4 com.xpinc.soma.buttons.SomaButton) = (r3v3 com.xpinc.soma.buttons.SomaButton), (r3v12 com.xpinc.soma.buttons.SomaButton) binds: [B:12:0x003c, B:9:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.push.databinding.FragmentOrderViewBinding ColorUtilsCompanion(android.view.View r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.databinding.FragmentOrderViewBinding.Messages_gKt
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xp.push.databinding.FragmentOrderViewBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto Lb2
            int r1 = br.com.xp.push.R.id.ColorUtilsCompanion
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r6 = r3
            com.xpinc.soma.buttons.SomaButton r6 = (com.xpinc.soma.buttons.SomaButton) r6
            if (r6 == 0) goto L9e
            int r1 = br.com.xp.push.databinding.FragmentOrderViewBinding.ToggleMessageCompanion
            int r1 = r1 + 75
            int r3 = r1 % 128
            br.com.xp.push.databinding.FragmentOrderViewBinding.Messages_gKt = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L34
            int r1 = br.com.xp.push.R.id.WakelockPlusApi
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.buttons.SomaButton r3 = (com.xpinc.soma.buttons.SomaButton) r3
            r4 = 91
            int r4 = r4 / 0
            if (r3 == 0) goto L9e
            goto L3e
        L34:
            int r1 = br.com.xp.push.R.id.WakelockPlusApi
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.buttons.SomaButton r3 = (com.xpinc.soma.buttons.SomaButton) r3
            if (r3 == 0) goto L9e
        L3e:
            r7 = r3
            int r1 = br.com.xp.push.R.id.WakelockPlusApiCodec
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            if (r3 == 0) goto L9e
            br.com.xp.xpviewcomponents.databinding.ContainerWalletErrorWhiteBinding r8 = br.com.xp.xpviewcomponents.databinding.ContainerWalletErrorWhiteBinding.IsEnabledMessage(r3)
            int r1 = br.com.xp.push.R.id._BOUNDARY
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r9 = r3
            androidx.constraintlayout.widget.Group r9 = (androidx.constraintlayout.widget.Group) r9
            if (r9 == 0) goto L9e
            int r1 = br.com.xp.push.databinding.FragmentOrderViewBinding.ToggleMessageCompanion
            int r1 = r1 + 75
            int r3 = r1 % 128
            br.com.xp.push.databinding.FragmentOrderViewBinding.Messages_gKt = r3
            int r1 = r1 % r0
            int r1 = br.com.xp.push.R.id.ICustomTabsCallback_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r10 = r3
            androidx.recyclerview.widget.RecyclerView r10 = (androidx.recyclerview.widget.RecyclerView) r10
            if (r10 == 0) goto L9e
            int r1 = br.com.xp.push.R.id.ITrustedWebActivityServiceDefault
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r11 = r3
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L9e
            int r1 = br.com.xp.push.databinding.FragmentOrderViewBinding.Messages_gKt
            int r1 = r1 + 33
            int r3 = r1 % 128
            br.com.xp.push.databinding.FragmentOrderViewBinding.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L95
            int r1 = br.com.xp.push.R.id.INotificationSideChannel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r12 = r0
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L9e
            br.com.xp.push.databinding.FragmentOrderViewBinding r0 = new br.com.xp.push.databinding.FragmentOrderViewBinding
            r5 = r13
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
        L95:
            int r0 = br.com.xp.push.R.id.INotificationSideChannel
            android.view.View r13 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r0)
            android.widget.TextView r13 = (android.widget.TextView) r13
            throw r2
        L9e:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r13 = r1.concat(r13)
            r0.<init>(r13)
            throw r0
        Lb2:
            int r0 = br.com.xp.push.R.id.ColorUtilsCompanion
            android.view.View r13 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r0)
            com.xpinc.soma.buttons.SomaButton r13 = (com.xpinc.soma.buttons.SomaButton) r13
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.databinding.FragmentOrderViewBinding.ColorUtilsCompanion(android.view.View):br.com.xp.push.databinding.FragmentOrderViewBinding");
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 61;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.WakelockPlusApi;
        int i4 = i2 + 119;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
