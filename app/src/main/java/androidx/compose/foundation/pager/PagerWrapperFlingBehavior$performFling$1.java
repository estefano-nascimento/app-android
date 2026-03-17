package androidx.compose.foundation.pager;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "performFling", ColorUtilsCompanion = "Pager.kt", FlutterError = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", IsEnabledMessage = {}, IsEnabledMessageCompanion = {829}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PagerWrapperFlingBehavior$performFling$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ PagerWrapperFlingBehavior ColorUtilsCompanion;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion(null, 0.0f, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerWrapperFlingBehavior$performFling$1(PagerWrapperFlingBehavior pagerWrapperFlingBehavior, Continuation<? super PagerWrapperFlingBehavior$performFling$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = pagerWrapperFlingBehavior;
    }
}
