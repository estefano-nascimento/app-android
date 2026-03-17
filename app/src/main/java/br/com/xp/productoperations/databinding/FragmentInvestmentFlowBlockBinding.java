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
public final class FragmentInvestmentFlowBlockBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private final RelativeLayout ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final SomaButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        RelativeLayout relativeLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessage + 33;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return relativeLayoutIsEnabledMessage;
        }
        throw null;
    }

    private FragmentInvestmentFlowBlockBinding(RelativeLayout relativeLayout, SomaButton somaButton, TextView textView, TextView textView2) {
        this.ColorUtils = relativeLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.ColorUtilsCompanion = textView;
        this.FlutterError = textView2;
    }

    public static FragmentInvestmentFlowBlockBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentFlowBlockBinding fragmentInvestmentFlowBlockBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup, false));
        int i4 = Messages_gKt + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return fragmentInvestmentFlowBlockBindingColorUtilsCompanion;
    }

    private static FragmentInvestmentFlowBlockBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ArtificialStackFrames;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            int i3 = IsEnabledMessage + 83;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i2 = R.id.MediaBrowserCompatMediaBrowserImplApi214;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    FragmentInvestmentFlowBlockBinding fragmentInvestmentFlowBlockBinding = new FragmentInvestmentFlowBlockBinding((RelativeLayout) view, somaButton, textView, textView2);
                    int i4 = IsEnabledMessage + 61;
                    Messages_gKt = i4 % 128;
                    int i5 = i4 % 2;
                    return fragmentInvestmentFlowBlockBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final RelativeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        RelativeLayout relativeLayout = this.ColorUtils;
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}
