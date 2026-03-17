package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.feedback.SomaFeedback;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanDeactivationReasonErrorViewBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ConstraintLayout ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final SomaFeedback IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutFlutterError = FlutterError();
            int i3 = 70 / 0;
        } else {
            constraintLayoutFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessage + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private RotativeLoanDeactivationReasonErrorViewBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaFeedback somaFeedback) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = somaButton;
        this.IsEnabledMessageCompanion = somaFeedback;
    }

    public static RotativeLoanDeactivationReasonErrorViewBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.FlutterError;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
        if (somaButton != null) {
            i4 = R.id.ITrustedWebActivityCallbackDefault;
            SomaFeedback somaFeedback = (SomaFeedback) ViewBindings.findChildViewById(view, i4);
            if (somaFeedback != null) {
                RotativeLoanDeactivationReasonErrorViewBinding rotativeLoanDeactivationReasonErrorViewBinding = new RotativeLoanDeactivationReasonErrorViewBinding((ConstraintLayout) view, somaButton, somaFeedback);
                int i5 = IsEnabledMessage + 121;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return rotativeLoanDeactivationReasonErrorViewBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        int i3 = 2 / 0;
        return this.ColorUtils;
    }
}
