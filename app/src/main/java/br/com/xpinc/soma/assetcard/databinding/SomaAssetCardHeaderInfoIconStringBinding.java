package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.soma.assetcard.R;
import com.xpinc.soma.typography.SomaBadgeRisk;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaAssetCardHeaderInfoIconStringBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final SomaBadgeRisk FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaBadgeRisk somaBadgeRiskColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaBadgeRiskColorUtilsCompanion;
    }

    private SomaAssetCardHeaderInfoIconStringBinding(SomaBadgeRisk somaBadgeRisk) {
        this.FlutterError = somaBadgeRisk;
    }

    public static SomaAssetCardHeaderInfoIconStringBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ColorUtils;
            z = true;
        } else {
            i = R.layout.ColorUtils;
            z = false;
        }
        SomaAssetCardHeaderInfoIconStringBinding somaAssetCardHeaderInfoIconStringBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(i, viewGroup, z));
        int i4 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardHeaderInfoIconStringBindingIsEnabledMessage;
    }

    private static SomaAssetCardHeaderInfoIconStringBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        SomaAssetCardHeaderInfoIconStringBinding somaAssetCardHeaderInfoIconStringBinding = new SomaAssetCardHeaderInfoIconStringBinding((SomaBadgeRisk) view);
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return somaAssetCardHeaderInfoIconStringBinding;
        }
        throw null;
    }

    public final SomaBadgeRisk ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaBadgeRisk somaBadgeRisk = this.FlutterError;
        int i5 = i2 + 45;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return somaBadgeRisk;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
