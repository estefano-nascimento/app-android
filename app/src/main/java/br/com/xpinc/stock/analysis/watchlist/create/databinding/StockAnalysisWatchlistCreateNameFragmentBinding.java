package br.com.xpinc.stock.analysis.watchlist.create.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.analysis.watchlist.create.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisWatchlistCreateNameFragmentBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final TextInputLayout ColorUtils;
    public final TextInputEditText ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final TextInputEditText IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 21;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private StockAnalysisWatchlistCreateNameFragmentBinding(ConstraintLayout constraintLayout, TextInputLayout textInputLayout, SomaTextView somaTextView, SomaTextView somaTextView2, TextInputEditText textInputEditText, TextInputEditText textInputEditText2) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.ColorUtils = textInputLayout;
        this.FlutterError = somaTextView;
        this.IsEnabledMessage = somaTextView2;
        this.ColorUtilsCompanion = textInputEditText;
        this.IsEnabledMessageCompanion = textInputEditText2;
    }

    public static StockAnalysisWatchlistCreateNameFragmentBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockAnalysisWatchlistCreateNameFragmentBinding stockAnalysisWatchlistCreateNameFragmentBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stockAnalysisWatchlistCreateNameFragmentBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static StockAnalysisWatchlistCreateNameFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 19;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.IsEnabledMessage;
            z = true;
        } else {
            i = R.layout.IsEnabledMessage;
            z = false;
        }
        return IsEnabledMessageCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    private static StockAnalysisWatchlistCreateNameFragmentBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApiCompanioncodec2;
        TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view, i2);
        if (textInputLayout != null) {
            int i3 = WakelockPlusApi + 87;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id._CREATION;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                i2 = R.id.ICustomTabsCallbackDefault;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView2 != null) {
                    int i5 = WakelockPlusApi + 17;
                    ToggleMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    i2 = R.id.ICustomTabsService;
                    TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, i2);
                    if (textInputEditText != null) {
                        int i7 = ToggleMessageCompanion + 67;
                        WakelockPlusApi = i7 % 128;
                        if (i7 % 2 == 0) {
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                        i2 = R.id.ICustomTabsCallback_Parcel;
                        TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(view, i2);
                        if (textInputEditText2 != null) {
                            StockAnalysisWatchlistCreateNameFragmentBinding stockAnalysisWatchlistCreateNameFragmentBinding = new StockAnalysisWatchlistCreateNameFragmentBinding((ConstraintLayout) view, textInputLayout, somaTextView, somaTextView2, textInputEditText, textInputEditText2);
                            int i8 = WakelockPlusApi + 35;
                            ToggleMessageCompanion = i8 % 128;
                            int i9 = i8 % 2;
                            return stockAnalysisWatchlistCreateNameFragmentBinding;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i4 = i3 + 39;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
        return constraintLayout;
    }
}
