package br.com.xp.main.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityLinkupN1Binding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i5 = i2 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
