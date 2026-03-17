package br.com.xpinc.mobile.soma.cards.databinding;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaXpCardStockLabelValueSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 1;
    public static int ColorUtilsCompanion;
    private static int FlutterError;
    public static int IsEnabledMessageCompanion;
    private final LinearLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutColorUtilsCompanion;
    }

    public static int FlutterError() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 7219765;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboardHidden;
        ColorUtilsCompanion = i3;
        return i3;
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessage;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
