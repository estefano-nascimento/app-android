package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewWatchlistOrdinationItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final FrameLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FrameLayout frameLayoutFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return frameLayoutFlutterError;
    }

    private FrameLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }
}
