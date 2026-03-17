package androidx.compose.ui.text.android.selection;

import androidx.compose.ui.text.android.CharSequenceCharacterIterator;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\f\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015"}, d2 = {"Landroidx/compose/ui/text/android/selection/WordIterator;", "", "", "p0", "", "p1", "p2", "Ljava/util/Locale;", "p3", "<init>", "(Ljava/lang/CharSequence;ILjava/util/Locale;)V", "", "IsEnabledMessage", "(I)V", "", "FlutterError", "(I)Z", "ColorUtils", "ColorUtilsCompanion", "Ljava/lang/CharSequence;", "IsEnabledMessageCompanion", "I", "Ljava/text/BreakIterator;", "Ljava/text/BreakIterator;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WordIterator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessageCompanion = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final BreakIterator IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final CharSequence IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final int FlutterError;

    public WordIterator(CharSequence charSequence, int i, Locale locale) {
        this.IsEnabledMessageCompanion = charSequence;
        if (charSequence.length() < 0) {
            throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
        }
        if (i < 0 || i > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.IsEnabledMessage = wordInstance;
        this.FlutterError = Math.max(0, -50);
        this.ColorUtilsCompanion = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new CharSequenceCharacterIterator(charSequence, 0, i));
    }

    public final boolean ColorUtils(int p0) {
        int i = this.FlutterError;
        if (p0 > this.ColorUtilsCompanion || i + 1 > p0) {
            return false;
        }
        return Companion.IsEnabledMessage(Character.codePointBefore(this.IsEnabledMessageCompanion, p0));
    }

    public final boolean FlutterError(int p0) {
        return p0 <= this.ColorUtilsCompanion && this.FlutterError + 1 <= p0 && Character.isLetterOrDigit(Character.codePointBefore(this.IsEnabledMessageCompanion, p0));
    }

    public final boolean ColorUtilsCompanion(int p0) {
        return p0 < this.ColorUtilsCompanion && this.FlutterError <= p0 && Character.isLetterOrDigit(Character.codePointAt(this.IsEnabledMessageCompanion, p0));
    }

    public final void IsEnabledMessage(int p0) {
        int i = this.FlutterError;
        if (p0 > this.ColorUtilsCompanion || i > p0) {
            StringBuilder sb = new StringBuilder("Invalid offset: ");
            sb.append(p0);
            sb.append(". Valid range is [");
            sb.append(this.FlutterError);
            sb.append(" , ");
            sb.append(this.ColorUtilsCompanion);
            sb.append(']');
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/text/android/selection/WordIterator$Companion;", "", "<init>", "()V", "", "p0", "", "IsEnabledMessage", "(I)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static boolean IsEnabledMessage(int p0) {
            int type = Character.getType(p0);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
