package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class CardProductAssetItemBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final RelativeLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return relativeLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private RelativeLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        RelativeLayout relativeLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}
