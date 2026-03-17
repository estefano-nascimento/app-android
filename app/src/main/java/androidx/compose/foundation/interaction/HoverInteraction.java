package androidx.compose.foundation.interaction;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/interaction/HoverInteraction;", "Landroidx/compose/foundation/interaction/Interaction;", "Enter", "Exit"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface HoverInteraction extends Interaction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", "Landroidx/compose/foundation/interaction/HoverInteraction;", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Enter implements HoverInteraction {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/interaction/HoverInteraction$Exit;", "Landroidx/compose/foundation/interaction/HoverInteraction;", "Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", "p0", "<init>", "(Landroidx/compose/foundation/interaction/HoverInteraction$Enter;)V", "ColorUtilsCompanion", "Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", "ColorUtils", "()Landroidx/compose/foundation/interaction/HoverInteraction$Enter;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Exit implements HoverInteraction {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Enter ColorUtils;

        public Exit(Enter enter) {
            this.ColorUtils = enter;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final Enter getColorUtils() {
            return this.ColorUtils;
        }
    }
}
