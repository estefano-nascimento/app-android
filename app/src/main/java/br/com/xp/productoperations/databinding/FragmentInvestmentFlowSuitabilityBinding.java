package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentInvestmentFlowSuitabilityBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final CheckBox ColorUtils;
    public final CheckBox ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    private final RelativeLayout ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        RelativeLayout relativeLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            relativeLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 71 / 0;
        } else {
            relativeLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayoutIsEnabledMessage;
    }

    private FragmentInvestmentFlowSuitabilityBinding(RelativeLayout relativeLayout, ConstraintLayout constraintLayout, SomaButton somaButton, CheckBox checkBox, CheckBox checkBox2, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.ToggleMessage = relativeLayout;
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = somaButton;
        this.ColorUtilsCompanion = checkBox;
        this.ColorUtils = checkBox2;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.WakelockPlusApiCompanion = textView;
        this.WakelockPlusApi = textView2;
        this.ToggleMessageCompanion = textView3;
        this.Messages_gKt = textView4;
    }

    public static FragmentInvestmentFlowSuitabilityBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentFlowSuitabilityBinding fragmentInvestmentFlowSuitabilityBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ICustomTabsCallback, viewGroup, false));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentInvestmentFlowSuitabilityBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 androidx.constraintlayout.widget.ConstraintLayout) = (r2v2 androidx.constraintlayout.widget.ConstraintLayout), (r2v16 androidx.constraintlayout.widget.ConstraintLayout) binds: [B:41:0x0025, B:38:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.productoperations.databinding.FragmentInvestmentFlowSuitabilityBinding IsEnabledMessage(android.view.View r14) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.databinding.FragmentInvestmentFlowSuitabilityBinding.IsEnabledMessage(android.view.View):br.com.xp.productoperations.databinding.FragmentInvestmentFlowSuitabilityBinding");
    }

    public final RelativeLayout IsEnabledMessage() {
        RelativeLayout relativeLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 != 0) {
            relativeLayout = this.ToggleMessage;
            int i4 = 93 / 0;
        } else {
            relativeLayout = this.ToggleMessage;
        }
        int i5 = i3 + 81;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}
