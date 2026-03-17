package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ListAdapterHeaderBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    public final SomaTextView ColorUtils;
    public final View ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = Messages_gKt + 51;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 8 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ListAdapterHeaderBinding(ConstraintLayout constraintLayout, View view, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtils = somaTextView2;
    }

    public static ListAdapterHeaderBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = FlutterError + 67;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.IsEnabledMessage;
            z = true;
        } else {
            i = R.layout.IsEnabledMessage;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        ListAdapterHeaderBinding listAdapterHeaderBindingColorUtils = ColorUtils(viewInflate);
        int i4 = Messages_gKt + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return listAdapterHeaderBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[PHI: r3
      0x002f: PHI (r3v3 com.xpinc.soma.typography.SomaTextView) = (r3v2 com.xpinc.soma.typography.SomaTextView), (r3v5 com.xpinc.soma.typography.SomaTextView) binds: [B:10:0x002d, B:7:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding ColorUtils(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            if (r2 == 0) goto L4e
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding.FlutterError
            int r1 = r1 + 73
            int r3 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding.Messages_gKt = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L25
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityCallback_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            r4 = 23
            int r4 = r4 / 0
            if (r3 == 0) goto L4e
            goto L2f
        L25:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityCallback_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            if (r3 == 0) goto L4e
        L2f:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityServiceStubProxy
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            if (r4 == 0) goto L4e
            br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding r1 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1.<init>(r5, r2, r3, r4)
            int r5 = br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding.FlutterError
            int r5 = r5 + 125
            int r2 = r5 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding.Messages_gKt = r2
            int r5 = r5 % r0
            if (r5 == 0) goto L4c
            return r1
        L4c:
            r5 = 0
            throw r5
        L4e:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding.ColorUtils(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 123;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
