package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emitExit", ColorUtilsCompanion = "Hoverable.kt", FlutterError = "androidx.compose.foundation.HoverableNode", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {116}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class HoverableNode$emitExit$1 extends ContinuationImpl {
    Object ColorUtils;
    final /* synthetic */ HoverableNode ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.IsEnabledMessage(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HoverableNode$emitExit$1(HoverableNode hoverableNode, Continuation<? super HoverableNode$emitExit$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = hoverableNode;
    }
}
