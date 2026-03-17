package androidx.compose.ui;

import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bæ\u0080\u0001\u0018\u0000 \n2\u00020\u0001:\u0003\n\u000b\fJ*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/Alignment;", "", "Landroidx/compose/ui/unit/IntSize;", "p0", "p1", "Landroidx/compose/ui/unit/LayoutDirection;", "p2", "Landroidx/compose/ui/unit/IntOffset;", "FlutterError", "(JJLandroidx/compose/ui/unit/LayoutDirection;)J", "Companion", "Horizontal", "Vertical"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Alignment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtilsCompanion;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/Alignment$Horizontal;", "", "", "p0", "p1", "Landroidx/compose/ui/unit/LayoutDirection;", "p2", "IsEnabledMessage", "(IILandroidx/compose/ui/unit/LayoutDirection;)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Horizontal {
        int IsEnabledMessage(int p0, int p1, LayoutDirection p2);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/Alignment$Vertical;", "", "", "p0", "p1", "FlutterError", "(II)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Vertical {
        int FlutterError(int p0, int p1);
    }

    long FlutterError(long p0, long p1, LayoutDirection p2);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\fR\u001a\u0010\u000e\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\t\u0010\fR\u001a\u0010\u000b\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0011\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0010\u0010\fR\u001a\u0010\u0016\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0016\u0010\u0007R\u001a\u0010\u0013\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\u0007R\u001a\u0010\u001a\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0018\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0017\u0010\fR\u001a\u0010\u001b\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u0019\u0010\f"}, d2 = {"Landroidx/compose/ui/Alignment$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/Alignment$Vertical;", "ColorUtils", "Landroidx/compose/ui/Alignment$Vertical;", "()Landroidx/compose/ui/Alignment$Vertical;", "Landroidx/compose/ui/Alignment;", "IsEnabledMessage", "Landroidx/compose/ui/Alignment;", "ColorUtilsCompanion", "()Landroidx/compose/ui/Alignment;", "FlutterError", "IsEnabledMessageCompanion", "WakelockPlusApi", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Landroidx/compose/ui/Alignment$Horizontal;", "Messages_gKt", "Landroidx/compose/ui/Alignment$Horizontal;", "()Landroidx/compose/ui/Alignment$Horizontal;", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "CoroutineDebuggingKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();

        /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
        private static final Alignment WakelockPlusApiCodec = new BiasAlignment(-1.0f, -1.0f);

        /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
        private static final Alignment WakelockPlusApiCompanionExternalSyntheticLambda1 = new BiasAlignment(0.0f, -1.0f);

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
        private static final Alignment ArtificialStackFrames = new BiasAlignment(1.0f, -1.0f);

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private static final Alignment WakelockPlusApi = new BiasAlignment(-1.0f, 0.0f);

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private static final Alignment ColorUtilsCompanion = new BiasAlignment(0.0f, 0.0f);

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private static final Alignment WakelockPlusApiCompanion = new BiasAlignment(1.0f, 0.0f);
        private static final Alignment IsEnabledMessageCompanion = new BiasAlignment(-1.0f, 1.0f);
        private static final Alignment IsEnabledMessage = new BiasAlignment(0.0f, 1.0f);
        private static final Alignment FlutterError = new BiasAlignment(1.0f, 1.0f);
        private static final Vertical WakelockPlusApiCompanionExternalSyntheticLambda0 = new BiasAlignment.Vertical(-1.0f);

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private static final Vertical ToggleMessageCompanion = new BiasAlignment.Vertical(0.0f);
        private static final Vertical ColorUtils = new BiasAlignment.Vertical(1.0f);

        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
        private static final Horizontal WakelockPlusApiCompanioncodec2 = new BiasAlignment.Horizontal(-1.0f);

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private static final Horizontal ToggleMessage = new BiasAlignment.Horizontal(0.0f);

        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
        private static final Horizontal Messages_gKt = new BiasAlignment.Horizontal(1.0f);

        private Companion() {
        }

        public static Alignment WakelockPlusApiCompanionExternalSyntheticLambda0() {
            return WakelockPlusApiCodec;
        }

        public static Alignment WakelockPlusApiCompanioncodec2() {
            return ArtificialStackFrames;
        }

        public static Alignment WakelockPlusApiCodec() {
            return WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        public static Vertical WakelockPlusApiCompanionExternalSyntheticLambda1() {
            return WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        public static Horizontal ArtificialStackFrames() {
            return WakelockPlusApiCompanioncodec2;
        }

        public static Horizontal Messages_gKt() {
            return Messages_gKt;
        }

        public static Vertical ToggleMessage() {
            return ToggleMessageCompanion;
        }

        public static Alignment WakelockPlusApi() {
            return WakelockPlusApi;
        }

        public static Horizontal WakelockPlusApiCompanion() {
            return ToggleMessage;
        }

        public static Alignment ToggleMessageCompanion() {
            return WakelockPlusApiCompanion;
        }

        public static Alignment IsEnabledMessageCompanion() {
            return ColorUtilsCompanion;
        }

        public static Alignment IsEnabledMessage() {
            return IsEnabledMessageCompanion;
        }

        public static Alignment FlutterError() {
            return FlutterError;
        }

        public static Alignment ColorUtilsCompanion() {
            return IsEnabledMessage;
        }

        public static Vertical ColorUtils() {
            return ColorUtils;
        }
    }
}
