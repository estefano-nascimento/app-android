package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaSwitch;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DateOptionViewBinding extends ViewDataBinding {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaInputLayout ColorUtils;
    public final SomaSwitch ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaEditText IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;

    protected DateOptionViewBinding(Object obj, View view, SomaEditText somaEditText, SomaInputLayout somaInputLayout, ImageView imageView, SomaSwitch somaSwitch, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaEditText;
        this.ColorUtils = somaInputLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtilsCompanion = somaSwitch;
        this.FlutterError = somaTextView;
    }

    public static DateOptionViewBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DateOptionViewBinding dateOptionViewBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessage + 51;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return dateOptionViewBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static DateOptionViewBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DateOptionViewBinding dateOptionViewBinding = (DateOptionViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ArtificialStackFrames, viewGroup, true, obj);
        int i4 = ToggleMessage + 3;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return dateOptionViewBinding;
    }
}
