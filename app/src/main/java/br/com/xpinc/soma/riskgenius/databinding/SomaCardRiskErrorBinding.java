package br.com.xpinc.soma.riskgenius.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.riskgenius.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaCardRiskErrorBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final SomaTextView ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    private final LinearLayout FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SomaCardRiskErrorBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaTextView somaTextView, SomaTextView somaTextView2, ImageView imageView) {
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = linearLayout2;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
        this.IsEnabledMessage = imageView;
    }

    public static SomaCardRiskErrorBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false) : layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaCardRiskErrorBinding somaCardRiskErrorBindingFlutterError = FlutterError(viewInflate);
        int i3 = ToggleMessageCompanion + 93;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return somaCardRiskErrorBindingFlutterError;
    }

    private static SomaCardRiskErrorBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = (LinearLayout) view;
        int i4 = R.id.ICustomTabsCallback;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            i4 = R.id.ICustomTabsCallbackDefault;
            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView2 != null) {
                int i5 = ToggleMessageCompanion + 85;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                i4 = R.id.IEngagementSignalsCallbackStubProxy;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
                if (imageView != null) {
                    return new SomaCardRiskErrorBinding(linearLayout, linearLayout, somaTextView, somaTextView2, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
