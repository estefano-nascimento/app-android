package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fJ'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "", "", "p0", "p1", "p2", "ColorUtils", "(FFF)F", "Landroidx/compose/animation/core/AnimationSpec;", "IsEnabledMessageCompanion", "()Landroidx/compose/animation/core/AnimationSpec;", "FlutterError", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface BringIntoViewSpec {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtilsCompanion;

    float ColorUtils(float p0, float p1, float p2);

    AnimationSpec<Float> IsEnabledMessageCompanion();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0007\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r"}, d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewSpec$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "FlutterError", "()Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "Landroidx/compose/animation/core/AnimationSpec;", "", "ColorUtils", "Landroidx/compose/animation/core/AnimationSpec;", "()Landroidx/compose/animation/core/AnimationSpec;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();
        private static final AnimationSpec<Float> ColorUtils = AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7);

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private static final BringIntoViewSpec FlutterError = new BringIntoViewSpec() { // from class: androidx.compose.foundation.gestures.BringIntoViewSpec$Companion$DefaultBringIntoViewSpec$1

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final AnimationSpec<Float> IsEnabledMessageCompanion;

            {
                BringIntoViewSpec.Companion companion = BringIntoViewSpec.Companion.ColorUtilsCompanion;
                this.IsEnabledMessageCompanion = BringIntoViewSpec.Companion.ColorUtils();
            }

            @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
            public final float ColorUtils(float p0, float p1, float p2) {
                float f = p1 + p0;
                if ((p0 >= 0.0f && f <= p2) || (p0 < 0.0f && f > p2)) {
                    return 0.0f;
                }
                float f2 = f - p2;
                return Math.abs(p0) >= Math.abs(f2) ? f2 : p0;
            }

            @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
            public final AnimationSpec<Float> IsEnabledMessageCompanion() {
                return this.IsEnabledMessageCompanion;
            }
        };

        private Companion() {
        }

        public static AnimationSpec<Float> ColorUtils() {
            return ColorUtils;
        }

        public static BringIntoViewSpec FlutterError() {
            return FlutterError;
        }
    }
}
