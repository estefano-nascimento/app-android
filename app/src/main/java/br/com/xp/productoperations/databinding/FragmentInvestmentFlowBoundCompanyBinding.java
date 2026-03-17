package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentInvestmentFlowBoundCompanyBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaButton ColorUtils;
    public final RadioButton ColorUtilsCompanion;
    public final TextView FlutterError;
    public final RadioButton IsEnabledMessage;
    public final RadioGroup IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;
    public final TextView WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        return constraintLayoutIsEnabledMessage;
    }

    private FragmentInvestmentFlowBoundCompanyBinding(ConstraintLayout constraintLayout, SomaButton somaButton, RadioButton radioButton, RadioButton radioButton2, RadioGroup radioGroup, TextView textView, TextView textView2) {
        this.Messages_gKt = constraintLayout;
        this.ColorUtils = somaButton;
        this.IsEnabledMessage = radioButton;
        this.ColorUtilsCompanion = radioButton2;
        this.IsEnabledMessageCompanion = radioGroup;
        this.FlutterError = textView;
        this.WakelockPlusApi = textView2;
    }

    public static FragmentInvestmentFlowBoundCompanyBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.Messages_gKt;
            z = true;
        } else {
            i = R.layout.Messages_gKt;
            z = false;
        }
        return IsEnabledMessage(layoutInflater.inflate(i, viewGroup, z));
    }

    private static FragmentInvestmentFlowBoundCompanyBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            i2 = R.id.AudioAttributesImplApi26Parcelizer;
            RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i2);
            if (radioButton != null) {
                int i3 = WakelockPlusApiCompanion + 77;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.AudioAttributesImplApi21Parcelizer;
                RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i2);
                if (radioButton2 != null) {
                    int i5 = WakelockPlusApiCompanion + 103;
                    ToggleMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    i2 = R.id.IconCompatParcelizer;
                    RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(view, i2);
                    if (radioGroup != null) {
                        i2 = R.id.MediaBrowserCompatMediaBrowserImplBase5;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView != null) {
                            i2 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView2 != null) {
                                return new FragmentInvestmentFlowBoundCompanyBinding((ConstraintLayout) view, somaButton, radioButton, radioButton2, radioGroup, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 27;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.Messages_gKt;
        int i5 = i2 + 79;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return constraintLayout;
    }
}
