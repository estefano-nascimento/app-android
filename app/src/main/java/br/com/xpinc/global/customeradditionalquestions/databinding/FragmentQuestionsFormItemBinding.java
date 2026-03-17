package br.com.xpinc.global.customeradditionalquestions.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentQuestionsFormItemBinding extends ViewDataBinding {
    public final ScrollView ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final LinearLayout IsEnabledMessageCompanion;

    protected FragmentQuestionsFormItemBinding(Object obj, View view, SomaButton somaButton, LinearLayout linearLayout, ScrollView scrollView) {
        super(obj, view, 0);
        this.FlutterError = somaButton;
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = scrollView;
    }
}
