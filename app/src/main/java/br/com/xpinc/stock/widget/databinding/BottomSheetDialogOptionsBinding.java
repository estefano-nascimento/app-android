package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BottomSheetDialogOptionsBinding extends ViewDataBinding {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final RecyclerView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    protected BottomSheetDialogOptionsBinding(Object obj, View view, ConstraintLayout constraintLayout, RecyclerView recyclerView, SomaTextView somaTextView, View view2) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = recyclerView;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = view2;
    }

    public static BottomSheetDialogOptionsBinding FlutterError(LayoutInflater layoutInflater) {
        BottomSheetDialogOptionsBinding bottomSheetDialogOptionsBindingColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            bottomSheetDialogOptionsBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
            int i3 = 49 / 0;
        } else {
            bottomSheetDialogOptionsBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        }
        int i4 = FlutterError + 49;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bottomSheetDialogOptionsBindingColorUtilsCompanion;
        }
        throw null;
    }

    @Deprecated
    private static BottomSheetDialogOptionsBinding ColorUtilsCompanion(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        BottomSheetDialogOptionsBinding bottomSheetDialogOptionsBinding = (BottomSheetDialogOptionsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessage, null, false, obj);
        int i4 = WakelockPlusApiCompanion + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return bottomSheetDialogOptionsBinding;
        }
        obj2.hashCode();
        throw null;
    }
}
