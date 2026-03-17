package br.com.xpinc.soma.riskgenius.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.riskgenius.R;
import br.com.xpinc.soma.riskgenius.SomaRiskGeniusProgress;

/* JADX INFO: loaded from: classes2.dex */
public final class SomaRiskGeniusChartBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final LinearLayout ColorUtils;
    public final SomaRiskGeniusProgress IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 109;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return linearLayoutIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private SomaRiskGeniusChartBinding(LinearLayout linearLayout, SomaRiskGeniusProgress somaRiskGeniusProgress, LinearLayout linearLayout2) {
        this.ColorUtils = linearLayout;
        this.IsEnabledMessage = somaRiskGeniusProgress;
        this.IsEnabledMessageCompanion = linearLayout2;
    }

    public static SomaRiskGeniusChartBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, true) : layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        return IsEnabledMessage(viewInflate);
    }

    private static SomaRiskGeniusChartBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.ToggleMessage;
            SomaRiskGeniusProgress somaRiskGeniusProgress = (SomaRiskGeniusProgress) ViewBindings.findChildViewById(view, i3);
            if (somaRiskGeniusProgress != null) {
                i3 = R.id.ToggleMessageCompanion;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i3);
                if (linearLayout != null) {
                    SomaRiskGeniusChartBinding somaRiskGeniusChartBinding = new SomaRiskGeniusChartBinding((LinearLayout) view, somaRiskGeniusProgress, linearLayout);
                    int i4 = ColorUtilsCompanion + 101;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        return somaRiskGeniusChartBinding;
                    }
                    obj.hashCode();
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        LinearLayout linearLayout = this.ColorUtils;
        int i4 = i3 + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayout;
    }
}
