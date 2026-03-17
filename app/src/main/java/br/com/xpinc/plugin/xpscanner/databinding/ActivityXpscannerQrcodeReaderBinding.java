package br.com.xpinc.plugin.xpscanner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.plugin.xpscanner.R;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityXpscannerQrcodeReaderBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final RelativeLayout ColorUtils;
    public final DecoratedBarcodeView ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return relativeLayoutFlutterError;
        }
        throw null;
    }

    private ActivityXpscannerQrcodeReaderBinding(RelativeLayout relativeLayout, DecoratedBarcodeView decoratedBarcodeView) {
        this.ColorUtils = relativeLayout;
        this.ColorUtilsCompanion = decoratedBarcodeView;
    }

    public static ActivityXpscannerQrcodeReaderBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(layoutInflater);
            throw null;
        }
        ActivityXpscannerQrcodeReaderBinding activityXpscannerQrcodeReaderBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i3 = IsEnabledMessageCompanion + 59;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return activityXpscannerQrcodeReaderBindingIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private static ActivityXpscannerQrcodeReaderBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityXpscannerQrcodeReaderBinding activityXpscannerQrcodeReaderBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false));
        int i4 = FlutterError + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return activityXpscannerQrcodeReaderBindingColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        if ((r4 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r1 = new br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding((android.widget.RelativeLayout) r4, r2);
        r4 = br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding.FlutterError + 65;
        br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding.IsEnabledMessageCompanion = r4 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding ColorUtilsCompanion(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding.IsEnabledMessageCompanion
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.plugin.xpscanner.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.journeyapps.barcodescanner.DecoratedBarcodeView r2 = (com.journeyapps.barcodescanner.DecoratedBarcodeView) r2
            r3 = 11
            int r3 = r3 / 0
            if (r2 == 0) goto L3c
            goto L27
        L1d:
            int r1 = br.com.xpinc.plugin.xpscanner.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.journeyapps.barcodescanner.DecoratedBarcodeView r2 = (com.journeyapps.barcodescanner.DecoratedBarcodeView) r2
            if (r2 == 0) goto L3c
        L27:
            br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding r1 = new br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4
            r1.<init>(r4, r2)
            int r4 = br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding.FlutterError
            int r4 = r4 + 65
            int r2 = r4 % 128
            br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding.IsEnabledMessageCompanion = r2
            int r4 = r4 % r0
            if (r4 != 0) goto L3a
            return r1
        L3a:
            r4 = 0
            throw r4
        L3c:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding");
    }

    public final RelativeLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        RelativeLayout relativeLayout = this.ColorUtils;
        int i4 = i3 + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return relativeLayout;
        }
        obj.hashCode();
        throw null;
    }
}
