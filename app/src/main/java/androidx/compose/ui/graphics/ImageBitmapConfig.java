package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\b\u0088\u0001\u000b\u0092\u0001\u00020\u0006"}, d2 = {"Landroidx/compose/ui/graphics/ImageBitmapConfig;", "", "p0", "", "FlutterError", "(ILjava/lang/Object;)Z", "", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class ImageBitmapConfig {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FlutterError = 0;
    private static final int ColorUtils = 1;
    private static final int WakelockPlusApi = 2;
    private static final int IsEnabledMessageCompanion = 3;
    private static final int IsEnabledMessage = 4;

    public static final boolean FlutterError(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u000b\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/ImageBitmapConfig$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "ColorUtils", "I", "IsEnabledMessageCompanion", "()I", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessage", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int FlutterError() {
            return ImageBitmapConfig.FlutterError;
        }

        public static int IsEnabledMessageCompanion() {
            return ImageBitmapConfig.ColorUtils;
        }

        public static int IsEnabledMessage() {
            return ImageBitmapConfig.WakelockPlusApi;
        }

        public static int ColorUtilsCompanion() {
            return ImageBitmapConfig.IsEnabledMessageCompanion;
        }

        public static int ColorUtils() {
            return ImageBitmapConfig.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ ImageBitmapConfig(int i) {
        this.IsEnabledMessageCompanion = i;
    }

    public final String toString() {
        int i = this.IsEnabledMessageCompanion;
        if (i == FlutterError) {
            return "Argb8888";
        }
        if (i == ColorUtils) {
            return "Alpha8";
        }
        if (i == WakelockPlusApi) {
            return "Rgb565";
        }
        if (i == IsEnabledMessageCompanion) {
            return "F16";
        }
        return i == IsEnabledMessage ? "Gpu" : "Unknown";
    }

    public static boolean FlutterError(int i, Object obj) {
        return (obj instanceof ImageBitmapConfig) && i == ((ImageBitmapConfig) obj).IsEnabledMessageCompanion;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ImageBitmapConfig) && this.IsEnabledMessageCompanion == ((ImageBitmapConfig) obj).IsEnabledMessageCompanion;
    }

    public static final /* synthetic */ ImageBitmapConfig IsEnabledMessage(int i) {
        return new ImageBitmapConfig(i);
    }
}
