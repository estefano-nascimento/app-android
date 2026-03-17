package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyRadioItemBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout ColorUtils;
    public final SomaRadioButton ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private SurveyRadioItemBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaRadioButton somaRadioButton) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = somaRadioButton;
    }

    public static SurveyRadioItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SurveyRadioItemBinding surveyRadioItemBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup, false));
        int i4 = IsEnabledMessageCompanion + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return surveyRadioItemBindingColorUtils;
    }

    private static SurveyRadioItemBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCodec;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            i4 = R.id.IEngagementSignalsCallbackStub;
            SomaRadioButton somaRadioButton = (SomaRadioButton) ViewBindings.findChildViewById(view, i4);
            if (somaRadioButton != null) {
                SurveyRadioItemBinding surveyRadioItemBinding = new SurveyRadioItemBinding((ConstraintLayout) view, somaTextView, somaRadioButton);
                int i5 = IsEnabledMessageCompanion + 61;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return surveyRadioItemBinding;
                }
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
