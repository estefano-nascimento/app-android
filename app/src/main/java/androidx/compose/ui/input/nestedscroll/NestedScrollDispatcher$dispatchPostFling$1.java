package androidx.compose.ui.input.nestedscroll;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "dispatchPostFling-RZ2iAVY", ColorUtilsCompanion = "NestedScrollModifier.kt", FlutterError = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", IsEnabledMessage = {}, IsEnabledMessageCompanion = {221}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class NestedScrollDispatcher$dispatchPostFling$1 extends ContinuationImpl {
    int ColorUtilsCompanion;
    final /* synthetic */ NestedScrollDispatcher FlutterError;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.FlutterError(0L, 0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NestedScrollDispatcher$dispatchPostFling$1(NestedScrollDispatcher nestedScrollDispatcher, Continuation<? super NestedScrollDispatcher$dispatchPostFling$1> continuation) {
        super(continuation);
        this.FlutterError = nestedScrollDispatcher;
    }
}
