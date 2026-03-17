package br.com.xpinc.mobile.soma.widgets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.widgets.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewBannerBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final AppCompatImageView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final ViewFlipper IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private ViewBannerBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView, ViewFlipper viewFlipper) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = appCompatImageView;
        this.ColorUtils = appCompatImageView2;
        this.FlutterError = somaTextView;
        this.IsEnabledMessageCompanion = viewFlipper;
    }

    public static ViewBannerBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        ToggleMessage = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false) : layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewBannerBinding viewBannerBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i3 = ToggleMessageCompanion + 83;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return viewBannerBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r2
      0x0032: PHI (r2v4 androidx.appcompat.widget.AppCompatImageView) = (r2v3 androidx.appcompat.widget.AppCompatImageView), (r2v9 androidx.appcompat.widget.AppCompatImageView) binds: [B:10:0x0030, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding ColorUtilsCompanion(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.widgets.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r5 = r2
            androidx.appcompat.widget.AppCompatImageView r5 = (androidx.appcompat.widget.AppCompatImageView) r5
            if (r5 == 0) goto L74
            int r1 = br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding.ToggleMessage
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L28
            int r1 = br.com.xpinc.mobile.soma.widgets.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            r3 = 18
            int r3 = r3 / 0
            if (r2 == 0) goto L74
            goto L32
        L28:
            int r1 = br.com.xpinc.mobile.soma.widgets.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            if (r2 == 0) goto L74
        L32:
            r6 = r2
            int r1 = br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding.ToggleMessageCompanion
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding.ToggleMessage = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.mobile.soma.widgets.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r7 = r2
            com.xpinc.soma.typography.SomaTextView r7 = (com.xpinc.soma.typography.SomaTextView) r7
            if (r7 == 0) goto L74
            int r1 = br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding.ToggleMessage
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L67
            int r1 = br.com.xpinc.mobile.soma.widgets.R.id.WakelockPlusApiCompanion
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r0
            android.widget.ViewFlipper r8 = (android.widget.ViewFlipper) r8
            if (r8 == 0) goto L74
            br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding r0 = new br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding
            r4 = r9
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r0
        L67:
            int r0 = br.com.xpinc.mobile.soma.widgets.R.id.WakelockPlusApiCompanion
            android.view.View r9 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r0)
            android.widget.ViewFlipper r9 = (android.widget.ViewFlipper) r9
            r9 = 0
            r9.hashCode()
            throw r9
        L74:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding");
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 99;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
