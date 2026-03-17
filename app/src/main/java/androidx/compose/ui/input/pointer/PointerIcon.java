package androidx.compose.ui.input.pointer;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerIcon;", "", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface PointerIcon {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtils;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerIcon$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/input/pointer/PointerIcon;", "FlutterError", "Landroidx/compose/ui/input/pointer/PointerIcon;", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtils = new Companion();
        private static final PointerIcon ColorUtilsCompanion = PointerIcon_androidKt.ColorUtilsCompanion();

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private static final PointerIcon IsEnabledMessage = PointerIcon_androidKt.IsEnabledMessageCompanion();

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private static final PointerIcon IsEnabledMessageCompanion = PointerIcon_androidKt.FlutterError();

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private static final PointerIcon ColorUtils = PointerIcon_androidKt.IsEnabledMessage();

        private Companion() {
        }

        public static PointerIcon IsEnabledMessageCompanion() {
            return ColorUtilsCompanion;
        }
    }
}
