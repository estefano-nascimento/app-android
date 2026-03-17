package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewActionBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;
    public final AppCompatImageView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 49;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewActionBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.ColorUtilsCompanion = appCompatImageView2;
        this.IsEnabledMessage = somaTextView;
    }

    public static ViewActionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ToggleMessage = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false) : layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewActionBinding viewActionBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i3 = ColorUtils + 17;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 95 / 0;
        }
        return viewActionBindingIsEnabledMessage;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (r4 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        r1 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding((androidx.constraintlayout.widget.ConstraintLayout) r6, r2, r3, r4);
        r6 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding.ToggleMessage + 103;
        br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (r4 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding IsEnabledMessage(android.view.View r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding.ColorUtils
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding.ToggleMessage = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            if (r2 == 0) goto L55
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ArtificialStackFrames
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            androidx.appcompat.widget.AppCompatImageView r3 = (androidx.appcompat.widget.AppCompatImageView) r3
            if (r3 == 0) goto L55
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding.ToggleMessage
            int r1 = r1 + 43
            int r4 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding.ColorUtils = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L3a
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IPostMessageServiceStubProxy
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            r5 = 81
            int r5 = r5 / 0
            if (r4 == 0) goto L55
            goto L44
        L3a:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IPostMessageServiceStubProxy
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            if (r4 == 0) goto L55
        L44:
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding r1 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r1.<init>(r6, r2, r3, r4)
            int r6 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding.ToggleMessage
            int r6 = r6 + 103
            int r2 = r6 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding.ColorUtils = r2
            int r6 = r6 % r0
            return r1
        L55:
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r6 = r6.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding.IsEnabledMessage(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ViewActionBinding");
    }

    private ConstraintLayout ColorUtilsCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.FlutterError;
            int i4 = 49 / 0;
        } else {
            constraintLayout = this.FlutterError;
        }
        int i5 = i2 + 49;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
