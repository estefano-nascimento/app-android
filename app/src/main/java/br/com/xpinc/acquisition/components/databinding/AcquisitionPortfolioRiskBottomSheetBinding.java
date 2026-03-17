package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionPortfolioRiskBottomSheetBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final PortfolioRiskBottomSheetView ColorUtils;
    private final PortfolioRiskBottomSheetView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetViewIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return portfolioRiskBottomSheetViewIsEnabledMessage;
    }

    private AcquisitionPortfolioRiskBottomSheetBinding(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, PortfolioRiskBottomSheetView portfolioRiskBottomSheetView2) {
        this.IsEnabledMessage = portfolioRiskBottomSheetView;
        this.ColorUtils = portfolioRiskBottomSheetView2;
    }

    public static AcquisitionPortfolioRiskBottomSheetBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        AcquisitionPortfolioRiskBottomSheetBinding acquisitionPortfolioRiskBottomSheetBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionPortfolioRiskBottomSheetBindingIsEnabledMessage;
    }

    private static AcquisitionPortfolioRiskBottomSheetBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) view;
        AcquisitionPortfolioRiskBottomSheetBinding acquisitionPortfolioRiskBottomSheetBinding = new AcquisitionPortfolioRiskBottomSheetBinding(portfolioRiskBottomSheetView, portfolioRiskBottomSheetView);
        int i3 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionPortfolioRiskBottomSheetBinding;
    }

    private PortfolioRiskBottomSheetView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = this.IsEnabledMessage;
        int i4 = i3 + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return portfolioRiskBottomSheetView;
    }
}
