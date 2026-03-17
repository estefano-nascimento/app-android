package androidx.compose.ui.text.style;

import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001d\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/TextIndent;", "", "Landroidx/compose/ui/unit/TextUnit;", "p0", "p1", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "J", "()J", "IsEnabledMessage", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextIndent {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TextIndent ColorUtils = new TextIndent(0, 0, 3, null);

    private TextIndent(long j, long j2) {
        this.IsEnabledMessage = j;
        this.IsEnabledMessageCompanion = j2;
    }

    public /* synthetic */ TextIndent(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TextUnitKt.ColorUtilsCompanion(0) : j, (i & 2) != 0 ? TextUnitKt.ColorUtilsCompanion(0) : j2, null);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/text/style/TextIndent$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/TextIndent;", "ColorUtils", "Landroidx/compose/ui/text/style/TextIndent;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/text/style/TextIndent;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static TextIndent IsEnabledMessageCompanion() {
            return TextIndent.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextIndent)) {
            return false;
        }
        TextIndent textIndent = (TextIndent) p0;
        return TextUnit.FlutterError(this.IsEnabledMessage, textIndent.IsEnabledMessage) && TextUnit.FlutterError(this.IsEnabledMessageCompanion, textIndent.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return (TextUnit.ToggleMessageCompanion(this.IsEnabledMessage) * 31) + TextUnit.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextIndent(firstLine=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.IsEnabledMessage));
        sb.append(", restLine=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion));
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public /* synthetic */ TextIndent(long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2);
    }
}
