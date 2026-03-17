package br.com.xpinc.soma.riskgenius.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.riskgenius.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class SomaRiskGeniusChartSubtitleItemBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private SomaRiskGeniusChartSubtitleItemBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, ImageView imageView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.IsEnabledMessage = somaTextView3;
        this.FlutterError = imageView;
    }

    public static SomaRiskGeniusChartSubtitleItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaRiskGeniusChartSubtitleItemBinding somaRiskGeniusChartSubtitleItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = ToggleMessageCompanion + 25;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return somaRiskGeniusChartSubtitleItemBindingIsEnabledMessageCompanion;
    }

    private static SomaRiskGeniusChartSubtitleItemBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApi;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            int i5 = ToggleMessageCompanion + 83;
            WakelockPlusApi = i5 % 128;
            Object obj = null;
            if (i5 % 2 == 0) {
                throw null;
            }
            i4 = R.id.WakelockPlusApiCompanion;
            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView2 != null) {
                i4 = R.id.Messages_gKt;
                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView3 != null) {
                    int i6 = WakelockPlusApi + 49;
                    ToggleMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    i4 = R.id.ITrustedWebActivityService_Parcel;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
                    if (imageView != null) {
                        SomaRiskGeniusChartSubtitleItemBinding somaRiskGeniusChartSubtitleItemBinding = new SomaRiskGeniusChartSubtitleItemBinding((ConstraintLayout) view, somaTextView, somaTextView2, somaTextView3, imageView);
                        int i8 = WakelockPlusApi + 111;
                        ToggleMessageCompanion = i8 % 128;
                        if (i8 % 2 == 0) {
                            return somaRiskGeniusChartSubtitleItemBinding;
                        }
                        obj.hashCode();
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 71;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 9 / 0;
        }
        return constraintLayout;
    }
}
