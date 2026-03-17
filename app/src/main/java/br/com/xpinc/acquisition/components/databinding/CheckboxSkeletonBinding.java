package br.com.xpinc.acquisition.components.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class CheckboxSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
