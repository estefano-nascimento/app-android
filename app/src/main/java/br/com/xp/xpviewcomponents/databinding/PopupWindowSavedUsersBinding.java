package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class PopupWindowSavedUsersBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CardView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        CardView cardViewFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            cardViewFlutterError = FlutterError();
            int i3 = 27 / 0;
        } else {
            cardViewFlutterError = FlutterError();
        }
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cardViewFlutterError;
    }

    private CardView FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        CardView cardView = this.IsEnabledMessage;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 21 / 0;
        }
        return cardView;
    }
}
