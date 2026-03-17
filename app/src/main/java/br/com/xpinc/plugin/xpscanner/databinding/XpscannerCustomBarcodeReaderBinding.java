package br.com.xpinc.plugin.xpscanner.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import com.journeyapps.barcodescanner.BarcodeView;
import com.journeyapps.barcodescanner.ViewfinderView;

/* JADX INFO: loaded from: classes2.dex */
public final class XpscannerCustomBarcodeReaderBinding implements ViewBinding {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCodec;
    public final ImageButton ColorUtils;
    public final ImageButton ColorUtilsCompanion;
    public final Guideline FlutterError;
    public final Button IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    public final ViewfinderView Messages_gKt;
    public final ConstraintLayout ToggleMessage;
    public final BarcodeView ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    public final Guideline WakelockPlusApiCompanion;
    private final View WakelockPlusApiCompanioncodec2;

    private XpscannerCustomBarcodeReaderBinding(View view, LinearLayout linearLayout, ImageButton imageButton, ImageButton imageButton2, Button button, Guideline guideline, Guideline guideline2, TextView textView, ConstraintLayout constraintLayout, BarcodeView barcodeView, ViewfinderView viewfinderView) {
        this.WakelockPlusApiCompanioncodec2 = view;
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtils = imageButton;
        this.ColorUtilsCompanion = imageButton2;
        this.IsEnabledMessage = button;
        this.FlutterError = guideline;
        this.WakelockPlusApiCompanion = guideline2;
        this.WakelockPlusApi = textView;
        this.ToggleMessage = constraintLayout;
        this.ToggleMessageCompanion = barcodeView;
        this.Messages_gKt = viewfinderView;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0094 A[PHI: r2
      0x0094: PHI (r2v10 androidx.constraintlayout.widget.ConstraintLayout) = (r2v9 androidx.constraintlayout.widget.ConstraintLayout), (r2v14 androidx.constraintlayout.widget.ConstraintLayout) binds: [B:26:0x0092, B:23:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.plugin.xpscanner.databinding.XpscannerCustomBarcodeReaderBinding ColorUtils(android.view.View r15) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpscanner.databinding.XpscannerCustomBarcodeReaderBinding.ColorUtils(android.view.View):br.com.xpinc.plugin.xpscanner.databinding.XpscannerCustomBarcodeReaderBinding");
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 123;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        View view = this.WakelockPlusApiCompanioncodec2;
        int i4 = i2 + 89;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return view;
    }
}
