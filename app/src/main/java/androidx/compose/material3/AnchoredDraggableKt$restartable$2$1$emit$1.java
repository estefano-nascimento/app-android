package androidx.compose.material3;

import androidx.compose.material3.AnchoredDraggableKt$restartable$2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "AnchoredDraggable.kt", FlutterError = "androidx.compose.material3.AnchoredDraggableKt$restartable$2$1", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {738}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "latestInputs"})
final class AnchoredDraggableKt$restartable$2$1$emit$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ AnchoredDraggableKt$restartable$2.AnonymousClass1<T> WakelockPlusApi;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.WakelockPlusApi.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AnchoredDraggableKt$restartable$2$1$emit$1(AnchoredDraggableKt$restartable$2.AnonymousClass1<? super T> anonymousClass1, Continuation<? super AnchoredDraggableKt$restartable$2$1$emit$1> continuation) {
        super(continuation);
        this.WakelockPlusApi = anonymousClass1;
    }
}
