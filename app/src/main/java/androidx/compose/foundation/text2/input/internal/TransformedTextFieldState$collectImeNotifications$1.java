package androidx.compose.foundation.text2.input.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "collectImeNotifications", ColorUtilsCompanion = "TransformedTextFieldState.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.TransformedTextFieldState", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {394}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "notifyImeListener"})
final class TransformedTextFieldState$collectImeNotifications$1 extends ContinuationImpl {
    final /* synthetic */ TransformedTextFieldState ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.ColorUtils.IsEnabledMessageCompanion(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransformedTextFieldState$collectImeNotifications$1(TransformedTextFieldState transformedTextFieldState, Continuation<? super TransformedTextFieldState$collectImeNotifications$1> continuation) {
        super(continuation);
        this.ColorUtils = transformedTextFieldState;
    }
}
