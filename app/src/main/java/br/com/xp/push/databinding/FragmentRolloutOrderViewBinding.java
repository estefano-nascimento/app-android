package br.com.xp.push.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.push.R;
import br.com.xp.xpviewcomponents.databinding.ContainerWalletErrorWhiteBinding;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentRolloutOrderViewBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final SomaButton ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final Group FlutterError;
    public final ContainerWalletErrorWhiteBinding IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final TextView ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCodec;
    public final RecyclerView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessage;
        }
        throw null;
    }

    private FragmentRolloutOrderViewBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, LinearLayout linearLayout, ContainerWalletErrorWhiteBinding containerWalletErrorWhiteBinding, Group group, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.WakelockPlusApiCodec = constraintLayout;
        this.ColorUtils = somaButton;
        this.IsEnabledMessageCompanion = somaButton2;
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessage = containerWalletErrorWhiteBinding;
        this.FlutterError = group;
        this.WakelockPlusApiCompanion = recyclerView;
        this.ToggleMessageCompanion = textView;
        this.Messages_gKt = textView2;
        this.WakelockPlusApi = textView3;
        this.ToggleMessage = textView4;
    }

    public static FragmentRolloutOrderViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FragmentRolloutOrderViewBinding fragmentRolloutOrderViewBindingFlutterError = FlutterError(layoutInflater);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return fragmentRolloutOrderViewBindingFlutterError;
    }

    private static FragmentRolloutOrderViewBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        FragmentRolloutOrderViewBinding fragmentRolloutOrderViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.ICustomTabsCallbackDefault : R.layout.ICustomTabsCallbackDefault, (ViewGroup) null, false));
        int i3 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return fragmentRolloutOrderViewBindingColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b A[PHI: r2
      0x003b: PHI (r2v5 com.xpinc.soma.buttons.SomaButton) = (r2v4 com.xpinc.soma.buttons.SomaButton), (r2v19 com.xpinc.soma.buttons.SomaButton) binds: [B:10:0x0039, B:7:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.push.databinding.FragmentRolloutOrderViewBinding ColorUtilsCompanion(android.view.View r15) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.databinding.FragmentRolloutOrderViewBinding.ColorUtilsCompanion(android.view.View):br.com.xp.push.databinding.FragmentRolloutOrderViewBinding");
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCodec;
        int i5 = i3 + 35;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
