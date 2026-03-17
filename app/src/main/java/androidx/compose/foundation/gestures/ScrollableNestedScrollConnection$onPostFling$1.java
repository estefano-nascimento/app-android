package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onPostFling-RZ2iAVY", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {934}, ToggleMessage = {"L$0", "J$0"}, ToggleMessageCompanion = {"this", "available"})
final class ScrollableNestedScrollConnection$onPostFling$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ ScrollableNestedScrollConnection ColorUtilsCompanion;
    long FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.ColorUtils(0L, 0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollableNestedScrollConnection$onPostFling$1(ScrollableNestedScrollConnection scrollableNestedScrollConnection, Continuation<? super ScrollableNestedScrollConnection$onPostFling$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = scrollableNestedScrollConnection;
    }
}
