package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemCustomerUnclicableBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final CardView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CardView cardViewFlutterError = FlutterError();
        int i4 = ColorUtils + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return cardViewFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CardView FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        CardView cardView = this.IsEnabledMessage;
        int i5 = i2 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return cardView;
        }
        throw null;
    }
}
