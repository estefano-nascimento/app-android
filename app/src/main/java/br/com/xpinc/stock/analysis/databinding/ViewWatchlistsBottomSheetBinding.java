package br.com.xpinc.stock.analysis.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.R;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewWatchlistsBottomSheetBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaRadioButton FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    protected ViewWatchlistsBottomSheetBinding(Object obj, View view, SomaRadioButton somaRadioButton, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2, View view2) {
        super(obj, view, 0);
        this.FlutterError = somaRadioButton;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
        this.IsEnabledMessageCompanion = view2;
    }

    public static ViewWatchlistsBottomSheetBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewWatchlistsBottomSheetBinding viewWatchlistsBottomSheetBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return viewWatchlistsBottomSheetBindingColorUtilsCompanion;
    }

    @Deprecated
    private static ViewWatchlistsBottomSheetBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ViewWatchlistsBottomSheetBinding viewWatchlistsBottomSheetBinding = (ViewWatchlistsBottomSheetBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ArtificialStackFrames, viewGroup, false, obj);
        int i4 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 19 / 0;
        }
        return viewWatchlistsBottomSheetBinding;
    }
}
