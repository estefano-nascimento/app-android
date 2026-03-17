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
import com.xpinc.soma.feedback.SomaFeedback;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsHomePagerFragmentBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final RotativeLoanContractsHomeSkeletonBinding ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final CreditNetworkCommonErrorViewBinding FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaFeedback IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 33;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private RotativeLoanContractsHomePagerFragmentBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, SomaFeedback somaFeedback, CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding, ConstraintLayout constraintLayout2, RotativeLoanContractsHomeSkeletonBinding rotativeLoanContractsHomeSkeletonBinding) {
        this.Messages_gKt = constraintLayout;
        this.ColorUtilsCompanion = recyclerView;
        this.IsEnabledMessageCompanion = somaFeedback;
        this.FlutterError = creditNetworkCommonErrorViewBinding;
        this.IsEnabledMessage = constraintLayout2;
        this.ColorUtils = rotativeLoanContractsHomeSkeletonBinding;
    }

    public static RotativeLoanContractsHomePagerFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsHomePagerFragmentBinding rotativeLoanContractsHomePagerFragmentBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ICustomTabsCallbackStubProxy, viewGroup, false));
        int i4 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 90 / 0;
        }
        return rotativeLoanContractsHomePagerFragmentBindingColorUtils;
    }

    private static RotativeLoanContractsHomePagerFragmentBinding ColorUtils(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsService;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
        if (recyclerView != null) {
            int i3 = WakelockPlusApi + 7;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i2 = R.id.ICustomTabsServiceStubProxy;
            SomaFeedback somaFeedback = (SomaFeedback) ViewBindings.findChildViewById(view, i2);
            if (somaFeedback != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.ICustomTabsService_Parcel))) != null) {
                int i4 = WakelockPlusApi + 99;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBindingIsEnabledMessage = CreditNetworkCommonErrorViewBinding.IsEnabledMessage(viewFindChildViewById);
                i2 = R.id.ITrustedWebActivityCallback_Parcel;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                if (constraintLayout != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i2 = R.id.MediaBrowserCompatItemReceiver))) != null) {
                    return new RotativeLoanContractsHomePagerFragmentBinding((ConstraintLayout) view, recyclerView, somaFeedback, creditNetworkCommonErrorViewBindingIsEnabledMessage, constraintLayout, RotativeLoanContractsHomeSkeletonBinding.IsEnabledMessageCompanion(viewFindChildViewById2));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 105;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            constraintLayout = this.Messages_gKt;
            int i4 = 84 / 0;
        } else {
            constraintLayout = this.Messages_gKt;
        }
        int i5 = i2 + 25;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
