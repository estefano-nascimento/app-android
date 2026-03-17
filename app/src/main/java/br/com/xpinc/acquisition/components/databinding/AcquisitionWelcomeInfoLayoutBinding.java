package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.feedback.SomaFeedback;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionWelcomeInfoLayoutBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final SomaFeedback ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private AcquisitionWelcomeInfoLayoutBinding(ConstraintLayout constraintLayout, SomaFeedback somaFeedback) {
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = somaFeedback;
    }

    public static AcquisitionWelcomeInfoLayoutBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false);
        viewGroup.addView(viewInflate);
        AcquisitionWelcomeInfoLayoutBinding acquisitionWelcomeInfoLayoutBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = FlutterError + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionWelcomeInfoLayoutBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static AcquisitionWelcomeInfoLayoutBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.ColorUtils;
            SomaFeedback somaFeedback = (SomaFeedback) ViewBindings.findChildViewById(view, i3);
            if (somaFeedback != null) {
                AcquisitionWelcomeInfoLayoutBinding acquisitionWelcomeInfoLayoutBinding = new AcquisitionWelcomeInfoLayoutBinding((ConstraintLayout) view, somaFeedback);
                int i4 = FlutterError + 35;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return acquisitionWelcomeInfoLayoutBinding;
                }
                obj.hashCode();
                throw null;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i4 = i3 + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
