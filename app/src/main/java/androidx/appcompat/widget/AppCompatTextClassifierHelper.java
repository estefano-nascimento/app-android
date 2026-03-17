package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class AppCompatTextClassifierHelper {
    private TextClassifier ColorUtilsCompanion;
    private TextView IsEnabledMessageCompanion;

    AppCompatTextClassifierHelper(TextView textView) {
        this.IsEnabledMessageCompanion = (TextView) Preconditions.IsEnabledMessage(textView);
    }

    public final TextClassifier bO_() {
        TextClassifier textClassifier = this.ColorUtilsCompanion;
        return textClassifier == null ? Api26Impl.bQ_(this.IsEnabledMessageCompanion) : textClassifier;
    }

    static final class Api26Impl {
        private Api26Impl() {
        }

        static TextClassifier bQ_(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            if (textClassificationManager != null) {
                return textClassificationManager.getTextClassifier();
            }
            return TextClassifier.NO_OP;
        }
    }

    public final void bP_(TextClassifier textClassifier) {
        this.ColorUtilsCompanion = textClassifier;
    }
}
