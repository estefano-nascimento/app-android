package br.com.xpinc.finance.financecomponents.bottomsheet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.finance.financecomponents.bottomsheet.R;
import br.com.xpinc.finance.financecomponents.components.group.FinanceConstraintRadioGroupView;
import br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class BottomSheetSelectAccountBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final SomaRadioButton ColorUtils;
    public final FinanceRadioListTileView ColorUtilsCompanion;
    public final SomaLoadingButton FlutterError;
    public final FinanceRadioListTileView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final FinanceConstraintRadioGroupView ToggleMessage;
    private final LinearLayout ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaRadioButton WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
        return linearLayoutColorUtilsCompanion;
    }

    private BottomSheetSelectAccountBinding(LinearLayout linearLayout, FinanceRadioListTileView financeRadioListTileView, FinanceRadioListTileView financeRadioListTileView2, SomaRadioButton somaRadioButton, ImageView imageView, SomaLoadingButton somaLoadingButton, FinanceConstraintRadioGroupView financeConstraintRadioGroupView, SomaRadioButton somaRadioButton2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ToggleMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = financeRadioListTileView;
        this.IsEnabledMessage = financeRadioListTileView2;
        this.ColorUtils = somaRadioButton;
        this.IsEnabledMessageCompanion = imageView;
        this.FlutterError = somaLoadingButton;
        this.ToggleMessage = financeConstraintRadioGroupView;
        this.WakelockPlusApiCompanion = somaRadioButton2;
        this.Messages_gKt = somaTextView;
        this.WakelockPlusApi = somaTextView2;
    }

    public static BottomSheetSelectAccountBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetSelectAccountBinding bottomSheetSelectAccountBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = WakelockPlusApiCompanioncodec2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetSelectAccountBindingColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView) = 
      (r2v2 br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView)
      (r2v11 br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView)
     binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding ColorUtilsCompanion(android.view.View r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView r2 = (br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView) r2
            r3 = 22
            int r3 = r3 / 0
            if (r2 == 0) goto Lae
            goto L27
        L1d:
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView r2 = (br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView) r2
            if (r2 == 0) goto Lae
        L27:
            r5 = r2
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r6 = r2
            br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView r6 = (br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView) r6
            if (r6 == 0) goto Lae
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r7 = r2
            com.xpinc.soma.toggles.SomaRadioButton r7 = (com.xpinc.soma.toggles.SomaRadioButton) r7
            if (r7 == 0) goto Lae
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r8 = r2
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            if (r8 == 0) goto Lae
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r9 = r2
            com.xpinc.soma.buttons.SomaLoadingButton r9 = (com.xpinc.soma.buttons.SomaLoadingButton) r9
            if (r9 == 0) goto Lae
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto La2
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.Messages_gKt
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r10 = r3
            br.com.xpinc.finance.financecomponents.components.group.FinanceConstraintRadioGroupView r10 = (br.com.xpinc.finance.financecomponents.components.group.FinanceConstraintRadioGroupView) r10
            if (r10 == 0) goto Lae
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r11 = r3
            com.xpinc.soma.toggles.SomaRadioButton r11 = (com.xpinc.soma.toggles.SomaRadioButton) r11
            if (r11 == 0) goto Lae
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r12 = r3
            com.xpinc.soma.typography.SomaTextView r12 = (com.xpinc.soma.typography.SomaTextView) r12
            if (r12 == 0) goto Lae
            int r1 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.WakelockPlusApiCompanionExternalSyntheticLambda0
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r13 = r3
            com.xpinc.soma.typography.SomaTextView r13 = (com.xpinc.soma.typography.SomaTextView) r13
            if (r13 == 0) goto Lae
            br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding r1 = new br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding
            r4 = r14
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            int r14 = br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r14 = r14 + 9
            int r3 = r14 % 128
            br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding.WakelockPlusApiCompanioncodec2 = r3
            int r14 = r14 % r0
            if (r14 == 0) goto La1
            return r1
        La1:
            throw r2
        La2:
            int r0 = br.com.xpinc.finance.financecomponents.bottomsheet.R.id.Messages_gKt
            android.view.View r14 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r0)
            br.com.xpinc.finance.financecomponents.components.group.FinanceConstraintRadioGroupView r14 = (br.com.xpinc.finance.financecomponents.components.group.FinanceConstraintRadioGroupView) r14
            r2.hashCode()
            throw r2
        Lae:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding");
    }

    public final LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessageCompanion;
        }
        throw null;
    }
}
