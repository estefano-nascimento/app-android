package androidx.compose.foundation.interaction;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/interaction/DragInteraction;", "Landroidx/compose/foundation/interaction/Interaction;", "Cancel", "Start", "Stop"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface DragInteraction extends Interaction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/interaction/DragInteraction$Start;", "Landroidx/compose/foundation/interaction/DragInteraction;", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Start implements DragInteraction {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/interaction/DragInteraction$Stop;", "Landroidx/compose/foundation/interaction/DragInteraction;", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "p0", "<init>", "(Landroidx/compose/foundation/interaction/DragInteraction$Start;)V", "ColorUtilsCompanion", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "FlutterError", "()Landroidx/compose/foundation/interaction/DragInteraction$Start;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Stop implements DragInteraction {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Start FlutterError;

        public Stop(Start start) {
            this.FlutterError = start;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final Start getFlutterError() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/interaction/DragInteraction$Cancel;", "Landroidx/compose/foundation/interaction/DragInteraction;", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "p0", "<init>", "(Landroidx/compose/foundation/interaction/DragInteraction$Start;)V", "ColorUtils", "Landroidx/compose/foundation/interaction/DragInteraction$Start;", "IsEnabledMessage", "()Landroidx/compose/foundation/interaction/DragInteraction$Start;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Cancel implements DragInteraction {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Start ColorUtilsCompanion;

        public Cancel(Start start) {
            this.ColorUtilsCompanion = start;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final Start getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }
}
