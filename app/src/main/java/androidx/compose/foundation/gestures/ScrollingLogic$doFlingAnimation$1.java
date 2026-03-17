package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "doFlingAnimation-QWom1Mo", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.ScrollingLogic", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {831}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"result"})
final class ScrollingLogic$doFlingAnimation$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ ScrollingLogic IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion(0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollingLogic$doFlingAnimation$1(ScrollingLogic scrollingLogic, Continuation<? super ScrollingLogic$doFlingAnimation$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = scrollingLogic;
    }
}
