package br.com.xpinc.stock.home.quickaccess.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.quickaccess.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickAccessErrorBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    public final ImageView ColorUtils;
    public final SomaTextView FlutterError;
    private final CardView IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        CardView cardViewIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            cardViewIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 94 / 0;
        } else {
            cardViewIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ToggleMessage + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return cardViewIsEnabledMessageCompanion;
        }
        throw null;
    }

    private QuickAccessErrorBinding(CardView cardView, CardView cardView2, ImageView imageView, SomaTextView somaTextView) {
        this.IsEnabledMessage = cardView;
        this.IsEnabledMessageCompanion = cardView2;
        this.ColorUtils = imageView;
        this.FlutterError = somaTextView;
    }

    public static QuickAccessErrorBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CardView cardView = (CardView) view;
        int i4 = R.id.ColorUtilsCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            int i5 = ColorUtilsCompanion + 3;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.WakelockPlusApiCompanion;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                QuickAccessErrorBinding quickAccessErrorBinding = new QuickAccessErrorBinding(cardView, cardView, imageView, somaTextView);
                int i7 = ColorUtilsCompanion + 17;
                ToggleMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    return quickAccessErrorBinding;
                }
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private CardView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
