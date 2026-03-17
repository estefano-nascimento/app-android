package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardBodyItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i3 = FlutterError + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutFlutterError;
    }

    private SomaXpCardBodyItemBinding(LinearLayout linearLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static SomaXpCardBodyItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaXpCardBodyItemBinding somaXpCardBodyItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false));
        int i4 = FlutterError + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return somaXpCardBodyItemBindingFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[PHI: r2
      0x0026: PHI (r2v3 com.xpinc.soma.typography.SomaTextView) = (r2v2 com.xpinc.soma.typography.SomaTextView), (r2v6 com.xpinc.soma.typography.SomaTextView) binds: [B:8:0x0024, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding FlutterError(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding.ColorUtils
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1c
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.ITrustedWebActivityCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            r3 = 6
            int r3 = r3 / 0
            if (r2 == 0) goto L59
            goto L26
        L1c:
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.ITrustedWebActivityCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L59
        L26:
            int r1 = br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding.FlutterError
            int r1 = r1 + 47
            int r3 = r1 % 128
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding.ColorUtils = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L4c
            int r1 = br.com.xpinc.mobile.soma.cards.R.id.ITrustedWebActivityCallback_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            if (r3 == 0) goto L59
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding r1 = new br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r1.<init>(r4, r2, r3)
            int r4 = br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding.FlutterError
            int r4 = r4 + 59
            int r2 = r4 % 128
            br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding.ColorUtils = r2
            int r4 = r4 % r0
            return r1
        L4c:
            int r0 = br.com.xpinc.mobile.soma.cards.R.id.ITrustedWebActivityCallback_Parcel
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r0)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            r4 = 0
            r4.hashCode()
            throw r4
        L59:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding.FlutterError(android.view.View):br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardBodyItemBinding");
    }

    public final LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 89 / 0;
        }
        return linearLayout;
    }
}
