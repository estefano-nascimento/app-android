package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.filters.R;
import com.xpinc.soma.toggles.SomaCheckBox;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpFilterBottomsheetCheckboxViewBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final SomaCheckBox ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = FlutterError + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutColorUtils;
    }

    private SomaxpFilterBottomsheetCheckboxViewBinding(ConstraintLayout constraintLayout, SomaCheckBox somaCheckBox) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = somaCheckBox;
    }

    public static SomaxpFilterBottomsheetCheckboxViewBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.FlutterError;
        SomaCheckBox somaCheckBox = (SomaCheckBox) ViewBindings.findChildViewById(view, i4);
        if (somaCheckBox != null) {
            SomaxpFilterBottomsheetCheckboxViewBinding somaxpFilterBottomsheetCheckboxViewBinding = new SomaxpFilterBottomsheetCheckboxViewBinding((ConstraintLayout) view, somaCheckBox);
            int i5 = ColorUtils + 111;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return somaxpFilterBottomsheetCheckboxViewBinding;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
