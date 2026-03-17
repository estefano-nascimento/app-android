package br.com.xpinc.credit.network.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.network.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.feedback.SomaFeedback;

/* JADX INFO: loaded from: classes3.dex */
public final class CreditNetworkCommonErrorViewBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final SomaFeedback ColorUtilsCompanion;
    public final SomaButton IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private CreditNetworkCommonErrorViewBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaFeedback somaFeedback) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = somaButton;
        this.ColorUtilsCompanion = somaFeedback;
    }

    public static CreditNetworkCommonErrorViewBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = R.id.ColorUtils;
            SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i3);
            if (somaButton != null) {
                int i4 = FlutterError + 1;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    i3 = R.id.IsEnabledMessage;
                    SomaFeedback somaFeedback = (SomaFeedback) ViewBindings.findChildViewById(view, i3);
                    if (somaFeedback != null) {
                        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = new CreditNetworkCommonErrorViewBinding((ConstraintLayout) view, somaButton, somaFeedback);
                        int i5 = ColorUtils + 89;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        return creditNetworkCommonErrorViewBinding;
                    }
                } else {
                    obj.hashCode();
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
