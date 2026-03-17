package androidx.compose.foundation.relocation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "bringIntoView", ColorUtilsCompanion = "BringIntoViewRequester.kt", FlutterError = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", IsEnabledMessage = {0, 0, 0, 0}, IsEnabledMessageCompanion = {119}, ToggleMessage = {"L$0", "L$1", "I$0", "I$1"}, ToggleMessageCompanion = {"rect", "content$iv", "size$iv", "i$iv"})
final class BringIntoViewRequesterImpl$bringIntoView$1 extends ContinuationImpl {
    int ColorUtils;
    int ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    /* synthetic */ Object ToggleMessageCompanion;
    final /* synthetic */ BringIntoViewRequesterImpl WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.WakelockPlusApiCompanion.ColorUtilsCompanion(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BringIntoViewRequesterImpl$bringIntoView$1(BringIntoViewRequesterImpl bringIntoViewRequesterImpl, Continuation<? super BringIntoViewRequesterImpl$bringIntoView$1> continuation) {
        super(continuation);
        this.WakelockPlusApiCompanion = bringIntoViewRequesterImpl;
    }
}
