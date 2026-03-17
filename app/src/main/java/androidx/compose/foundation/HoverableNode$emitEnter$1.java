package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emitEnter", ColorUtilsCompanion = "Hoverable.kt", FlutterError = "androidx.compose.foundation.HoverableNode", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {108}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "interaction"})
final class HoverableNode$emitEnter$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ HoverableNode FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.FlutterError.FlutterError(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HoverableNode$emitEnter$1(HoverableNode hoverableNode, Continuation<? super HoverableNode$emitEnter$1> continuation) {
        super(continuation);
        this.FlutterError = hoverableNode;
    }
}
