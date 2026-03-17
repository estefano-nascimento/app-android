package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Swipeable.kt", FlutterError = "androidx.compose.material.SwipeableState$snapTo$2", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {321}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class SwipeableState$snapTo$2$emit$1 extends ContinuationImpl {
    Object ColorUtils;
    final /* synthetic */ SwipeableState$snapTo$2<T> ColorUtilsCompanion;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SwipeableState$snapTo$2$emit$1(SwipeableState$snapTo$2<? super T> swipeableState$snapTo$2, Continuation<? super SwipeableState$snapTo$2$emit$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = swipeableState$snapTo$2;
    }
}
