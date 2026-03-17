package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.cards.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaSecondaryButtonBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final SomaButton ColorUtilsCompanion;
    public final SomaButton FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaButton somaButtonIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 93 / 0;
        }
        return somaButtonIsEnabledMessageCompanion;
    }

    private SomaSecondaryButtonBinding(SomaButton somaButton, SomaButton somaButton2) {
        this.ColorUtilsCompanion = somaButton;
        this.FlutterError = somaButton2;
    }

    public static SomaSecondaryButtonBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(layoutInflater);
        }
        IsEnabledMessageCompanion(layoutInflater);
        throw null;
    }

    private static SomaSecondaryButtonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaSecondaryButtonBinding somaSecondaryButtonBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.FlutterError, (ViewGroup) null, false));
        int i4 = ColorUtils + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaSecondaryButtonBindingFlutterError;
    }

    private static SomaSecondaryButtonBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SomaButton somaButton = (SomaButton) view;
        SomaSecondaryButtonBinding somaSecondaryButtonBinding = new SomaSecondaryButtonBinding(somaButton, somaButton);
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return somaSecondaryButtonBinding;
    }

    private SomaButton IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        SomaButton somaButton = this.ColorUtilsCompanion;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return somaButton;
    }
}
