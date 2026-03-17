package br.com.xpinc.global.customeradditionalquestions.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.global.customeradditionalquestions.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewQuestionsDynamicFormBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final SomaTextView ColorUtils;
    public final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ViewQuestionsDynamicFormBinding(Object obj, View view, LinearLayout linearLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.FlutterError = linearLayout;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static ViewQuestionsDynamicFormBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewQuestionsDynamicFormBinding viewQuestionsDynamicFormBindingFlutterError = FlutterError(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return viewQuestionsDynamicFormBindingFlutterError;
    }

    @Deprecated
    private static ViewQuestionsDynamicFormBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewQuestionsDynamicFormBinding viewQuestionsDynamicFormBinding = (ViewQuestionsDynamicFormBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessageCompanion, viewGroup, true, obj);
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return viewQuestionsDynamicFormBinding;
    }
}
