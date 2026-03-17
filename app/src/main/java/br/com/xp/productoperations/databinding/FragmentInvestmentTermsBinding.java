package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentInvestmentTermsBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final TextView ColorUtils;
    public final TextView FlutterError;
    public final SomaButton IsEnabledMessage;
    private final RelativeLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return relativeLayoutIsEnabledMessageCompanion;
    }

    private FragmentInvestmentTermsBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2, SomaButton somaButton) {
        this.IsEnabledMessageCompanion = relativeLayout;
        this.ColorUtils = textView;
        this.FlutterError = textView2;
        this.IsEnabledMessage = somaButton;
    }

    public static FragmentInvestmentTermsBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentTermsBinding fragmentInvestmentTermsBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ICustomTabsCallback_Parcel, viewGroup, false));
        int i4 = ColorUtilsCompanion + 33;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentInvestmentTermsBindingColorUtils;
    }

    private static FragmentInvestmentTermsBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.MediaBrowserCompatMediaBrowserImplApi217;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
        if (textView != null) {
            int i5 = WakelockPlusApiCompanion + 77;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.MediaBrowserCompatMediaBrowserImplBase1;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
            if (textView2 != null) {
                int i7 = ColorUtilsCompanion + 119;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
                i4 = R.id.MediaDescriptionCompat1;
                SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
                if (somaButton != null) {
                    FragmentInvestmentTermsBinding fragmentInvestmentTermsBinding = new FragmentInvestmentTermsBinding((RelativeLayout) view, textView, textView2, somaButton);
                    int i9 = WakelockPlusApiCompanion + 111;
                    ColorUtilsCompanion = i9 % 128;
                    int i10 = i9 % 2;
                    return fragmentInvestmentTermsBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final RelativeLayout IsEnabledMessageCompanion() {
        RelativeLayout relativeLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            relativeLayout = this.IsEnabledMessageCompanion;
            int i4 = 75 / 0;
        } else {
            relativeLayout = this.IsEnabledMessageCompanion;
        }
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return relativeLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
