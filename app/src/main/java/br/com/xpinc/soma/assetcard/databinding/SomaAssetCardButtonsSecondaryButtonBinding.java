package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.soma.assetcard.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaAssetCardButtonsSecondaryButtonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final SomaButton ColorUtils;
    public final SomaButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaButton somaButtonFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return somaButtonFlutterError;
        }
        throw null;
    }

    private SomaAssetCardButtonsSecondaryButtonBinding(SomaButton somaButton, SomaButton somaButton2) {
        this.ColorUtils = somaButton;
        this.IsEnabledMessageCompanion = somaButton2;
    }

    public static SomaAssetCardButtonsSecondaryButtonBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        return FlutterError(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.FlutterError : R.layout.FlutterError, viewGroup, false));
    }

    private static SomaAssetCardButtonsSecondaryButtonBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SomaButton somaButton = (SomaButton) view;
        SomaAssetCardButtonsSecondaryButtonBinding somaAssetCardButtonsSecondaryButtonBinding = new SomaAssetCardButtonsSecondaryButtonBinding(somaButton, somaButton);
        int i4 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardButtonsSecondaryButtonBinding;
    }

    private SomaButton FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaButton somaButton = this.ColorUtils;
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return somaButton;
    }
}
