package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ActivityTemporaryInfoNegotiationsBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
