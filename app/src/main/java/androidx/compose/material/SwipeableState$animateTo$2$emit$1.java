package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Swipeable.kt", FlutterError = "androidx.compose.material.SwipeableState$animateTo$2", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {340}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "anchors"})
final class SwipeableState$animateTo$2$emit$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ SwipeableState$animateTo$2<T> FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SwipeableState$animateTo$2$emit$1(SwipeableState$animateTo$2<? super T> swipeableState$animateTo$2, Continuation<? super SwipeableState$animateTo$2$emit$1> continuation) {
        super(continuation);
        this.FlutterError = swipeableState$animateTo$2;
    }
}
