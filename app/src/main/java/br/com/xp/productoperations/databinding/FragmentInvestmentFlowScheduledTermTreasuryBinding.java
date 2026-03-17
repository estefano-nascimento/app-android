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
public final class FragmentInvestmentFlowScheduledTermTreasuryBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaButton ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final TextView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;
    public final TextView ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private FragmentInvestmentFlowScheduledTermTreasuryBinding(ConstraintLayout constraintLayout, SomaButton somaButton, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.ToggleMessage = constraintLayout;
        this.ColorUtils = somaButton;
        this.IsEnabledMessage = textView;
        this.FlutterError = textView2;
        this.IsEnabledMessageCompanion = textView3;
        this.ColorUtilsCompanion = textView4;
        this.ToggleMessageCompanion = textView5;
    }

    public static FragmentInvestmentFlowScheduledTermTreasuryBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentFlowScheduledTermTreasuryBinding fragmentInvestmentFlowScheduledTermTreasuryBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.ICustomTabsCallbackDefault, viewGroup, false));
        int i4 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentInvestmentFlowScheduledTermTreasuryBindingFlutterError;
    }

    private static FragmentInvestmentFlowScheduledTermTreasuryBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessageCompanion;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            int i3 = WakelockPlusApi + 119;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i2 = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.MediaBrowserCompatItemCallback;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    i2 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView3 != null) {
                        i2 = R.id.MediaBrowserCompatItemReceiver;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView4 != null) {
                            int i4 = WakelockPlusApi + 49;
                            WakelockPlusApiCompanion = i4 % 128;
                            int i5 = i4 % 2;
                            i2 = R.id.MediaBrowserCompatMediaBrowserImpl;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView5 != null) {
                                FragmentInvestmentFlowScheduledTermTreasuryBinding fragmentInvestmentFlowScheduledTermTreasuryBinding = new FragmentInvestmentFlowScheduledTermTreasuryBinding((ConstraintLayout) view, somaButton, textView, textView2, textView3, textView4, textView5);
                                int i6 = WakelockPlusApi + 107;
                                WakelockPlusApiCompanion = i6 % 128;
                                if (i6 % 2 == 0) {
                                    int i7 = 42 / 0;
                                }
                                return fragmentInvestmentFlowScheduledTermTreasuryBinding;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 91;
        WakelockPlusApiCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i4 = i2 + 75;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
