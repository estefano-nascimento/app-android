package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicFormatedInputBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final RelativeLayout ColorUtilsCompanion;
    public final TextInputLayout FlutterError;
    public final EditText IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RelativeLayout relativeLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return relativeLayoutIsEnabledMessage;
    }

    private ViewDynamicFormatedInputBinding(RelativeLayout relativeLayout, EditText editText, TextInputLayout textInputLayout) {
        this.ColorUtilsCompanion = relativeLayout;
        this.IsEnabledMessageCompanion = editText;
        this.FlutterError = textInputLayout;
    }

    public static ViewDynamicFormatedInputBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicFormatedInputBinding viewDynamicFormatedInputBindingColorUtils = ColorUtils(layoutInflater);
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        int i5 = ColorUtils + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return viewDynamicFormatedInputBindingColorUtils;
    }

    private static ViewDynamicFormatedInputBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ViewDynamicFormatedInputBinding viewDynamicFormatedInputBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ICustomTabsService_Parcel, (ViewGroup) null, false));
        int i4 = ColorUtils + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicFormatedInputBindingColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicFormatedInputBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ICustomTabsCallbackStubProxy;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i4);
        if (editText != null) {
            i4 = R.id.ITrustedWebActivityCallbackStubProxy;
            TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view, i4);
            if (textInputLayout != null) {
                ViewDynamicFormatedInputBinding viewDynamicFormatedInputBinding = new ViewDynamicFormatedInputBinding((RelativeLayout) view, editText, textInputLayout);
                int i5 = ColorUtils + 43;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return viewDynamicFormatedInputBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final RelativeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        RelativeLayout relativeLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return relativeLayout;
    }
}
