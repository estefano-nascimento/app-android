package androidx.compose.ui.input.nestedscroll;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onPostFling-RZ2iAVY", ColorUtilsCompanion = "NestedScrollNode.kt", FlutterError = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", IsEnabledMessage = {0, 0, 0, 1}, IsEnabledMessageCompanion = {105, 106}, ToggleMessage = {"L$0", "J$0", "J$1", "J$0"}, ToggleMessageCompanion = {"this", "consumed", "available", "selfConsumed"})
final class NestedScrollNode$onPostFling$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    Object ColorUtilsCompanion;
    long FlutterError;
    int IsEnabledMessage;
    long IsEnabledMessageCompanion;
    final /* synthetic */ NestedScrollNode Messages_gKt;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.Messages_gKt.ColorUtils(0L, 0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NestedScrollNode$onPostFling$1(NestedScrollNode nestedScrollNode, Continuation<? super NestedScrollNode$onPostFling$1> continuation) {
        super(continuation);
        this.Messages_gKt = nestedScrollNode;
    }
}
