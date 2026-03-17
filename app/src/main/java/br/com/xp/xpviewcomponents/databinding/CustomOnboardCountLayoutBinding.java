package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class CustomOnboardCountLayoutBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final LinearLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return linearLayoutIsEnabledMessage;
        }
        throw null;
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
