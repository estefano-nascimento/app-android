package androidx.compose.ui.text.platform.extensions;

import android.text.style.TtsSpan;
import androidx.compose.ui.text.TtsAnnotation;
import androidx.compose.ui.text.VerbatimTtsAnnotation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/text/TtsAnnotation;", "Landroid/text/style/TtsSpan;", "ColorUtils", "(Landroidx/compose/ui/text/TtsAnnotation;)Landroid/text/style/TtsSpan;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TtsAnnotationExtensions_androidKt {
    public static final TtsSpan ColorUtils(TtsAnnotation ttsAnnotation) {
        if (!(ttsAnnotation instanceof VerbatimTtsAnnotation)) {
            throw new NoWhenBranchMatchedException();
        }
        return new TtsSpan.VerbatimBuilder(((VerbatimTtsAnnotation) ttsAnnotation).getIsEnabledMessageCompanion()).build();
    }
}
