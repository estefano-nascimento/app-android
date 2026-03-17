package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpClipboardBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    public final ImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ConstraintLayout IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessage + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private ViewSomaXpClipboardBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = constraintLayout2;
        this.ColorUtils = imageView;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static ViewSomaXpClipboardBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsServiceStubProxy, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpClipboardBinding viewSomaXpClipboardBindingFlutterError = FlutterError(viewInflate);
        int i4 = ToggleMessage + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpClipboardBindingFlutterError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if (r4 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        r6 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding(r1, r1, r3, r4);
        r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding.FlutterError + 121;
        br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding.ToggleMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if ((r1 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        r0 = 13 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
        if (r4 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding FlutterError(android.view.View r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = r6
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r2 = br.com.xpinc.mobile.soma.xpComponents.R.id.CoroutineDebuggingKt
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r2)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 == 0) goto L49
            int r2 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding.ToggleMessage
            int r2 = r2 + 109
            int r4 = r2 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding.FlutterError = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L2a
            int r2 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityService
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r2)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            r5 = 96
            int r5 = r5 / 0
            if (r4 == 0) goto L49
            goto L34
        L2a:
            int r2 = br.com.xpinc.mobile.soma.xpComponents.R.id.ITrustedWebActivityService
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r2)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            if (r4 == 0) goto L49
        L34:
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding r6 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding
            r6.<init>(r1, r1, r3, r4)
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding.FlutterError
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L48
            r0 = 13
            int r0 = r0 / 0
        L48:
            return r6
        L49:
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r6 = r6.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding.FlutterError(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding");
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
