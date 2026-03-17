package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "settleAppBar", ColorUtilsCompanion = "AppBar.kt", FlutterError = "androidx.compose.material3.AppBarKt", IsEnabledMessage = {0, 0, 0, 1}, IsEnabledMessageCompanion = {2241, 2257}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0"}, ToggleMessageCompanion = {"state", "snapAnimationSpec", "remainingVelocity", "remainingVelocity"})
final class AppBarKt$settleAppBar$1 extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return AppBarKt.ColorUtilsCompanion(null, 0.0f, null, null, this);
    }

    AppBarKt$settleAppBar$1(Continuation<? super AppBarKt$settleAppBar$1> continuation) {
        super(continuation);
    }
}
