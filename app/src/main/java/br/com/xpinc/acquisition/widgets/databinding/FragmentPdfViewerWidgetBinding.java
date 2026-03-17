package br.com.xpinc.acquisition.widgets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.acquisition.widgets.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentPdfViewerWidgetBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    public final PdfViewerSkeletonBinding ColorUtils;
    public final ViewFlipper ColorUtilsCompanion;
    private final ViewFlipper FlutterError;
    public final PdfViewerDataBinding IsEnabledMessage;
    public final PdfViewerErrorBinding IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessage + 107;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return viewFlipperIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FragmentPdfViewerWidgetBinding(ViewFlipper viewFlipper, PdfViewerErrorBinding pdfViewerErrorBinding, PdfViewerSkeletonBinding pdfViewerSkeletonBinding, PdfViewerDataBinding pdfViewerDataBinding, ViewFlipper viewFlipper2) {
        this.FlutterError = viewFlipper;
        this.IsEnabledMessageCompanion = pdfViewerErrorBinding;
        this.ColorUtils = pdfViewerSkeletonBinding;
        this.IsEnabledMessage = pdfViewerDataBinding;
        this.ColorUtilsCompanion = viewFlipper2;
    }

    public static FragmentPdfViewerWidgetBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentPdfViewerWidgetBinding fragmentPdfViewerWidgetBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        int i5 = ToggleMessage + 115;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return fragmentPdfViewerWidgetBindingIsEnabledMessageCompanion;
    }

    private static FragmentPdfViewerWidgetBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 29;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ColorUtils;
            z = true;
        } else {
            i = R.layout.ColorUtils;
            z = false;
        }
        return ColorUtilsCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        if (r2 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r2 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        r8 = (android.widget.ViewFlipper) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
    
        return new br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding(r8, r5, r0, br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding.ColorUtilsCompanion(r2), r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding ColorUtilsCompanion(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding.Messages_gKt
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L77
            int r1 = br.com.xpinc.acquisition.widgets.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r2 == 0) goto L63
            int r1 = br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding.ToggleMessage
            int r1 = r1 + 55
            int r3 = r1 % 128
            br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding.Messages_gKt = r3
            int r1 = r1 % r0
            br.com.xpinc.acquisition.widgets.databinding.PdfViewerErrorBinding r5 = br.com.xpinc.acquisition.widgets.databinding.PdfViewerErrorBinding.ColorUtilsCompanion(r2)
            int r1 = br.com.xpinc.acquisition.widgets.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r2 == 0) goto L63
            int r1 = br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding.Messages_gKt
            int r1 = r1 + 59
            int r3 = r1 % 128
            br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding.ToggleMessage = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L47
            br.com.xpinc.acquisition.widgets.databinding.PdfViewerSkeletonBinding r0 = br.com.xpinc.acquisition.widgets.databinding.PdfViewerSkeletonBinding.ColorUtils(r2)
            int r1 = br.com.xpinc.acquisition.widgets.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r3 = 14
            int r3 = r3 / 0
            if (r2 == 0) goto L63
            goto L53
        L47:
            br.com.xpinc.acquisition.widgets.databinding.PdfViewerSkeletonBinding r0 = br.com.xpinc.acquisition.widgets.databinding.PdfViewerSkeletonBinding.ColorUtils(r2)
            int r1 = br.com.xpinc.acquisition.widgets.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r2 == 0) goto L63
        L53:
            r6 = r0
            br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding r7 = br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding.ColorUtilsCompanion(r2)
            r8 = r9
            android.widget.ViewFlipper r8 = (android.widget.ViewFlipper) r8
            br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding r9 = new br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding
            r3 = r9
            r4 = r8
            r3.<init>(r4, r5, r6, r7, r8)
            return r9
        L63:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        L77:
            int r0 = br.com.xpinc.acquisition.widgets.R.id.ColorUtils
            androidx.viewbinding.ViewBindings.findChildViewById(r9, r0)
            r9 = 0
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding");
    }

    public final ViewFlipper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 63;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ViewFlipper viewFlipper = this.FlutterError;
        int i5 = i2 + 55;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return viewFlipper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
