package br.com.xpinc.stock.services.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class SideBySideTextBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final LinearLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutColorUtilsCompanion;
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
