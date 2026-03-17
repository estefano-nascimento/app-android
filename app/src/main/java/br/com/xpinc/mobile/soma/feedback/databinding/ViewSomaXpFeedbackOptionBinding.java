package br.com.xpinc.mobile.soma.feedback.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.feedback.R;
import com.airbnb.lottie.LottieAnimationView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpFeedbackOptionBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final LottieAnimationView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutFlutterError;
    }

    private ViewSomaXpFeedbackOptionBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, LottieAnimationView lottieAnimationView) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = somaTextView;
        this.IsEnabledMessage = lottieAnimationView;
    }

    public static ViewSomaXpFeedbackOptionBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpFeedbackOptionBinding viewSomaXpFeedbackOptionBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = ColorUtilsCompanion + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return viewSomaXpFeedbackOptionBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewSomaXpFeedbackOptionBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessageCompanion;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
        if (somaTextView != null) {
            int i3 = ColorUtils + 91;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i2 = R.id.ColorUtils;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i2);
            if (lottieAnimationView != null) {
                ViewSomaXpFeedbackOptionBinding viewSomaXpFeedbackOptionBinding = new ViewSomaXpFeedbackOptionBinding((ConstraintLayout) view, somaTextView, lottieAnimationView);
                int i4 = ColorUtils + 3;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return viewSomaXpFeedbackOptionBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return constraintLayout;
    }
}
