package com.adobe.marketing.mobile.services.ui.message;

import androidx.compose.animation.ExitTransition;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\r\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;", "", "Landroidx/compose/animation/ExitTransition;", "defaultExitTransition", "", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "acceptedGestures", "Lkotlin/Function1;", "", "onGestureDetected", "<init>", "(Landroidx/compose/animation/ExitTransition;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V", "getExitTransition$core_phoneRelease", "()Landroidx/compose/animation/ExitTransition;", "", "x", "y", "velocity", "onDragFinished$core_phoneRelease", "(FFF)V", "gesture", "onGesture$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;)V", "Ljava/util/Set;", "currentExitTransition", "Landroidx/compose/animation/ExitTransition;", "Lkotlin/jvm/functions/Function1;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GestureTracker {
    private static final int DRAG_THRESHOLD_OFFSET = 400;
    private static final int DRAG_THRESHOLD_VELOCITY = 300;
    private static final String LOG_SOURCE = "GestureTracker";
    private final Set<InAppMessageSettings.MessageGesture> acceptedGestures;
    private ExitTransition currentExitTransition;
    private final Function1<InAppMessageSettings.MessageGesture, Unit> onGestureDetected;

    /* JADX WARN: Multi-variable type inference failed */
    public GestureTracker(ExitTransition exitTransition, Set<? extends InAppMessageSettings.MessageGesture> set, Function1<? super InAppMessageSettings.MessageGesture, Unit> function1) {
        Intrinsics.checkNotNullParameter(exitTransition, "");
        Intrinsics.checkNotNullParameter(set, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.acceptedGestures = set;
        this.onGestureDetected = function1;
        this.currentExitTransition = exitTransition;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GestureTracker(ExitTransition exitTransition, Set set, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            ExitTransition.Companion companion = ExitTransition.INSTANCE;
            exitTransition = ExitTransition.Companion.IsEnabledMessage();
        }
        this(exitTransition, (i & 2) != 0 ? SetsKt.emptySet() : set, function1);
    }

    public final void onDragFinished$core_phoneRelease(float x2, float y, float velocity) {
        InAppMessageSettings.MessageGesture messageGesture = null;
        if (Math.abs(x2) > Math.abs(y)) {
            if (x2 > 0.0f && Math.abs(velocity) > 300.0f && Math.abs(x2) > 400.0f) {
                messageGesture = InAppMessageSettings.MessageGesture.SWIPE_RIGHT;
            } else if (x2 < 0.0f && Math.abs(velocity) > 300.0f && Math.abs(x2) > 400.0f) {
                messageGesture = InAppMessageSettings.MessageGesture.SWIPE_LEFT;
            }
        } else if (y > 0.0f && Math.abs(velocity) > 300.0f && Math.abs(y) > 400.0f) {
            messageGesture = InAppMessageSettings.MessageGesture.SWIPE_DOWN;
        } else if (y < 0.0f && Math.abs(velocity) > 300.0f && Math.abs(y) > 400.0f) {
            messageGesture = InAppMessageSettings.MessageGesture.SWIPE_UP;
        }
        if (messageGesture != null) {
            StringBuilder sb = new StringBuilder("Gesture detected: ");
            sb.append(messageGesture);
            sb.append(" with ");
            sb.append(x2);
            sb.append(", ");
            sb.append(y);
            sb.append(", ");
            sb.append(velocity);
            Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, sb.toString(), new Object[0]);
            onGesture$core_phoneRelease(messageGesture);
        }
    }

    public final void onGesture$core_phoneRelease(InAppMessageSettings.MessageGesture gesture) {
        Intrinsics.checkNotNullParameter(gesture, "");
        StringBuilder sb = new StringBuilder("Gesture detected: ");
        sb.append(gesture);
        Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, sb.toString(), new Object[0]);
        if (this.acceptedGestures.contains(gesture)) {
            this.currentExitTransition = MessageAnimationMapper.INSTANCE.getExitTransitionFor(gesture);
            this.onGestureDetected.invoke(gesture);
        }
    }

    /* JADX INFO: renamed from: getExitTransition$core_phoneRelease, reason: from getter */
    public final ExitTransition getCurrentExitTransition() {
        return this.currentExitTransition;
    }
}
