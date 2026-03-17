package br.com.xpinc.global.customeradditionalquestions.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.global.customeradditionalquestions.R;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewQuestionsDynamicFormEditTextBinding extends ViewDataBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final SomaEditText FlutterError;
    public final SomaInputLayout IsEnabledMessage;

    protected ViewQuestionsDynamicFormEditTextBinding(Object obj, View view, SomaEditText somaEditText, SomaInputLayout somaInputLayout) {
        super(obj, view, 0);
        this.FlutterError = somaEditText;
        this.IsEnabledMessage = somaInputLayout;
    }

    public static ViewQuestionsDynamicFormEditTextBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ViewQuestionsDynamicFormEditTextBinding viewQuestionsDynamicFormEditTextBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = ColorUtils + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewQuestionsDynamicFormEditTextBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static ViewQuestionsDynamicFormEditTextBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ViewQuestionsDynamicFormEditTextBinding viewQuestionsDynamicFormEditTextBinding = (ViewQuestionsDynamicFormEditTextBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, false, obj);
        int i4 = ColorUtils + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewQuestionsDynamicFormEditTextBinding;
        }
        throw null;
    }
}
