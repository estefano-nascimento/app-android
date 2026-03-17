package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class ItemCellToolbarSkeletonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ConstraintLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        return constraintLayout;
    }
}
