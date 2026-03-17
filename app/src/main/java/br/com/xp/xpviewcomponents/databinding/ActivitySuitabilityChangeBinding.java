package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivitySuitabilityChangeBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final RelativeLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return relativeLayoutIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RelativeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RelativeLayout relativeLayout = this.IsEnabledMessage;
        int i4 = i2 + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayout;
    }
}
