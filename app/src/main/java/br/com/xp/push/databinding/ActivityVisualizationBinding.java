package br.com.xp.push.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityVisualizationBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ConstraintLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 41 / 0;
        } else {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = FlutterError + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
