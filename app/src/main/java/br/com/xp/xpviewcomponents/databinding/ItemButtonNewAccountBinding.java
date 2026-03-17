package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemButtonNewAccountBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final CardView ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CardView cardViewColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return cardViewColorUtils;
    }

    private CardView ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        CardView cardView = this.ColorUtilsCompanion;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return cardView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
