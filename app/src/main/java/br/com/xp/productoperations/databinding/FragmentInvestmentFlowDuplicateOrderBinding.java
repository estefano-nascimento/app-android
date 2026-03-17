package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentInvestmentFlowDuplicateOrderBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final TextView ColorUtilsCompanion;
    public final SomaButton IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private FragmentInvestmentFlowDuplicateOrderBinding(ConstraintLayout constraintLayout, SomaButton somaButton, TextView textView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = somaButton;
        this.ColorUtilsCompanion = textView;
    }

    public static FragmentInvestmentFlowDuplicateOrderBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        return FlutterError(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.WakelockPlusApiCodec : R.layout.WakelockPlusApiCodec, viewGroup, false));
    }

    private static FragmentInvestmentFlowDuplicateOrderBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.Messages_gKt;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
        if (somaButton != null) {
            int i5 = ColorUtils + 85;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.MediaBrowserCompatMediaBrowserImplBase5;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
            if (textView != null) {
                FragmentInvestmentFlowDuplicateOrderBinding fragmentInvestmentFlowDuplicateOrderBinding = new FragmentInvestmentFlowDuplicateOrderBinding((ConstraintLayout) view, somaButton, textView);
                int i7 = FlutterError + 117;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    return fragmentInvestmentFlowDuplicateOrderBinding;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
