package br.com.xpinc.stock.home.investment.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.investment.R;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentWatchlistSelectionItemBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final SomaRadioButton ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            constraintLayoutFlutterError = FlutterError();
            int i3 = 82 / 0;
        } else {
            constraintLayoutFlutterError = FlutterError();
        }
        int i4 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InvestmentWatchlistSelectionItemBinding(ConstraintLayout constraintLayout, SomaRadioButton somaRadioButton, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ToggleMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = somaRadioButton;
        this.IsEnabledMessage = constraintLayout2;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
    }

    public static InvestmentWatchlistSelectionItemBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(layoutInflater);
            obj.hashCode();
            throw null;
        }
        InvestmentWatchlistSelectionItemBinding investmentWatchlistSelectionItemBindingColorUtils = ColorUtils(layoutInflater);
        int i3 = WakelockPlusApiCompanion + 93;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return investmentWatchlistSelectionItemBindingColorUtils;
        }
        throw null;
    }

    private static InvestmentWatchlistSelectionItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        return ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.FlutterError : R.layout.FlutterError, (ViewGroup) null, false));
    }

    private static InvestmentWatchlistSelectionItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.ColorUtils;
            SomaRadioButton somaRadioButton = (SomaRadioButton) ViewBindings.findChildViewById(view, i3);
            if (somaRadioButton != null) {
                i3 = R.id.IsEnabledMessage;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i3);
                if (constraintLayout != null) {
                    i3 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
                    if (appCompatImageView != null) {
                        i3 = R.id._CREATION;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                        if (somaTextView != null) {
                            int i4 = WakelockPlusApi + 121;
                            WakelockPlusApiCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            i3 = R.id._BOUNDARY;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                            if (somaTextView2 != null) {
                                return new InvestmentWatchlistSelectionItemBinding((ConstraintLayout) view, somaRadioButton, constraintLayout, appCompatImageView, somaTextView, somaTextView2);
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return constraintLayout;
    }
}
