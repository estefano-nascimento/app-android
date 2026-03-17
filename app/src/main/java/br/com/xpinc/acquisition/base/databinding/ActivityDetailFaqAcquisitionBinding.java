package br.com.xpinc.acquisition.base.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class ActivityDetailFaqAcquisitionBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
