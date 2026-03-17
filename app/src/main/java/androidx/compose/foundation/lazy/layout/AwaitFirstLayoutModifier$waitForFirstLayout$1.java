package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "waitForFirstLayout", ColorUtilsCompanion = "AwaitFirstLayoutModifier.kt", FlutterError = "androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {35}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "oldContinuation"})
final class AwaitFirstLayoutModifier$waitForFirstLayout$1 extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    final /* synthetic */ AwaitFirstLayoutModifier IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.FlutterError(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AwaitFirstLayoutModifier$waitForFirstLayout$1(AwaitFirstLayoutModifier awaitFirstLayoutModifier, Continuation<? super AwaitFirstLayoutModifier$waitForFirstLayout$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = awaitFirstLayoutModifier;
    }
}
