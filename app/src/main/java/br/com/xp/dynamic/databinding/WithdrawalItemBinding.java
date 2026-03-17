package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPButton;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WithdrawalItemBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    public final TextView ArtificialStackFrames;
    public final TextView ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final XPButton IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final TextView ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = WakelockPlusApiCodec + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private WithdrawalItemBinding(ConstraintLayout constraintLayout, XPButton xPButton, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        this.IsEnabledMessage = xPButton;
        this.ColorUtilsCompanion = textView;
        this.ColorUtils = textView2;
        this.IsEnabledMessageCompanion = textView3;
        this.FlutterError = textView4;
        this.WakelockPlusApi = textView5;
        this.Messages_gKt = textView6;
        this.ToggleMessage = textView7;
        this.ToggleMessageCompanion = textView8;
        this.WakelockPlusApiCompanion = textView9;
        this.ArtificialStackFrames = textView10;
    }

    public static WithdrawalItemBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(layoutInflater);
        }
        IsEnabledMessageCompanion(layoutInflater);
        throw null;
    }

    private static WithdrawalItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WithdrawalItemBinding withdrawalItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.MediaBrowserCompatMediaBrowserImplApi217, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return withdrawalItemBindingFlutterError;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0053 A[PHI: r3
      0x0053: PHI (r3v7 android.widget.TextView) = (r3v6 android.widget.TextView), (r3v16 android.widget.TextView) binds: [B:51:0x0051, B:48:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.WithdrawalItemBinding FlutterError(android.view.View r17) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.WithdrawalItemBinding.FlutterError(android.view.View):br.com.xp.dynamic.databinding.WithdrawalItemBinding");
    }

    public final ConstraintLayout FlutterError() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.WakelockPlusApiCompanioncodec2;
            int i4 = 85 / 0;
        } else {
            constraintLayout = this.WakelockPlusApiCompanioncodec2;
        }
        int i5 = i2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
