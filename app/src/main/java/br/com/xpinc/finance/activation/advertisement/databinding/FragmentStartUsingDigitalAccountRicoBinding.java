package br.com.xpinc.finance.activation.advertisement.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.finance.activation.advertisement.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentStartUsingDigitalAccountRicoBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final ImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final LinkText IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final ScrollView ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ScrollView scrollViewColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 103;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return scrollViewColorUtilsCompanion;
    }

    private FragmentStartUsingDigitalAccountRicoBinding(ScrollView scrollView, ConstraintLayout constraintLayout, ImageView imageView, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ToggleMessage = scrollView;
        this.FlutterError = constraintLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = linkText;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static FragmentStartUsingDigitalAccountRicoBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(layoutInflater);
        }
        FlutterError(layoutInflater);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FragmentStartUsingDigitalAccountRicoBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentStartUsingDigitalAccountRicoBinding fragmentStartUsingDigitalAccountRicoBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ArtificialStackFrames, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 53;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return fragmentStartUsingDigitalAccountRicoBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 androidx.constraintlayout.widget.ConstraintLayout) = (r2v2 androidx.constraintlayout.widget.ConstraintLayout), (r2v8 androidx.constraintlayout.widget.ConstraintLayout) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding ColorUtils(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding.ToggleMessageCompanion
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.finance.activation.advertisement.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            r3 = 55
            int r3 = r3 / 0
            if (r2 == 0) goto L67
            goto L27
        L1d:
            int r1 = br.com.xpinc.finance.activation.advertisement.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            if (r2 == 0) goto L67
        L27:
            r5 = r2
            int r1 = br.com.xpinc.finance.activation.advertisement.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L67
            int r1 = br.com.xpinc.finance.activation.advertisement.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r7 = r2
            com.xpinc.soma.typography.LinkText r7 = (com.xpinc.soma.typography.LinkText) r7
            if (r7 == 0) goto L67
            int r1 = br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding.WakelockPlusApi
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.finance.activation.advertisement.R.id.Messages_gKt
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r8 = r0
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto L67
            int r1 = br.com.xpinc.finance.activation.advertisement.R.id.WakelockPlusApiCompanion
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r9 = r0
            com.xpinc.soma.typography.SomaTextView r9 = (com.xpinc.soma.typography.SomaTextView) r9
            if (r9 == 0) goto L67
            br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding r0 = new br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding
            r4 = r10
            android.widget.ScrollView r4 = (android.widget.ScrollView) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r0
        L67:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding.ColorUtils(android.view.View):br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding");
    }

    public final ScrollView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 1;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ScrollView scrollView = this.ToggleMessage;
        int i5 = i2 + 45;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return scrollView;
    }
}
