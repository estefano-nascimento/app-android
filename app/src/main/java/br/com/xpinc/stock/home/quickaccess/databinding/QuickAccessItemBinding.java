package br.com.xpinc.stock.home.quickaccess.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.quickaccess.R;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSM;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickAccessItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout ColorUtils;
    public final SomaShortcutSM FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutFlutterError;
        }
        throw null;
    }

    private QuickAccessItemBinding(ConstraintLayout constraintLayout, SomaShortcutSM somaShortcutSM) {
        this.ColorUtils = constraintLayout;
        this.FlutterError = somaShortcutSM;
    }

    public static QuickAccessItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessItemBinding quickAccessItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.FlutterError, viewGroup, false));
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return quickAccessItemBindingFlutterError;
    }

    private static QuickAccessItemBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApi;
        SomaShortcutSM somaShortcutSM = (SomaShortcutSM) ViewBindings.findChildViewById(view, i4);
        if (somaShortcutSM != null) {
            QuickAccessItemBinding quickAccessItemBinding = new QuickAccessItemBinding((ConstraintLayout) view, somaShortcutSM);
            int i5 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return quickAccessItemBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
