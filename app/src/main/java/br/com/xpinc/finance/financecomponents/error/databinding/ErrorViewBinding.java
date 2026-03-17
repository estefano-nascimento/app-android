package br.com.xpinc.finance.financecomponents.error.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.financecomponents.error.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellCardView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ErrorViewBinding extends ViewDataBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final ConstraintLayout ColorUtils;
    public final SomaCellCardView ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;

    protected ErrorViewBinding(Object obj, View view, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaButton somaButton, SomaCellCardView somaCellCardView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = appCompatImageView;
        this.FlutterError = somaButton;
        this.ColorUtilsCompanion = somaCellCardView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.Messages_gKt = somaTextView2;
    }

    public static ErrorViewBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ErrorViewBinding errorViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApi + 41;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return errorViewBindingColorUtilsCompanion;
        }
        throw null;
    }

    @Deprecated
    private static ErrorViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ErrorViewBinding errorViewBinding = (ErrorViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.FlutterError, viewGroup, true, obj);
        int i4 = WakelockPlusApi + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return errorViewBinding;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
