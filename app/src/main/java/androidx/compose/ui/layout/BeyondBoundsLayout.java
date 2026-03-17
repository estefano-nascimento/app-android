package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\u000b\fJ=\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0019\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005¢\u0006\u0002\b\u0007H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/BeyondBoundsLayout;", "", "T", "Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection;", "p0", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "Lkotlin/ExtensionFunctionType;", "p1", "IsEnabledMessageCompanion", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "BeyondBoundsScope", "LayoutDirection"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface BeyondBoundsLayout {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/BeyondBoundsLayout$BeyondBoundsScope;", "", "", "IsEnabledMessage", "()Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface BeyondBoundsScope {
        boolean IsEnabledMessage();
    }

    <T> T IsEnabledMessageCompanion(int p0, Function1<? super BeyondBoundsScope, ? extends T> p1);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u0088\u0001\u0007\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection;", "", "", "WakelockPlusApiCompanion", "I", "ColorUtils", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class LayoutDirection {

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final int ColorUtils;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final int ColorUtilsCompanion = 1;
        private static final int IsEnabledMessage = 2;
        private static final int FlutterError = 3;
        private static final int ToggleMessage = 4;
        private static final int IsEnabledMessageCompanion = 5;
        private static final int ColorUtils = 6;

        public static final boolean IsEnabledMessageCompanion(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/layout/BeyondBoundsLayout$LayoutDirection;", "IsEnabledMessageCompanion", "I", "ColorUtils", "()I", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError", "ToggleMessage", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static int IsEnabledMessage() {
                return LayoutDirection.ColorUtilsCompanion;
            }

            public static int ColorUtilsCompanion() {
                return LayoutDirection.IsEnabledMessage;
            }

            public static int FlutterError() {
                return LayoutDirection.FlutterError;
            }

            public static int Messages_gKt() {
                return LayoutDirection.ToggleMessage;
            }

            public static int ColorUtils() {
                return LayoutDirection.IsEnabledMessageCompanion;
            }

            public static int IsEnabledMessageCompanion() {
                return LayoutDirection.ColorUtils;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public final String toString() {
            int i = this.ColorUtils;
            if (i == ColorUtilsCompanion) {
                return "Before";
            }
            if (i == IsEnabledMessage) {
                return "After";
            }
            if (i == FlutterError) {
                return "Left";
            }
            if (i == ToggleMessage) {
                return "Right";
            }
            if (i == IsEnabledMessageCompanion) {
                return "Above";
            }
            return i == ColorUtils ? "Below" : "invalid LayoutDirection";
        }

        public final boolean equals(Object obj) {
            return (obj instanceof LayoutDirection) && this.ColorUtils == ((LayoutDirection) obj).ColorUtils;
        }
    }
}
