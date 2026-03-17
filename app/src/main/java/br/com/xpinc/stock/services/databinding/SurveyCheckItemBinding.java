package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyCheckItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final SomaTextView ColorUtils;
    public final SomaCheckBox IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private SurveyCheckItemBinding(ConstraintLayout constraintLayout, SomaCheckBox somaCheckBox, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = somaCheckBox;
        this.ColorUtils = somaTextView;
    }

    public static SurveyCheckItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SurveyCheckItemBinding surveyCheckItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup, false));
        int i4 = ColorUtilsCompanion + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
        return surveyCheckItemBindingFlutterError;
    }

    private static SurveyCheckItemBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.Messages_gKt;
            SomaCheckBox somaCheckBox = (SomaCheckBox) ViewBindings.findChildViewById(view, i3);
            if (somaCheckBox != null) {
                int i4 = ColorUtilsCompanion + 25;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    i3 = R.id.WakelockPlusApiCodec;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                    if (somaTextView != null) {
                        return new SurveyCheckItemBinding((ConstraintLayout) view, somaCheckBox, somaTextView);
                    }
                } else {
                    obj.hashCode();
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return constraintLayout;
    }
}
