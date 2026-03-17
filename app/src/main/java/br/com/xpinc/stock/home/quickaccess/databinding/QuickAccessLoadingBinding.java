package br.com.xpinc.stock.home.quickaccess.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.quickaccess.R;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSM;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickAccessLoadingBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaShortcutSM ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final View FlutterError;
    private final LinearLayout IsEnabledMessage;
    public final SomaShortcutSM IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i4 = ToggleMessage + 3;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutFlutterError;
        }
        throw null;
    }

    private QuickAccessLoadingBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaShortcutSM somaShortcutSM, SomaShortcutSM somaShortcutSM2, View view) {
        this.IsEnabledMessage = linearLayout;
        this.ColorUtilsCompanion = linearLayout2;
        this.ColorUtils = somaShortcutSM;
        this.IsEnabledMessageCompanion = somaShortcutSM2;
        this.FlutterError = view;
    }

    public static QuickAccessLoadingBinding FlutterError(View view) {
        int i = 2 % 2;
        LinearLayout linearLayout = (LinearLayout) view;
        int i2 = R.id.IsEnabledMessageCompanion;
        SomaShortcutSM somaShortcutSM = (SomaShortcutSM) ViewBindings.findChildViewById(view, i2);
        if (somaShortcutSM != null) {
            int i3 = ToggleMessage + 73;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ColorUtils;
            SomaShortcutSM somaShortcutSM2 = (SomaShortcutSM) ViewBindings.findChildViewById(view, i2);
            if (somaShortcutSM2 != null) {
                int i5 = ToggleMessageCompanion + 103;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                i2 = R.id.Messages_gKt;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById != null) {
                    QuickAccessLoadingBinding quickAccessLoadingBinding = new QuickAccessLoadingBinding(linearLayout, linearLayout, somaShortcutSM, somaShortcutSM2, viewFindChildViewById);
                    int i7 = ToggleMessage + 39;
                    ToggleMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return quickAccessLoadingBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 71;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessage;
        int i5 = i2 + 59;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return linearLayout;
    }
}
