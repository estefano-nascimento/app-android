package androidx.compose.foundation.gestures;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Landroidx/compose/foundation/gestures/TransformEvent;", "", "<init>", "()V", "TransformDelta", "TransformStarted", "TransformStopped", "Landroidx/compose/foundation/gestures/TransformEvent$TransformDelta;", "Landroidx/compose/foundation/gestures/TransformEvent$TransformStarted;", "Landroidx/compose/foundation/gestures/TransformEvent$TransformStopped;"}, k = 1, mv = {1, 8, 0}, xi = 48)
abstract class TransformEvent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/TransformEvent$TransformStarted;", "Landroidx/compose/foundation/gestures/TransformEvent;", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class TransformStarted extends TransformEvent {
        public static final TransformStarted INSTANCE = new TransformStarted();

        private TransformStarted() {
            super(null);
        }
    }

    private TransformEvent() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/TransformEvent$TransformStopped;", "Landroidx/compose/foundation/gestures/TransformEvent;", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class TransformStopped extends TransformEvent {
        public static final TransformStopped INSTANCE = new TransformStopped();

        private TransformStopped() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\t\u0010\u000f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/gestures/TransformEvent$TransformDelta;", "Landroidx/compose/foundation/gestures/TransformEvent;", "", "p0", "Landroidx/compose/ui/geometry/Offset;", "p1", "p2", "<init>", "(FJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "IsEnabledMessage", "J", "IsEnabledMessageCompanion", "()J", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class TransformDelta extends TransformEvent {
        private final float ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float ColorUtils;
        private final long IsEnabledMessage;

        private TransformDelta(float f, long j, float f2) {
            super(null);
            this.ColorUtils = f;
            this.IsEnabledMessage = j;
            this.ColorUtilsCompanion = f2;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final long getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        public /* synthetic */ TransformDelta(float f, long j, float f2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, j, f2);
        }
    }

    public /* synthetic */ TransformEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
