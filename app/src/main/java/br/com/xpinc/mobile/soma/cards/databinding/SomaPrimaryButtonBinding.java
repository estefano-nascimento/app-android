package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.cards.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaPrimaryButtonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final SomaButton FlutterError;
    public final SomaButton IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaButton somaButtonColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return somaButtonColorUtilsCompanion;
        }
        throw null;
    }

    private SomaPrimaryButtonBinding(SomaButton somaButton, SomaButton somaButton2) {
        this.FlutterError = somaButton;
        this.IsEnabledMessage = somaButton2;
    }

    public static SomaPrimaryButtonBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaPrimaryButtonBinding somaPrimaryButtonBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        int i5 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 30 / 0;
        }
        return somaPrimaryButtonBindingIsEnabledMessageCompanion;
    }

    private static SomaPrimaryButtonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) null, false));
    }

    private static SomaPrimaryButtonBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SomaButton somaButton = (SomaButton) view;
        SomaPrimaryButtonBinding somaPrimaryButtonBinding = new SomaPrimaryButtonBinding(somaButton, somaButton);
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return somaPrimaryButtonBinding;
    }

    private SomaButton ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaButton somaButton = this.FlutterError;
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return somaButton;
    }
}
