package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onPreFling-QWom1Mo", ColorUtilsCompanion = "Swipeable.kt", FlutterError = "androidx.compose.material.SwipeableKt$PreUpPostDownNestedScrollConnection$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {887}, ToggleMessage = {"J$0"}, ToggleMessageCompanion = {"available"})
final class SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ SwipeableKt$PreUpPostDownNestedScrollConnection$1 FlutterError;
    int IsEnabledMessage;
    long IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.FlutterError.ColorUtils(0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1(SwipeableKt$PreUpPostDownNestedScrollConnection$1 swipeableKt$PreUpPostDownNestedScrollConnection$1, Continuation<? super SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1> continuation) {
        super(continuation);
        this.FlutterError = swipeableKt$PreUpPostDownNestedScrollConnection$1;
    }
}
