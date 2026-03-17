package br.com.xpinc.acquisition.widgets.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.github.barteksc.pdfviewer.PDFView;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfViewerDataBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final PDFView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private PdfViewerDataBinding(ConstraintLayout constraintLayout, PDFView pDFView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = pDFView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004b, code lost:
    
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r1 = new br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding((androidx.constraintlayout.widget.ConstraintLayout) r4, r2);
        r4 = br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding.IsEnabledMessage + 77;
        br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding.FlutterError = r4 % 128;
        r4 = r4 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding ColorUtilsCompanion(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding.IsEnabledMessage
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding.FlutterError = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.acquisition.widgets.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.github.barteksc.pdfviewer.PDFView r2 = (com.github.barteksc.pdfviewer.PDFView) r2
            r3 = 41
            int r3 = r3 / 0
            if (r2 == 0) goto L38
            goto L27
        L1d:
            int r1 = br.com.xpinc.acquisition.widgets.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.github.barteksc.pdfviewer.PDFView r2 = (com.github.barteksc.pdfviewer.PDFView) r2
            if (r2 == 0) goto L38
        L27:
            br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding r1 = new br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1.<init>(r4, r2)
            int r4 = br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding.IsEnabledMessage
            int r4 = r4 + 77
            int r2 = r4 % 128
            br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding.FlutterError = r2
            int r4 = r4 % r0
            return r1
        L38:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding");
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
