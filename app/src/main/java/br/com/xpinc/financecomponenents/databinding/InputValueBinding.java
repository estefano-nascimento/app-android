package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class InputValueBinding extends ViewDataBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final View ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final AppCompatTextView IsEnabledMessage;
    public final SomaCurrencyEditText IsEnabledMessageCompanion;
    public final View WakelockPlusApiCompanion;

    protected InputValueBinding(Object obj, View view, AppCompatImageView appCompatImageView, SomaTextView somaTextView, AppCompatTextView appCompatTextView, SomaCurrencyEditText somaCurrencyEditText, View view2, View view3) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = appCompatImageView;
        this.FlutterError = somaTextView;
        this.IsEnabledMessage = appCompatTextView;
        this.IsEnabledMessageCompanion = somaCurrencyEditText;
        this.ColorUtils = view2;
        this.WakelockPlusApiCompanion = view3;
    }

    public static InputValueBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        ToggleMessageCompanion = i2 % 128;
        return ColorUtilsCompanion(layoutInflater, viewGroup, i2 % 2 != 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static InputValueBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InputValueBinding inputValueBinding = (InputValueBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ICustomTabsService_Parcel, viewGroup, true, obj);
        int i4 = WakelockPlusApi + 57;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return inputValueBinding;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
