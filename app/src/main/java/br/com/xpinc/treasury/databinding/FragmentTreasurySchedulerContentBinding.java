package br.com.xpinc.treasury.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.treasury.R;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTreasurySchedulerContentBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final LinearLayout IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ColorUtils + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private FragmentTreasurySchedulerContentBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = linearLayout;
        this.IsEnabledMessageCompanion = linearLayout2;
    }

    public static FragmentTreasurySchedulerContentBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessage;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i4);
        if (linearLayout != null) {
            int i5 = FlutterError + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.WakelockPlusApiCompanioncodec2;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i4);
            if (linearLayout2 != null) {
                FragmentTreasurySchedulerContentBinding fragmentTreasurySchedulerContentBinding = new FragmentTreasurySchedulerContentBinding((ConstraintLayout) view, linearLayout, linearLayout2);
                int i7 = ColorUtils + 115;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return fragmentTreasurySchedulerContentBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
