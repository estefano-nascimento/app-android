package androidx.compose.material;

import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "processNewAnchors$material_release", ColorUtilsCompanion = "Swipeable.kt", FlutterError = "androidx.compose.material.SwipeableState", IsEnabledMessage = {1, 1, 1, 2, 2, 2}, IsEnabledMessageCompanion = {164, 188, 191}, ToggleMessage = {"L$0", "L$1", "F$0", "L$0", "L$1", "F$0"}, ToggleMessageCompanion = {"this", "newAnchors", "targetOffset", "this", "newAnchors", "targetOffset"})
final class SwipeableState$processNewAnchors$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    float FlutterError;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;
    final /* synthetic */ SwipeableState<T> WakelockPlusApi;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.WakelockPlusApi.ColorUtils((Map) null, (Map) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwipeableState$processNewAnchors$1(SwipeableState<T> swipeableState, Continuation<? super SwipeableState$processNewAnchors$1> continuation) {
        super(continuation);
        this.WakelockPlusApi = swipeableState;
    }
}
