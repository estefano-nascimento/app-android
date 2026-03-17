package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class InputPriceBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final SomaEditText ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final SomaInputLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InputPriceBinding(ConstraintLayout constraintLayout, SomaEditText somaEditText, SomaInputLayout somaInputLayout) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = somaEditText;
        this.IsEnabledMessageCompanion = somaInputLayout;
    }

    public static InputPriceBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout._CREATION, viewGroup, false);
        viewGroup.addView(viewInflate);
        InputPriceBinding inputPriceBindingFlutterError = FlutterError(viewInflate);
        int i4 = IsEnabledMessage + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return inputPriceBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static InputPriceBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsCallbackStubProxy;
        SomaEditText somaEditText = (SomaEditText) ViewBindings.findChildViewById(view, i2);
        if (somaEditText != null) {
            int i3 = IsEnabledMessage + 9;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.INotificationSideChannelStubProxy;
            SomaInputLayout somaInputLayout = (SomaInputLayout) ViewBindings.findChildViewById(view, i2);
            if (somaInputLayout != null) {
                InputPriceBinding inputPriceBinding = new InputPriceBinding((ConstraintLayout) view, somaEditText, somaInputLayout);
                int i5 = IsEnabledMessage + 93;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return inputPriceBinding;
                }
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
