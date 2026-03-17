package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpInfoSheetCreditSubtitleBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
