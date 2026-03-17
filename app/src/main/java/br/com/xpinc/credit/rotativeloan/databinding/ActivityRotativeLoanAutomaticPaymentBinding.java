package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toggles.SomaSwitch;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRotativeLoanAutomaticPaymentBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    public final SomaToolbar ArtificialStackFrames;
    public final CreditNetworkCommonErrorViewBinding ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    public final SomaProgressView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final NestedScrollView Messages_gKt;
    public final View ToggleMessage;
    public final SomaCell ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    public final SomaSwitch WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ActivityRotativeLoanAutomaticPaymentBinding(ConstraintLayout constraintLayout, View view, CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding, RecyclerView recyclerView, SomaTextView somaTextView, SomaProgressView somaProgressView, SomaTextView somaTextView2, SomaTextView somaTextView3, NestedScrollView nestedScrollView, View view2, SomaCell somaCell, SomaSwitch somaSwitch, SomaToolbar somaToolbar) {
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtils = creditNetworkCommonErrorViewBinding;
        this.FlutterError = recyclerView;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = somaProgressView;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.WakelockPlusApi = somaTextView3;
        this.Messages_gKt = nestedScrollView;
        this.ToggleMessage = view2;
        this.ToggleMessageCompanion = somaCell;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaSwitch;
        this.ArtificialStackFrames = somaToolbar;
    }

    public static ActivityRotativeLoanAutomaticPaymentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return activityRotativeLoanAutomaticPaymentBindingIsEnabledMessage;
    }

    private static ActivityRotativeLoanAutomaticPaymentBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.IsEnabledMessageCompanion;
            z = true;
        } else {
            i = R.layout.IsEnabledMessageCompanion;
            z = false;
        }
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return activityRotativeLoanAutomaticPaymentBindingIsEnabledMessage;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0072 A[PHI: r3
      0x0072: PHI (r3v9 com.xpinc.soma.typography.SomaTextView) = (r3v8 com.xpinc.soma.typography.SomaTextView), (r3v22 com.xpinc.soma.typography.SomaTextView) binds: [B:20:0x0070, B:17:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e A[PHI: r3
      0x009e: PHI (r3v13 android.view.View) = (r3v12 android.view.View), (r3v20 android.view.View) binds: [B:29:0x009c, B:26:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanAutomaticPaymentBinding IsEnabledMessage(android.view.View r17) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanAutomaticPaymentBinding.IsEnabledMessage(android.view.View):br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanAutomaticPaymentBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 35;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 == 0) {
            constraintLayout = this.WakelockPlusApiCompanioncodec2;
            int i4 = 18 / 0;
        } else {
            constraintLayout = this.WakelockPlusApiCompanioncodec2;
        }
        int i5 = i3 + 45;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
