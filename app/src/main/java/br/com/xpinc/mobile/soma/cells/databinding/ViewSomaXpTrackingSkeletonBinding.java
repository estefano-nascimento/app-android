package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpTrackingSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final LinearLayoutCompat FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayoutCompat linearLayoutCompatColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutCompatColorUtilsCompanion;
    }

    private LinearLayoutCompat ColorUtilsCompanion() {
        LinearLayoutCompat linearLayoutCompat;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            linearLayoutCompat = this.FlutterError;
            int i4 = 67 / 0;
        } else {
            linearLayoutCompat = this.FlutterError;
        }
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return linearLayoutCompat;
    }
}
