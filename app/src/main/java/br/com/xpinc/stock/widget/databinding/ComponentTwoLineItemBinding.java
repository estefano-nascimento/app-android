package br.com.xpinc.stock.widget.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public final class ComponentTwoLineItemBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i3 = FlutterError + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 69 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private ConstraintLayout FlutterError() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            constraintLayout = this.IsEnabledMessage;
            int i4 = 66 / 0;
        } else {
            constraintLayout = this.IsEnabledMessage;
        }
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
