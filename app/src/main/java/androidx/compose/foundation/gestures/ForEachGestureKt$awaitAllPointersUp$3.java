package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitAllPointersUp", ColorUtilsCompanion = "ForEachGesture.kt", FlutterError = "androidx.compose.foundation.gestures.ForEachGestureKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {86}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$awaitAllPointersUp"})
final class ForEachGestureKt$awaitAllPointersUp$3 extends ContinuationImpl {
    int ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return ForEachGestureKt.ColorUtils(null, this);
    }

    ForEachGestureKt$awaitAllPointersUp$3(Continuation<? super ForEachGestureKt$awaitAllPointersUp$3> continuation) {
        super(continuation);
    }
}
