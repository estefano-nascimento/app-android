package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ProgressStateXpBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return constraintLayout;
    }
}
