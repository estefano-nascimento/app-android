package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class CardStatusExpandableBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final CardView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        CardView cardViewFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return cardViewFlutterError;
    }

    private CardView FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CardView cardView = this.IsEnabledMessage;
        int i4 = i2 + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cardView;
    }
}
