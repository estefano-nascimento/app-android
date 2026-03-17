package br.com.xpinc.stock.analysis.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.analysis.R;
import com.google.android.material.chip.Chip;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewOptionPreviewWithButtonBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final AppCompatImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final Chip FlutterError;
    public final ImageView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 5;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private ViewOptionPreviewWithButtonBinding(ConstraintLayout constraintLayout, ImageView imageView, AppCompatImageView appCompatImageView, Chip chip, SomaTextView somaTextView, AppCompatImageView appCompatImageView2) {
        this.ToggleMessageCompanion = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.ColorUtils = appCompatImageView;
        this.FlutterError = chip;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = appCompatImageView2;
    }

    public static ViewOptionPreviewWithButtonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewOptionPreviewWithButtonBinding viewOptionPreviewWithButtonBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = ToggleMessage + 123;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return viewOptionPreviewWithButtonBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.ImageView) = (r2v2 android.widget.ImageView), (r2v9 android.widget.ImageView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding IsEnabledMessage(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding.ToggleMessage
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.stock.analysis.R.id._CREATION
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 50
            int r3 = r3 / 0
            if (r2 == 0) goto L7f
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.analysis.R.id._CREATION
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L7f
        L27:
            r5 = r2
            int r1 = br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding.WakelockPlusApi
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding.ToggleMessage = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.analysis.R.id.ICustomTabsServiceStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r6 = r2
            androidx.appcompat.widget.AppCompatImageView r6 = (androidx.appcompat.widget.AppCompatImageView) r6
            if (r6 == 0) goto L7f
            int r1 = br.com.xpinc.stock.analysis.R.id.IEngagementSignalsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r7 = r2
            com.google.android.material.chip.Chip r7 = (com.google.android.material.chip.Chip) r7
            if (r7 == 0) goto L7f
            int r1 = br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding.ToggleMessage
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L72
            int r1 = br.com.xpinc.stock.analysis.R.id.ITrustedWebActivityServiceStub
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r8 = r0
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto L7f
            int r1 = br.com.xpinc.stock.analysis.R.id.MediaBrowserCompatMediaBrowserImplApi21
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r9 = r0
            androidx.appcompat.widget.AppCompatImageView r9 = (androidx.appcompat.widget.AppCompatImageView) r9
            if (r9 == 0) goto L7f
            br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding r0 = new br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding
            r4 = r10
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r0
        L72:
            int r0 = br.com.xpinc.stock.analysis.R.id.ITrustedWebActivityServiceStub
            android.view.View r10 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r0)
            com.xpinc.soma.typography.SomaTextView r10 = (com.xpinc.soma.typography.SomaTextView) r10
            r10 = 0
            r10.hashCode()
            throw r10
        L7f:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding.IsEnabledMessage(android.view.View):br.com.xpinc.stock.analysis.databinding.ViewOptionPreviewWithButtonBinding");
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 93;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        int i5 = i2 + 101;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
