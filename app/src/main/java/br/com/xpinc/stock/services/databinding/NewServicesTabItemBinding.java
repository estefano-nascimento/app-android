package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.cards.SomaCardRecommendation;

/* JADX INFO: loaded from: classes8.dex */
public final class NewServicesTabItemBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final SomaCardRecommendation ColorUtilsCompanion;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return linearLayoutIsEnabledMessageCompanion;
    }

    private NewServicesTabItemBinding(LinearLayout linearLayout, SomaCardRecommendation somaCardRecommendation) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = somaCardRecommendation;
    }

    public static NewServicesTabItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabItemBinding newServicesTabItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = FlutterError + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return newServicesTabItemBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static NewServicesTabItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.FlutterError;
        SomaCardRecommendation somaCardRecommendation = (SomaCardRecommendation) ViewBindings.findChildViewById(view, i4);
        if (somaCardRecommendation != null) {
            NewServicesTabItemBinding newServicesTabItemBinding = new NewServicesTabItemBinding((LinearLayout) view, somaCardRecommendation);
            int i5 = ColorUtils + 11;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return newServicesTabItemBinding;
            }
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
        return linearLayout;
    }
}
