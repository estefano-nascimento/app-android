package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpActionRowIconBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final View IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ViewSomaXpActionRowIconBinding(LinearLayout linearLayout, View view, AppCompatImageView appCompatImageView, LinearLayout linearLayout2, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.IsEnabledMessage = view;
        this.FlutterError = appCompatImageView;
        this.ColorUtilsCompanion = linearLayout2;
        this.ColorUtils = somaTextView;
    }

    public static ViewSomaXpActionRowIconBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup, true) : layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        return FlutterError(viewInflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a A[PHI: r2
      0x001a: PHI (r2v2 android.view.View) = (r2v1 android.view.View), (r2v6 android.view.View) binds: [B:8:0x0022, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding FlutterError(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding.Messages_gKt
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1c
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r3 = 81
            int r3 = r3 / 0
            if (r2 == 0) goto L4f
        L1a:
            r5 = r2
            goto L25
        L1c:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r2 == 0) goto L4f
            goto L1a
        L25:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r6 = r2
            androidx.appcompat.widget.AppCompatImageView r6 = (androidx.appcompat.widget.AppCompatImageView) r6
            if (r6 == 0) goto L4f
            r7 = r9
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IPostMessageServiceDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r2
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto L4f
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding r9 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding
            r3 = r9
            r4 = r7
            r3.<init>(r4, r5, r6, r7, r8)
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding.WakelockPlusApiCompanion
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding.Messages_gKt = r2
            int r1 = r1 % r0
            return r9
        L4f:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding.FlutterError(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpActionRowIconBinding");
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 85;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
