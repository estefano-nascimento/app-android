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
public final class FragmentInvestmentFlowPrivateCreditTermBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    public final TextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final TextView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = Messages_gKt + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutColorUtils;
    }

    private FragmentInvestmentFlowPrivateCreditTermBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, SomaButton somaButton) {
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = textView;
        this.IsEnabledMessage = textView2;
        this.IsEnabledMessageCompanion = somaButton;
    }

    public static FragmentInvestmentFlowPrivateCreditTermBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0;
            z = false;
        }
        return IsEnabledMessageCompanion(layoutInflater.inflate(i, viewGroup, z));
    }

    private static FragmentInvestmentFlowPrivateCreditTermBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.MediaBrowserCompatMediaBrowserImplApi23;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
        if (textView != null) {
            i4 = R.id.MediaBrowserCompatMediaBrowserImplBase;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
            if (textView2 != null) {
                i4 = R.id.MediaDescriptionCompatApi23Impl;
                SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
                if (somaButton != null) {
                    FragmentInvestmentFlowPrivateCreditTermBinding fragmentInvestmentFlowPrivateCreditTermBinding = new FragmentInvestmentFlowPrivateCreditTermBinding((ConstraintLayout) view, textView, textView2, somaButton);
                    int i5 = FlutterError + 117;
                    Messages_gKt = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 61 / 0;
                    }
                    return fragmentInvestmentFlowPrivateCreditTermBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }
}
