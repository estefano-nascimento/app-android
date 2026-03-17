package br.com.xpinc.global.quickaccess.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.global.quickaccess.R;
import com.xpinc.soma.buttons.SomaIconButton;

/* JADX INFO: loaded from: classes7.dex */
public final class LayoutQuickAccessErrorBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final LinearLayout ColorUtils;
    private final LinearLayout ColorUtilsCompanion;
    public final SomaIconButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private LayoutQuickAccessErrorBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaIconButton somaIconButton) {
        this.ColorUtilsCompanion = linearLayout;
        this.ColorUtils = linearLayout2;
        this.IsEnabledMessageCompanion = somaIconButton;
    }

    public static LayoutQuickAccessErrorBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = (LinearLayout) view;
        int i4 = R.id.IsEnabledMessageCompanion;
        SomaIconButton somaIconButton = (SomaIconButton) ViewBindings.findChildViewById(view, i4);
        if (somaIconButton != null) {
            LayoutQuickAccessErrorBinding layoutQuickAccessErrorBinding = new LayoutQuickAccessErrorBinding(linearLayout, linearLayout, somaIconButton);
            int i5 = IsEnabledMessage + 43;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return layoutQuickAccessErrorBinding;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
        return linearLayout;
    }
}
