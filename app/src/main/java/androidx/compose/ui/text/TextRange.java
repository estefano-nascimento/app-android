package androidx.compose.ui.text;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087@\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b\u0004\u0010\nJ\u0010\u0010\u000b\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0004\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0010\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0013\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0011\u0010\u0014\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\f\u0088\u0001\u001a\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/TextRange;", "", "", "p0", "IsEnabledMessageCompanion", "(J)J", "", "ColorUtilsCompanion", "(JJ)Z", "", "(JI)Z", "WakelockPlusApiCompanion", "(J)I", "", "WakelockPlusApiCompanioncodec2", "(J)Ljava/lang/String;", "ColorUtils", "(J)Z", "IsEnabledMessage", "FlutterError", "ToggleMessage", "ToggleMessageCompanion", "J", "Messages_gKt", "WakelockPlusApi", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class TextRange {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final long Messages_gKt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ColorUtils = TextRangeKt.FlutterError(0);

    public static final boolean ColorUtils(long j) {
        return ((int) (j >> 32)) == ((int) (j & KeyboardMap.kValueMask));
    }

    public static final boolean ColorUtils(long j, long j2) {
        return j == j2;
    }

    public static final boolean ColorUtilsCompanion(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & KeyboardMap.kValueMask);
        int i3 = i > i2 ? i2 : i;
        int i4 = (int) (j2 >> 32);
        int i5 = (int) (j2 & KeyboardMap.kValueMask);
        if (i3 <= (i4 > i5 ? i5 : i4)) {
            if (i4 <= i5) {
                i4 = i5;
            }
            if (i <= i2) {
                i = i2;
            }
            if (i4 <= i) {
                return true;
            }
        }
        return false;
    }

    public static final int FlutterError(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & KeyboardMap.kValueMask);
        int i3 = i > i2 ? i : i2;
        if (i > i2) {
            i = i2;
        }
        return i3 - i;
    }

    public static final int IsEnabledMessage(long j) {
        return (int) (j & KeyboardMap.kValueMask);
    }

    public static long IsEnabledMessageCompanion(long j) {
        return j;
    }

    public static final boolean IsEnabledMessageCompanion(long j, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & KeyboardMap.kValueMask);
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        return i < i2 && i4 <= i;
    }

    public static final boolean IsEnabledMessageCompanion(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & KeyboardMap.kValueMask);
        int i3 = i > i2 ? i2 : i;
        int i4 = (int) (j2 >> 32);
        int i5 = (int) (j2 & KeyboardMap.kValueMask);
        if (i3 < (i4 > i5 ? i4 : i5)) {
            if (i4 > i5) {
                i4 = i5;
            }
            if (i <= i2) {
                i = i2;
            }
            if (i4 < i) {
                return true;
            }
        }
        return false;
    }

    public static final int Messages_gKt(long j) {
        return (int) (j >> 32);
    }

    public static final int ToggleMessage(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & KeyboardMap.kValueMask);
        return i > i2 ? i : i2;
    }

    public static final int ToggleMessageCompanion(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & KeyboardMap.kValueMask);
        return i > i2 ? i2 : i;
    }

    public static final boolean WakelockPlusApi(long j) {
        return ((int) (j >> 32)) > ((int) (j & KeyboardMap.kValueMask));
    }

    private /* synthetic */ TextRange(long j) {
        this.Messages_gKt = j;
    }

    public final String toString() {
        return WakelockPlusApiCompanioncodec2(this.Messages_gKt);
    }

    public static String WakelockPlusApiCompanioncodec2(long j) {
        StringBuilder sb = new StringBuilder("TextRange(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        sb.append((int) (j & KeyboardMap.kValueMask));
        sb.append(')');
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/TextRange$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/TextRange;", "ColorUtils", "J", "FlutterError", "()J", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long FlutterError() {
            return TextRange.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextRange) && this.Messages_gKt == ((TextRange) obj).Messages_gKt;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.Messages_gKt);
    }

    public static int WakelockPlusApiCompanion(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ TextRange ColorUtilsCompanion(long j) {
        return new TextRange(j);
    }
}
