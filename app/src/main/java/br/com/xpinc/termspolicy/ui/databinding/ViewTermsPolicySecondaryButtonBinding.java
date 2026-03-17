package br.com.xpinc.termspolicy.ui.databinding;

import android.view.View;
import android.widget.Button;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public final class ViewTermsPolicySecondaryButtonBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Button ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Button buttonColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return buttonColorUtils;
        }
        throw null;
    }

    private Button ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Button button = this.ColorUtilsCompanion;
        int i4 = i3 + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return button;
    }
}
