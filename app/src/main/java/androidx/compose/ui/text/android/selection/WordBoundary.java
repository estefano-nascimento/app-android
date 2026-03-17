package androidx.compose.ui.text.android.selection;

import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/text/android/selection/WordBoundary;", "", "Ljava/util/Locale;", "p0", "", "p1", "<init>", "(Ljava/util/Locale;Ljava/lang/CharSequence;)V", "Landroidx/compose/ui/text/android/selection/WordIterator;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/android/selection/WordIterator;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WordBoundary {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final WordIterator IsEnabledMessageCompanion;

    public WordBoundary(Locale locale, CharSequence charSequence) {
        this.IsEnabledMessageCompanion = new WordIterator(charSequence, charSequence.length(), locale);
    }
}
