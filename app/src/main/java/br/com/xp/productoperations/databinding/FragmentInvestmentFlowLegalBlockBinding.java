package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentInvestmentFlowLegalBlockBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final SomaButton FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutFlutterError = FlutterError();
            int i3 = 21 / 0;
        } else {
            constraintLayoutFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private FragmentInvestmentFlowLegalBlockBinding(ConstraintLayout constraintLayout, SomaButton somaButton, TextView textView) {
        this.ColorUtils = constraintLayout;
        this.FlutterError = somaButton;
        this.ColorUtilsCompanion = textView;
    }

    public static FragmentInvestmentFlowLegalBlockBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.WakelockPlusApiCompanioncodec2;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanioncodec2;
            z = false;
        }
        FragmentInvestmentFlowLegalBlockBinding fragmentInvestmentFlowLegalBlockBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(i, viewGroup, z));
        int i4 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentInvestmentFlowLegalBlockBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static FragmentInvestmentFlowLegalBlockBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.Messages_gKt;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
        if (somaButton != null) {
            i4 = R.id.MediaBrowserCompatMediaBrowserImplBase5;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
            if (textView != null) {
                FragmentInvestmentFlowLegalBlockBinding fragmentInvestmentFlowLegalBlockBinding = new FragmentInvestmentFlowLegalBlockBinding((ConstraintLayout) view, somaButton, textView);
                int i5 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return fragmentInvestmentFlowLegalBlockBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
