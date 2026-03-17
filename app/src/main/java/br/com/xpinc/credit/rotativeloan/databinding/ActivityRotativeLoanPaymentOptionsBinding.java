package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.cards.SomaCardAccountMD;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toggles.SomaEyeToggle;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRotativeLoanPaymentOptionsBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final SomaCardAccountMD ColorUtils;
    public final CreditNetworkCommonErrorViewBinding ColorUtilsCompanion;
    public final SomaProgressView FlutterError;
    public final SomaEyeToggle IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;
    public final SomaToolbar Messages_gKt;
    private final ConstraintLayout ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ActivityRotativeLoanPaymentOptionsBinding(ConstraintLayout constraintLayout, SomaCardAccountMD somaCardAccountMD, CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding, SomaEyeToggle somaEyeToggle, RecyclerView recyclerView, SomaProgressView somaProgressView, SomaTextView somaTextView, ConstraintLayout constraintLayout2, SomaToolbar somaToolbar) {
        this.ToggleMessage = constraintLayout;
        this.ColorUtils = somaCardAccountMD;
        this.ColorUtilsCompanion = creditNetworkCommonErrorViewBinding;
        this.IsEnabledMessage = somaEyeToggle;
        this.IsEnabledMessageCompanion = recyclerView;
        this.FlutterError = somaProgressView;
        this.ToggleMessageCompanion = somaTextView;
        this.WakelockPlusApiCompanion = constraintLayout2;
        this.Messages_gKt = somaToolbar;
    }

    public static ActivityRotativeLoanPaymentOptionsBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return activityRotativeLoanPaymentOptionsBindingColorUtils;
        }
        throw null;
    }

    private static ActivityRotativeLoanPaymentOptionsBinding ColorUtils(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.WakelockPlusApiCompanion;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanion;
            z = false;
        }
        return IsEnabledMessage(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    private static ActivityRotativeLoanPaymentOptionsBinding IsEnabledMessage(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsCallback;
        SomaCardAccountMD somaCardAccountMD = (SomaCardAccountMD) ViewBindings.findChildViewById(view, i2);
        if (somaCardAccountMD != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.ICustomTabsService_Parcel))) != null) {
            int i3 = WakelockPlusApi + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBindingIsEnabledMessage = CreditNetworkCommonErrorViewBinding.IsEnabledMessage(viewFindChildViewById);
            i2 = R.id.ICustomTabsServiceStub;
            SomaEyeToggle somaEyeToggle = (SomaEyeToggle) ViewBindings.findChildViewById(view, i2);
            if (somaEyeToggle != null) {
                i2 = R.id.AudioAttributesImplApi21Parcelizer;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                if (recyclerView != null) {
                    i2 = R.id.AudioAttributesCompatParcelizer;
                    SomaProgressView somaProgressView = (SomaProgressView) ViewBindings.findChildViewById(view, i2);
                    if (somaProgressView != null) {
                        i2 = R.id.write;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView != null) {
                            i2 = R.id.MediaBrowserCompatMediaBrowserImplApi213;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                            if (constraintLayout != null) {
                                i2 = R.id.MediaBrowserCompatMediaBrowserImplBase3;
                                SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                                if (somaToolbar != null) {
                                    ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding = new ActivityRotativeLoanPaymentOptionsBinding((ConstraintLayout) view, somaCardAccountMD, creditNetworkCommonErrorViewBindingIsEnabledMessage, somaEyeToggle, recyclerView, somaProgressView, somaTextView, constraintLayout, somaToolbar);
                                    int i5 = WakelockPlusApi + 17;
                                    WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
                                    int i6 = i5 % 2;
                                    return activityRotativeLoanPaymentOptionsBinding;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
        return constraintLayout;
    }
}
