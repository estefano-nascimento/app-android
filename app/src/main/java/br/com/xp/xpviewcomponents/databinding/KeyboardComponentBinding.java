package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class KeyboardComponentBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final RelativeLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return relativeLayoutIsEnabledMessageCompanion;
    }

    private RelativeLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        RelativeLayout relativeLayout = this.FlutterError;
        int i4 = i3 + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return relativeLayout;
        }
        obj.hashCode();
        throw null;
    }
}
