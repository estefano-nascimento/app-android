package br.com.xpinc.finance.activation.databinding;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentTheInvestorsDigitalAccountBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final MotionLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MotionLayout motionLayoutFlutterError = FlutterError();
        int i4 = ColorUtils + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return motionLayoutFlutterError;
    }

    private MotionLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        MotionLayout motionLayout = this.IsEnabledMessage;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return motionLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
