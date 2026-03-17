package br.com.xpinc.mobile.facialbiometrics.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewSignupResultBinding extends ViewDataBinding {
    public final SomaTextView ColorUtils;
    public final SomaDialog ColorUtilsCompanion;
    public final SomaFeedback FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final SomaFeedback IsEnabledMessageCompanion;

    protected ViewSignupResultBinding(Object obj, View view, SomaFeedback somaFeedback, SomaFeedback somaFeedback2, LinearLayout linearLayout, SomaDialog somaDialog, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.FlutterError = somaFeedback;
        this.IsEnabledMessageCompanion = somaFeedback2;
        this.IsEnabledMessage = linearLayout;
        this.ColorUtilsCompanion = somaDialog;
        this.ColorUtils = somaTextView;
    }
}
