package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.soma.assetcard.SomaAssetWalletCardView;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsHomeItemBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout ColorUtils;
    public final SomaAssetWalletCardView ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private RotativeLoanContractsHomeItemBinding(ConstraintLayout constraintLayout, SomaAssetWalletCardView somaAssetWalletCardView) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = somaAssetWalletCardView;
    }

    public static RotativeLoanContractsHomeItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsHomeItemBinding rotativeLoanContractsHomeItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ICustomTabsServiceDefault, viewGroup, false));
        int i4 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanContractsHomeItemBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RotativeLoanContractsHomeItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ICustomTabsCallback_Parcel;
        SomaAssetWalletCardView somaAssetWalletCardView = (SomaAssetWalletCardView) ViewBindings.findChildViewById(view, i4);
        if (somaAssetWalletCardView != null) {
            RotativeLoanContractsHomeItemBinding rotativeLoanContractsHomeItemBinding = new RotativeLoanContractsHomeItemBinding((ConstraintLayout) view, somaAssetWalletCardView);
            int i5 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return rotativeLoanContractsHomeItemBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
