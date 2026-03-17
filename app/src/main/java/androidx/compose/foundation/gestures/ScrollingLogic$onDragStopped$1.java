package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onDragStopped-sF-c-tU", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.ScrollingLogic", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {820, 822}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"this", "this"})
final class ScrollingLogic$onDragStopped$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ ScrollingLogic IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.FlutterError(0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollingLogic$onDragStopped$1(ScrollingLogic scrollingLogic, Continuation<? super ScrollingLogic$onDragStopped$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = scrollingLogic;
    }
}
