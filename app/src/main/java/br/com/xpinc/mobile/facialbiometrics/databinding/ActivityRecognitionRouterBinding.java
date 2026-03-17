package br.com.xpinc.mobile.facialbiometrics.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityRecognitionRouterBinding extends ViewDataBinding {
    public final SomaXpFeedbackMessageView FlutterError;
    public final SomaToolbar IsEnabledMessage;

    protected ActivityRecognitionRouterBinding(Object obj, View view, SomaXpFeedbackMessageView somaXpFeedbackMessageView, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.FlutterError = somaXpFeedbackMessageView;
        this.IsEnabledMessage = somaToolbar;
    }
}
