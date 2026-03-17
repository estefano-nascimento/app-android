package androidx.compose.ui.unit;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0087@\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\u0088\u0001\t\u0092\u0001\u00020\u0005"}, d2 = {"Landroidx/compose/ui/unit/TextUnitType;", "", "", "ColorUtils", "(J)Ljava/lang/String;", "", "FlutterError", "J", "Companion", "type"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class TextUnitType {
    public final long FlutterError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ColorUtils = 0;
    private static final long ColorUtilsCompanion = 4294967296L;
    private static final long IsEnabledMessage = 8589934592L;

    public static final boolean IsEnabledMessage(long j, long j2) {
        return j == j2;
    }

    private /* synthetic */ TextUnitType(long j) {
        this.FlutterError = j;
    }

    public final String toString() {
        return ColorUtils(this.FlutterError);
    }

    public static String ColorUtils(long j) {
        if (j == ColorUtils) {
            return "Unspecified";
        }
        if (j == ColorUtilsCompanion) {
            return "Sp";
        }
        return j == IsEnabledMessage ? "Em" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/TextUnitType$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/TextUnitType;", "IsEnabledMessage", "J", "ColorUtilsCompanion", "()J", "IsEnabledMessageCompanion", "ColorUtils", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long FlutterError() {
            return TextUnitType.ColorUtils;
        }

        public static long IsEnabledMessage() {
            return TextUnitType.ColorUtilsCompanion;
        }

        public static long ColorUtilsCompanion() {
            return TextUnitType.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextUnitType) && this.FlutterError == ((TextUnitType) obj).FlutterError;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
    }

    public static final /* synthetic */ TextUnitType IsEnabledMessage(long j) {
        return new TextUnitType(j);
    }
}
