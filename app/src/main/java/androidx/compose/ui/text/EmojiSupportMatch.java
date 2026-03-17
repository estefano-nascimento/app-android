package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0088\u0001\f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/EmojiSupportMatch;", "", "", "IsEnabledMessageCompanion", "(I)I", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessage", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class EmojiSupportMatch {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final int IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ColorUtils = 0;
    private static final int IsEnabledMessageCompanion = 1;

    public static final boolean IsEnabledMessage(int i, int i2) {
        return i == i2;
    }

    public static int IsEnabledMessageCompanion(int i) {
        return i;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    private /* synthetic */ EmojiSupportMatch(int i) {
        this.IsEnabledMessage = i;
    }

    public final String toString() {
        return ColorUtilsCompanion(this.IsEnabledMessage);
    }

    public static String ColorUtilsCompanion(int i) {
        if (i == ColorUtils) {
            return "EmojiSupportMatch.Default";
        }
        if (i == IsEnabledMessageCompanion) {
            return "EmojiSupportMatch.None";
        }
        StringBuilder sb = new StringBuilder("Invalid(value=");
        sb.append(i);
        sb.append(')');
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/EmojiSupportMatch$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/EmojiSupportMatch;", "ColorUtils", "I", "FlutterError", "()I", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int FlutterError() {
            return EmojiSupportMatch.ColorUtils;
        }

        public static int IsEnabledMessageCompanion() {
            return EmojiSupportMatch.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof EmojiSupportMatch) && this.IsEnabledMessage == ((EmojiSupportMatch) obj).IsEnabledMessage;
    }

    public static final /* synthetic */ EmojiSupportMatch IsEnabledMessage(int i) {
        return new EmojiSupportMatch(i);
    }
}
