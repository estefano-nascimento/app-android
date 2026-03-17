package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "settleAppBarBottom", ColorUtilsCompanion = "AppBar.kt", FlutterError = "androidx.compose.material3.AppBarKt", IsEnabledMessage = {0, 0, 0, 1}, IsEnabledMessageCompanion = {1578, 1594}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0"}, ToggleMessageCompanion = {"state", "snapAnimationSpec", "remainingVelocity", "remainingVelocity"})
final class AppBarKt$settleAppBarBottom$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return AppBarKt.IsEnabledMessage(null, 0.0f, null, null, this);
    }

    AppBarKt$settleAppBarBottom$1(Continuation<? super AppBarKt$settleAppBarBottom$1> continuation) {
        super(continuation);
    }
}
