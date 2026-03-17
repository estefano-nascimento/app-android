package br.com.xpinc.treasury.databinding;

import android.os.Process;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.treasury.R;

/* JADX INFO: loaded from: classes4.dex */
public final class TreasuryConfirmationFragmentContentBinding implements ViewBinding {
    public static int FlutterError = 0;
    public static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final ConstraintLayout ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanion + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private TreasuryConfirmationFragmentContentBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessageCompanion = linearLayout2;
    }

    public static TreasuryConfirmationFragmentContentBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessage;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i4);
        if (linearLayout != null) {
            i4 = R.id.WakelockPlusApiCompanioncodec2;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i4);
            if (linearLayout2 != null) {
                TreasuryConfirmationFragmentContentBinding treasuryConfirmationFragmentContentBinding = new TreasuryConfirmationFragmentContentBinding((ConstraintLayout) view, linearLayout, linearLayout2);
                int i5 = Messages_gKt + 125;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                return treasuryConfirmationFragmentContentBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public static int IsEnabledMessageCompanion() {
        int i = FlutterError;
        int i2 = i % 8781074;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int iMyUid = Process.myUid();
        IsEnabledMessage = iMyUid;
        return iMyUid;
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
