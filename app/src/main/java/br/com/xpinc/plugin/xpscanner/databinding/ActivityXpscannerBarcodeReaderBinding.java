package br.com.xpinc.plugin.xpscanner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.plugin.xpscanner.R;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityXpscannerBarcodeReaderBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final DecoratedBarcodeView ColorUtils;
    private final RelativeLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutFlutterError = FlutterError();
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayoutFlutterError;
    }

    private ActivityXpscannerBarcodeReaderBinding(RelativeLayout relativeLayout, DecoratedBarcodeView decoratedBarcodeView) {
        this.IsEnabledMessage = relativeLayout;
        this.ColorUtils = decoratedBarcodeView;
    }

    public static ActivityXpscannerBarcodeReaderBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ActivityXpscannerBarcodeReaderBinding activityXpscannerBarcodeReaderBindingColorUtils = ColorUtils(layoutInflater);
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        int i5 = FlutterError + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return activityXpscannerBarcodeReaderBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ActivityXpscannerBarcodeReaderBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessage(layoutInflater.inflate(R.layout.FlutterError, (ViewGroup) null, false));
    }

    private static ActivityXpscannerBarcodeReaderBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtils;
        DecoratedBarcodeView decoratedBarcodeView = (DecoratedBarcodeView) ViewBindings.findChildViewById(view, i4);
        if (decoratedBarcodeView != null) {
            ActivityXpscannerBarcodeReaderBinding activityXpscannerBarcodeReaderBinding = new ActivityXpscannerBarcodeReaderBinding((RelativeLayout) view, decoratedBarcodeView);
            int i5 = FlutterError + 115;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return activityXpscannerBarcodeReaderBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final RelativeLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        RelativeLayout relativeLayout = this.IsEnabledMessage;
        int i4 = i2 + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return relativeLayout;
        }
        throw null;
    }
}
