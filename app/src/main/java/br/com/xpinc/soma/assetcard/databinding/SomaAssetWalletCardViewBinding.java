package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardSimpleHeaderView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaAssetWalletCardViewBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final SomaTextView ColorUtils;
    public final SomaAssetCardBodyView ColorUtilsCompanion;
    public final SomaAssetCardButtonsView FlutterError;
    public final SomaAssetCardSimpleHeaderView IsEnabledMessage;
    private final View IsEnabledMessageCompanion;

    private SomaAssetWalletCardViewBinding(View view, SomaAssetCardBodyView somaAssetCardBodyView, SomaAssetCardButtonsView somaAssetCardButtonsView, SomaTextView somaTextView, SomaAssetCardSimpleHeaderView somaAssetCardSimpleHeaderView) {
        this.IsEnabledMessageCompanion = view;
        this.ColorUtilsCompanion = somaAssetCardBodyView;
        this.FlutterError = somaAssetCardButtonsView;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaAssetCardSimpleHeaderView;
    }

    public static SomaAssetWalletCardViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup);
            SomaAssetWalletCardViewBinding somaAssetWalletCardViewBindingIsEnabledMessage = IsEnabledMessage(viewGroup);
            int i3 = 55 / 0;
            return somaAssetWalletCardViewBindingIsEnabledMessage;
        }
        layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup);
        return IsEnabledMessage(viewGroup);
    }

    private static SomaAssetWalletCardViewBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id._CREATION;
        SomaAssetCardBodyView somaAssetCardBodyView = (SomaAssetCardBodyView) ViewBindings.findChildViewById(view, i2);
        if (somaAssetCardBodyView != null) {
            i2 = R.id.ICustomTabsCallbackDefault;
            SomaAssetCardButtonsView somaAssetCardButtonsView = (SomaAssetCardButtonsView) ViewBindings.findChildViewById(view, i2);
            if (somaAssetCardButtonsView != null) {
                i2 = R.id.ICustomTabsCallbackStub;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    int i3 = WakelockPlusApi + 103;
                    ToggleMessage = i3 % 128;
                    int i4 = i3 % 2;
                    i2 = R.id.ICustomTabsService;
                    SomaAssetCardSimpleHeaderView somaAssetCardSimpleHeaderView = (SomaAssetCardSimpleHeaderView) ViewBindings.findChildViewById(view, i2);
                    if (somaAssetCardSimpleHeaderView != null) {
                        SomaAssetWalletCardViewBinding somaAssetWalletCardViewBinding = new SomaAssetWalletCardViewBinding(view, somaAssetCardBodyView, somaAssetCardButtonsView, somaTextView, somaAssetCardSimpleHeaderView);
                        int i5 = WakelockPlusApi + 97;
                        ToggleMessage = i5 % 128;
                        if (i5 % 2 == 0) {
                            int i6 = 72 / 0;
                        }
                        return somaAssetWalletCardViewBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 117;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        View view = this.IsEnabledMessageCompanion;
        int i5 = i2 + 27;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }
}
