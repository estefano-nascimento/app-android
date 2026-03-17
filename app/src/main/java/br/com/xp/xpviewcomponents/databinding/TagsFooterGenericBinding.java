package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class TagsFooterGenericBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final RelativeLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return relativeLayoutIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RelativeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        RelativeLayout relativeLayout = this.ColorUtils;
        int i4 = i2 + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayout;
    }
}
