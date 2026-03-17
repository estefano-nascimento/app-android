package br.com.xpinc.global.customeradditionalquestions.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentQuestionsWelcomeBinding extends ViewDataBinding {
    public final SomaButton ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaFeedback IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;

    protected FragmentQuestionsWelcomeBinding(Object obj, View view, SomaButton somaButton, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaFeedback somaFeedback, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        super(obj, view, 0);
        this.ColorUtils = somaButton;
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = somaTextView;
        this.IsEnabledMessageCompanion = somaFeedback;
        this.ColorUtilsCompanion = somaTextView2;
        this.Messages_gKt = somaTextView3;
    }
}
