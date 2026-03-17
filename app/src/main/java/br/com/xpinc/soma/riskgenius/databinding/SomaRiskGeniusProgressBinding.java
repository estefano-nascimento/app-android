package br.com.xpinc.soma.riskgenius.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.riskgenius.R;
import br.com.xpinc.soma.riskgenius.SomaProgressRisk;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaRiskGeniusProgressBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final ImageView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaProgressRisk FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 40 / 0;
        } else {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private SomaRiskGeniusProgressBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, SomaProgressRisk somaProgressRisk, ImageView imageView3) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = imageView2;
        this.FlutterError = somaProgressRisk;
        this.IsEnabledMessageCompanion = imageView3;
    }

    public static SomaRiskGeniusProgressBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessageCompanion = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, true) : layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaRiskGeniusProgressBinding somaRiskGeniusProgressBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i3 = WakelockPlusApi + 21;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return somaRiskGeniusProgressBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static SomaRiskGeniusProgressBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessageCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = WakelockPlusApi + 17;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                i2 = R.id.FlutterError;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView2 != null) {
                    i2 = R.id.IsEnabledMessage;
                    SomaProgressRisk somaProgressRisk = (SomaProgressRisk) ViewBindings.findChildViewById(view, i2);
                    if (somaProgressRisk != null) {
                        int i4 = ToggleMessageCompanion + 125;
                        WakelockPlusApi = i4 % 128;
                        int i5 = i4 % 2;
                        i2 = R.id.ColorUtils;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                        if (imageView3 != null) {
                            return new SomaRiskGeniusProgressBinding((ConstraintLayout) view, imageView, imageView2, somaProgressRisk, imageView3);
                        }
                    }
                }
            } else {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 85;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            constraintLayout = this.IsEnabledMessage;
            int i4 = 25 / 0;
        } else {
            constraintLayout = this.IsEnabledMessage;
        }
        int i5 = i2 + 117;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
