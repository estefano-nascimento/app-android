package br.com.xpinc.stock.home.serviceswidget.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.serviceswidget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ServicesWidgetErrorBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    private final CardView IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CardView cardViewIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
        return cardViewIsEnabledMessage;
    }

    private ServicesWidgetErrorBinding(CardView cardView, CardView cardView2, ImageView imageView, SomaTextView somaTextView) {
        this.IsEnabledMessage = cardView;
        this.IsEnabledMessageCompanion = cardView2;
        this.ColorUtils = imageView;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static ServicesWidgetErrorBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        CardView cardView = (CardView) view;
        int i2 = R.id.IsEnabledMessage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = FlutterError + 43;
            WakelockPlusApiCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                i2 = R.id.ToggleMessageCompanion;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    ServicesWidgetErrorBinding servicesWidgetErrorBinding = new ServicesWidgetErrorBinding(cardView, cardView, imageView, somaTextView);
                    int i4 = FlutterError + 85;
                    WakelockPlusApiCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        return servicesWidgetErrorBinding;
                    }
                    obj.hashCode();
                    throw null;
                }
            } else {
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private CardView IsEnabledMessage() {
        CardView cardView;
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 == 0) {
            cardView = this.IsEnabledMessage;
            int i4 = 43 / 0;
        } else {
            cardView = this.IsEnabledMessage;
        }
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return cardView;
    }
}
