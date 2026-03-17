package androidx.paging;

import androidx.paging.PageEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u00002\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00022\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00050\u0003H\u0096@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "p0", "Landroidx/paging/PageEvent;", "p1", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "map", ColorUtilsCompanion = "PageEvent.kt", FlutterError = "androidx.paging.PageEvent$Insert", IsEnabledMessage = {0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {74}, ToggleMessage = {"L$0", "L$1", "L$3", "L$5", "L$7"}, ToggleMessageCompanion = {"transform", "this_$iv$iv", "destination$iv$iv$iv", "it", "destination$iv$iv"})
final class PageEvent$Insert$map$1 extends ContinuationImpl {
    Object ArtificialStackFrames;
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    Object Messages_gKt;
    Object ToggleMessage;
    Object ToggleMessageCompanion;
    Object WakelockPlusApi;
    /* synthetic */ Object WakelockPlusApiCodec;
    Object WakelockPlusApiCompanion;
    final /* synthetic */ PageEvent.Insert WakelockPlusApiCompanionExternalSyntheticLambda0;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCodec = obj;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= Integer.MIN_VALUE;
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PageEvent$Insert$map$1(PageEvent.Insert insert, Continuation continuation) {
        super(continuation);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = insert;
    }
}
