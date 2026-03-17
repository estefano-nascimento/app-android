package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.cards.SomaCardProduct;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationLandingPageCarouselCardItemBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final SomaCardProduct ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutFlutterError;
        }
        throw null;
    }

    private RotativeLoanActivationLandingPageCarouselCardItemBinding(ConstraintLayout constraintLayout, SomaCardProduct somaCardProduct) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = somaCardProduct;
    }

    public static RotativeLoanActivationLandingPageCarouselCardItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        RotativeLoanActivationLandingPageCarouselCardItemBinding rotativeLoanActivationLandingPageCarouselCardItemBindingColorUtils = ColorUtils(i2 % 2 == 0 ? layoutInflater.inflate(R.layout.WakelockPlusApiCodec, viewGroup, true) : layoutInflater.inflate(R.layout.WakelockPlusApiCodec, viewGroup, false));
        int i3 = IsEnabledMessage + 53;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 24 / 0;
        }
        return rotativeLoanActivationLandingPageCarouselCardItemBindingColorUtils;
    }

    private static RotativeLoanActivationLandingPageCarouselCardItemBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCompanioncodec2;
        SomaCardProduct somaCardProduct = (SomaCardProduct) ViewBindings.findChildViewById(view, i4);
        if (somaCardProduct != null) {
            RotativeLoanActivationLandingPageCarouselCardItemBinding rotativeLoanActivationLandingPageCarouselCardItemBinding = new RotativeLoanActivationLandingPageCarouselCardItemBinding((ConstraintLayout) view, somaCardProduct);
            int i5 = IsEnabledMessage + 75;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return rotativeLoanActivationLandingPageCarouselCardItemBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
