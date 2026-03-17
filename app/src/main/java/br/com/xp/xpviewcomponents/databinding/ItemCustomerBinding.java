package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemCustomerBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CardView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CardView cardViewColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return cardViewColorUtilsCompanion;
    }

    private CardView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        CardView cardView = this.IsEnabledMessage;
        int i4 = i2 + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cardView;
    }
}
