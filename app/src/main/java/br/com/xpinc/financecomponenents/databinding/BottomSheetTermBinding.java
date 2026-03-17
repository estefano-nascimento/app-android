package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.BottomSheetWebView;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomSheetTermBinding extends ViewDataBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    public final BottomSheetWebView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final ViewFlipper IsEnabledMessage;

    protected BottomSheetTermBinding(Object obj, View view, SomaButton somaButton, ImageView imageView, ViewFlipper viewFlipper, BottomSheetWebView bottomSheetWebView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaButton;
        this.FlutterError = imageView;
        this.IsEnabledMessage = viewFlipper;
        this.ColorUtils = bottomSheetWebView;
    }

    public static BottomSheetTermBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetTermBinding bottomSheetTermBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = IsEnabledMessageCompanion + 83;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bottomSheetTermBindingColorUtilsCompanion;
        }
        throw null;
    }

    @Deprecated
    private static BottomSheetTermBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetTermBinding bottomSheetTermBinding = (BottomSheetTermBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.WakelockPlusApiCompanion, viewGroup, false, obj);
        int i4 = ToggleMessageCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetTermBinding;
    }
}
