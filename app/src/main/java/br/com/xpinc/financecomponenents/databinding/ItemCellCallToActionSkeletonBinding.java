package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class ItemCellCallToActionSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        throw null;
    }
}
