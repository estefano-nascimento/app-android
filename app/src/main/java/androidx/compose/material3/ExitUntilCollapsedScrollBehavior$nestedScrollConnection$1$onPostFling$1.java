package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onPostFling-RZ2iAVY", ColorUtilsCompanion = "AppBar.kt", FlutterError = "androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {2203, 2204}, ToggleMessage = {"L$0", "J$0"}, ToggleMessageCompanion = {"this", "available"})
final class ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 FlutterError;
    long IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.ColorUtils(0L, 0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1(ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 exitUntilCollapsedScrollBehavior$nestedScrollConnection$1, Continuation<? super ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1> continuation) {
        super(continuation);
        this.FlutterError = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1;
    }
}
