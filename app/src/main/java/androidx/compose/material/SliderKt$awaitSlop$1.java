package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitSlop-8vUncbI", ColorUtilsCompanion = "Slider.kt", FlutterError = "androidx.compose.material.SliderKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {816}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"initialDelta"})
final class SliderKt$awaitSlop$1 extends ContinuationImpl {
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return SliderKt.IsEnabledMessageCompanion(null, 0L, 0, this);
    }

    SliderKt$awaitSlop$1(Continuation<? super SliderKt$awaitSlop$1> continuation) {
        super(continuation);
    }
}
