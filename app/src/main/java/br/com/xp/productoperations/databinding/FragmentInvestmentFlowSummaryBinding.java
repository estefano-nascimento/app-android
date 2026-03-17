package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.OrderHeader;
import br.com.xp.components.XPNotify;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentInvestmentFlowSummaryBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final OrderHeader ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final FragmentContainerView FlutterError;
    public final SomaDialog IsEnabledMessage;
    public final FragmentContainerView IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final SomaButton ToggleMessage;
    public final XPNotify ToggleMessageCompanion;
    public final SomaDialog WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCodec;
    public final View WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private FragmentInvestmentFlowSummaryBinding(ConstraintLayout constraintLayout, SomaDialog somaDialog, LinearLayout linearLayout, OrderHeader orderHeader, FragmentContainerView fragmentContainerView, FragmentContainerView fragmentContainerView2, TextView textView, View view, SomaDialog somaDialog2, SomaButton somaButton, XPNotify xPNotify) {
        this.WakelockPlusApiCodec = constraintLayout;
        this.IsEnabledMessage = somaDialog;
        this.ColorUtilsCompanion = linearLayout;
        this.ColorUtils = orderHeader;
        this.FlutterError = fragmentContainerView;
        this.IsEnabledMessageCompanion = fragmentContainerView2;
        this.Messages_gKt = textView;
        this.WakelockPlusApiCompanion = view;
        this.WakelockPlusApi = somaDialog2;
        this.ToggleMessage = somaButton;
        this.ToggleMessageCompanion = xPNotify;
    }

    public static FragmentInvestmentFlowSummaryBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentFlowSummaryBinding fragmentInvestmentFlowSummaryBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.CoroutineDebuggingKt, viewGroup, false));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return fragmentInvestmentFlowSummaryBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b A[PHI: r2
      0x003b: PHI (r2v5 android.widget.LinearLayout) = (r2v4 android.widget.LinearLayout), (r2v15 android.widget.LinearLayout) binds: [B:10:0x0039, B:7:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf A[PHI: r0
      0x00bf: PHI (r0v6 com.xpinc.soma.buttons.SomaButton) = (r0v5 com.xpinc.soma.buttons.SomaButton), (r0v10 com.xpinc.soma.buttons.SomaButton) binds: [B:33:0x00bd, B:30:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.productoperations.databinding.FragmentInvestmentFlowSummaryBinding ColorUtils(android.view.View r15) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.databinding.FragmentInvestmentFlowSummaryBinding.ColorUtils(android.view.View):br.com.xp.productoperations.databinding.FragmentInvestmentFlowSummaryBinding");
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCodec;
        int i5 = i3 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
