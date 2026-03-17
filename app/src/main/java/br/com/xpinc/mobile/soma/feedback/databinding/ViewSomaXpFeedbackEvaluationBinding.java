package br.com.xpinc.mobile.soma.feedback.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.feedback.R;
import br.com.xpinc.mobile.soma.feedback.SomaXpFeedbackRadioOptionView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpFeedbackEvaluationBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final LinearLayout ColorUtils;
    public final SomaXpFeedbackRadioOptionView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaXpFeedbackRadioOptionView IsEnabledMessageCompanion;
    private final LinearLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        LinearLayout linearLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 72 / 0;
        } else {
            linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ToggleMessage + 97;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return linearLayoutIsEnabledMessageCompanion;
    }

    private ViewSomaXpFeedbackEvaluationBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaTextView somaTextView, SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView, SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView2, LinearLayout linearLayout3) {
        this.WakelockPlusApi = linearLayout;
        this.ColorUtils = linearLayout2;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = somaXpFeedbackRadioOptionView;
        this.ColorUtilsCompanion = somaXpFeedbackRadioOptionView2;
        this.FlutterError = linearLayout3;
    }

    public static ViewSomaXpFeedbackEvaluationBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ColorUtils;
            z = true;
        } else {
            i = R.layout.ColorUtils;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        ViewSomaXpFeedbackEvaluationBinding viewSomaXpFeedbackEvaluationBindingColorUtils = ColorUtils(viewInflate);
        int i4 = WakelockPlusApiCompanion + 99;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewSomaXpFeedbackEvaluationBindingColorUtils;
        }
        throw null;
    }

    private static ViewSomaXpFeedbackEvaluationBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessage;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            int i3 = WakelockPlusApiCompanion + 57;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.FlutterError;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                i2 = R.id.ColorUtilsCompanion;
                SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView = (SomaXpFeedbackRadioOptionView) ViewBindings.findChildViewById(view, i2);
                if (somaXpFeedbackRadioOptionView != null) {
                    int i5 = WakelockPlusApiCompanion + 97;
                    ToggleMessage = i5 % 128;
                    int i6 = i5 % 2;
                    i2 = R.id.ToggleMessageCompanion;
                    SomaXpFeedbackRadioOptionView somaXpFeedbackRadioOptionView2 = (SomaXpFeedbackRadioOptionView) ViewBindings.findChildViewById(view, i2);
                    if (somaXpFeedbackRadioOptionView2 != null) {
                        LinearLayout linearLayout2 = (LinearLayout) view;
                        return new ViewSomaXpFeedbackEvaluationBinding(linearLayout2, linearLayout, somaTextView, somaXpFeedbackRadioOptionView, somaXpFeedbackRadioOptionView2, linearLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 25;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.WakelockPlusApi;
        int i5 = i2 + 109;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
        return linearLayout;
    }
}
