package androidx.compose.foundation.interaction;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/interaction/PressInteraction;", "Landroidx/compose/foundation/interaction/Interaction;", "Cancel", "Press", "Release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface PressInteraction extends Interaction {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/interaction/PressInteraction$Press;", "Landroidx/compose/foundation/interaction/PressInteraction;", "Landroidx/compose/ui/geometry/Offset;", "p0", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "FlutterError", "J", "ColorUtilsCompanion", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Press implements PressInteraction {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final long ColorUtilsCompanion;

        private Press(long j) {
            this.ColorUtilsCompanion = j;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final long getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        public /* synthetic */ Press(long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(j);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/interaction/PressInteraction$Release;", "Landroidx/compose/foundation/interaction/PressInteraction;", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "p0", "<init>", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V", "ColorUtilsCompanion", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "FlutterError", "()Landroidx/compose/foundation/interaction/PressInteraction$Press;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Release implements PressInteraction {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Press IsEnabledMessageCompanion;

        public Release(Press press) {
            this.IsEnabledMessageCompanion = press;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final Press getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/interaction/PressInteraction$Cancel;", "Landroidx/compose/foundation/interaction/PressInteraction;", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "p0", "<init>", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V", "FlutterError", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "IsEnabledMessage", "()Landroidx/compose/foundation/interaction/PressInteraction$Press;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Cancel implements PressInteraction {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Press ColorUtilsCompanion;

        public Cancel(Press press) {
            this.ColorUtilsCompanion = press;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final Press getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }
}
