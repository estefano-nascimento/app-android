package androidx.compose.ui.input.nestedscroll;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "dispatchPreFling-QWom1Mo", ColorUtilsCompanion = "NestedScrollModifier.kt", FlutterError = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", IsEnabledMessage = {}, IsEnabledMessageCompanion = {206}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class NestedScrollDispatcher$dispatchPreFling$1 extends ContinuationImpl {
    final /* synthetic */ NestedScrollDispatcher ColorUtils;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtils.IsEnabledMessageCompanion(0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NestedScrollDispatcher$dispatchPreFling$1(NestedScrollDispatcher nestedScrollDispatcher, Continuation<? super NestedScrollDispatcher$dispatchPreFling$1> continuation) {
        super(continuation);
        this.ColorUtils = nestedScrollDispatcher;
    }
}
