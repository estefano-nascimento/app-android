package androidx.compose.ui.input.nestedscroll;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onPreFling-QWom1Mo", ColorUtilsCompanion = "NestedScrollNode.kt", FlutterError = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", IsEnabledMessage = {0, 0, 1}, IsEnabledMessageCompanion = {98, 99}, ToggleMessage = {"L$0", "J$0", "J$0"}, ToggleMessageCompanion = {"this", "available", "parentPreConsumed"})
final class NestedScrollNode$onPreFling$1 extends ContinuationImpl {
    long ColorUtils;
    final /* synthetic */ NestedScrollNode ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.ColorUtils(0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NestedScrollNode$onPreFling$1(NestedScrollNode nestedScrollNode, Continuation<? super NestedScrollNode$onPreFling$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = nestedScrollNode;
    }
}
