package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0088\u0001\f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/graphics/StrokeCap;", "", "", "ColorUtilsCompanion", "(I)I", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessage", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class StrokeCap {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final int IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int IsEnabledMessageCompanion = 0;
    private static final int FlutterError = 1;
    private static final int IsEnabledMessage = 2;

    public static int ColorUtilsCompanion(int i) {
        return i;
    }

    public static final boolean FlutterError(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\b\u0010\u0007\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/StrokeCap$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/StrokeCap;", "IsEnabledMessageCompanion", "I", "()I", "ColorUtils", "FlutterError", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int IsEnabledMessageCompanion() {
            return StrokeCap.IsEnabledMessageCompanion;
        }

        public static int FlutterError() {
            return StrokeCap.FlutterError;
        }

        public static int ColorUtils() {
            return StrokeCap.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ StrokeCap(int i) {
        this.IsEnabledMessage = i;
    }

    public final String toString() {
        return IsEnabledMessageCompanion(this.IsEnabledMessage);
    }

    public static String IsEnabledMessageCompanion(int i) {
        if (i == IsEnabledMessageCompanion) {
            return "Butt";
        }
        if (i == FlutterError) {
            return "Round";
        }
        return i == IsEnabledMessage ? "Square" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof StrokeCap) && this.IsEnabledMessage == ((StrokeCap) obj).IsEnabledMessage;
    }

    public static final /* synthetic */ StrokeCap ColorUtils(int i) {
        return new StrokeCap(i);
    }
}
