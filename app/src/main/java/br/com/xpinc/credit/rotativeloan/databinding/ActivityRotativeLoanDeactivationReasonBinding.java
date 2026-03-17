package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRotativeLoanDeactivationReasonBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final SomaTextView ArtificialStackFrames;
    public final RotativeLoanDeactivationReasonErrorViewBinding ColorUtils;
    public final CreditNetworkCommonErrorViewBinding ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final NestedScrollView IsEnabledMessage;
    public final SomaProgressView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final RadioGroup ToggleMessage;
    public final SomaEditText ToggleMessageCompanion;
    public final SomaInputLayout WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCodec;
    public final SomaTextView WakelockPlusApiCompanion;
    public final SomaToolbar WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 27 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private ActivityRotativeLoanDeactivationReasonBinding(ConstraintLayout constraintLayout, SomaButton somaButton, RotativeLoanDeactivationReasonErrorViewBinding rotativeLoanDeactivationReasonErrorViewBinding, CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding, NestedScrollView nestedScrollView, SomaProgressView somaProgressView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaEditText somaEditText, RadioGroup radioGroup, SomaInputLayout somaInputLayout, SomaTextView somaTextView3, SomaToolbar somaToolbar) {
        this.WakelockPlusApiCodec = constraintLayout;
        this.FlutterError = somaButton;
        this.ColorUtils = rotativeLoanDeactivationReasonErrorViewBinding;
        this.ColorUtilsCompanion = creditNetworkCommonErrorViewBinding;
        this.IsEnabledMessage = nestedScrollView;
        this.IsEnabledMessageCompanion = somaProgressView;
        this.WakelockPlusApiCompanion = somaTextView;
        this.Messages_gKt = somaTextView2;
        this.ToggleMessageCompanion = somaEditText;
        this.ToggleMessage = radioGroup;
        this.WakelockPlusApi = somaInputLayout;
        this.ArtificialStackFrames = somaTextView3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaToolbar;
    }

    public static ActivityRotativeLoanDeactivationReasonBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(layoutInflater);
        }
        FlutterError(layoutInflater);
        throw null;
    }

    private static ActivityRotativeLoanDeactivationReasonBinding FlutterError(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ToggleMessage;
            z = true;
        } else {
            i = R.layout.ToggleMessage;
            z = false;
        }
        return IsEnabledMessage(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007d A[PHI: r3
      0x007d: PHI (r3v11 com.xpinc.soma.typography.SomaTextView) = (r3v10 com.xpinc.soma.typography.SomaTextView), (r3v18 com.xpinc.soma.typography.SomaTextView) binds: [B:20:0x0087, B:17:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4 A[PHI: r1
      0x00c4: PHI (r1v4 com.xpinc.soma.textfield.SomaInputLayout) = (r1v3 com.xpinc.soma.textfield.SomaInputLayout), (r1v9 com.xpinc.soma.textfield.SomaInputLayout) binds: [B:32:0x00c2, B:29:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanDeactivationReasonBinding IsEnabledMessage(android.view.View r18) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanDeactivationReasonBinding.IsEnabledMessage(android.view.View):br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanDeactivationReasonBinding");
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCodec;
        int i5 = i3 + 87;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
