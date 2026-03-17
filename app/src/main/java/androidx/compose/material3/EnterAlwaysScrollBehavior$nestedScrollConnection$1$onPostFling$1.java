package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onPostFling-RZ2iAVY", ColorUtilsCompanion = "AppBar.kt", FlutterError = "androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {2118, 2119}, ToggleMessage = {"L$0", "J$0"}, ToggleMessageCompanion = {"this", "available"})
final class EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 extends ContinuationImpl {
    Object ColorUtils;
    long ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ EnterAlwaysScrollBehavior$nestedScrollConnection$1 IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.ColorUtils(0L, 0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1(EnterAlwaysScrollBehavior$nestedScrollConnection$1 enterAlwaysScrollBehavior$nestedScrollConnection$1, Continuation<? super EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = enterAlwaysScrollBehavior$nestedScrollConnection$1;
    }
}
