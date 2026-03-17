package br.com.xpinc.acquisition.base.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.cells.SomaCellCardView;

/* JADX INFO: loaded from: classes7.dex */
public final class HolderAcquisitionFaqBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final SomaCellCardView ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        SomaCellCardView somaCellCardViewIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return somaCellCardViewIsEnabledMessage;
        }
        throw null;
    }

    private SomaCellCardView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        SomaCellCardView somaCellCardView = this.ColorUtils;
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return somaCellCardView;
    }
}
