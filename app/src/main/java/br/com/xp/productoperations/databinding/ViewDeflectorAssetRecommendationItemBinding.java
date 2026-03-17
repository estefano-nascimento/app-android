package br.com.xp.productoperations.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.productoperations.R;
import com.xpinc.soma.cards.SomaCardSuggestion;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewDeflectorAssetRecommendationItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final SomaCardSuggestion ColorUtils;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutFlutterError;
    }

    private ViewDeflectorAssetRecommendationItemBinding(ConstraintLayout constraintLayout, SomaCardSuggestion somaCardSuggestion) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = somaCardSuggestion;
    }

    public static ViewDeflectorAssetRecommendationItemBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.ColorUtils;
            SomaCardSuggestion somaCardSuggestion = (SomaCardSuggestion) ViewBindings.findChildViewById(view, i3);
            if (somaCardSuggestion != null) {
                ViewDeflectorAssetRecommendationItemBinding viewDeflectorAssetRecommendationItemBinding = new ViewDeflectorAssetRecommendationItemBinding((ConstraintLayout) view, somaCardSuggestion);
                int i4 = FlutterError + 37;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 53 / 0;
                }
                return viewDeflectorAssetRecommendationItemBinding;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
