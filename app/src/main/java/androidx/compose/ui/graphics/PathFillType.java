package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\u0088\u0001\t\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/graphics/PathFillType;", "", "", "FlutterError", "(I)I", "ColorUtilsCompanion", "I", "ColorUtils", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class PathFillType {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final int ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ColorUtils = 0;
    private static final int IsEnabledMessageCompanion = 1;

    public static int FlutterError(int i) {
        return i;
    }

    public static final boolean IsEnabledMessageCompanion(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/PathFillType$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/PathFillType;", "IsEnabledMessageCompanion", "I", "()I", "FlutterError", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ColorUtils() {
            return PathFillType.ColorUtils;
        }

        public static int IsEnabledMessageCompanion() {
            return PathFillType.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ PathFillType(int i) {
        this.ColorUtils = i;
    }

    public final String toString() {
        int i = this.ColorUtils;
        if (i == ColorUtils) {
            return "NonZero";
        }
        return i == IsEnabledMessageCompanion ? "EvenOdd" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PathFillType) && this.ColorUtils == ((PathFillType) obj).ColorUtils;
    }

    public static final /* synthetic */ PathFillType IsEnabledMessageCompanion(int i) {
        return new PathFillType(i);
    }
}
