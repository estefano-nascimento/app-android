package androidx.compose.ui.graphics.colorspace;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0087@\u0018\u0000 \r2\u00020\u0001:\u0001\rJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\t\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\n8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0088\u0001\u000e\u0092\u0001\u00020\n"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorModel;", "", "", "FlutterError", "(J)I", "", "ColorUtils", "(J)Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion", "", "IsEnabledMessageCompanion", "J", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class ColorModel {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long IsEnabledMessage = 12884901888L;
    private static final long ColorUtils = 12884901889L;
    private static final long ColorUtilsCompanion = 12884901890L;
    private static final long FlutterError = 17179869187L;

    public static final boolean FlutterError(long j, long j2) {
        return j == j2;
    }

    public static final int IsEnabledMessage(long j) {
        return (int) (j >> 32);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\nR\u001d\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\b\u0010\nR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\n\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorModel$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/ColorModel;", "FlutterError", "J", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessage", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long ColorUtilsCompanion() {
            return ColorModel.IsEnabledMessage;
        }

        public static long FlutterError() {
            return ColorModel.ColorUtils;
        }

        public static long IsEnabledMessage() {
            return ColorModel.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        return ColorUtils(this.ColorUtils);
    }

    public static String ColorUtils(long j) {
        if (j == IsEnabledMessage) {
            return "Rgb";
        }
        if (j == ColorUtils) {
            return "Xyz";
        }
        if (j == ColorUtilsCompanion) {
            return "Lab";
        }
        return j == FlutterError ? "Cmyk" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ColorModel) && this.ColorUtils == ((ColorModel) obj).ColorUtils;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public static int FlutterError(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }
}
