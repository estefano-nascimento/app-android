package br.com.xpinc.finance.activation.databinding;

import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentPixBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final MotionLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MotionLayout motionLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return motionLayoutIsEnabledMessageCompanion;
    }

    private MotionLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
