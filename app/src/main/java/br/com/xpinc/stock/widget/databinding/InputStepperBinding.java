package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class InputStepperBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    public final SomaInputLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaEditText FlutterError;
    public final ImageView IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = Messages_gKt + 97;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private InputStepperBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, SomaEditText somaEditText, SomaInputLayout somaInputLayout) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.ColorUtilsCompanion = imageView2;
        this.FlutterError = somaEditText;
        this.ColorUtils = somaInputLayout;
    }

    public static InputStepperBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessage = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.CoroutineDebuggingKt, viewGroup, false) : layoutInflater.inflate(R.layout.CoroutineDebuggingKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        InputStepperBinding inputStepperBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i3 = Messages_gKt + 115;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return inputStepperBindingIsEnabledMessage;
    }

    private static InputStepperBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtilsCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            i4 = R.id.ToggleMessage;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i4);
            if (imageView2 != null) {
                int i5 = ToggleMessage + 19;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                i4 = R.id.ICustomTabsCallbackStubProxy;
                SomaEditText somaEditText = (SomaEditText) ViewBindings.findChildViewById(view, i4);
                if (somaEditText != null) {
                    i4 = R.id.INotificationSideChannelStubProxy;
                    SomaInputLayout somaInputLayout = (SomaInputLayout) ViewBindings.findChildViewById(view, i4);
                    if (somaInputLayout != null) {
                        return new InputStepperBinding((ConstraintLayout) view, imageView, imageView2, somaEditText, somaInputLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i4 = i3 + 79;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        obj.hashCode();
        throw null;
    }
}
