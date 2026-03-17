package androidx.paging;

import androidx.paging.PageEvent;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0003H\u0096@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "p0", "Landroidx/paging/PageEvent;", "p1", "ColorUtils", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "filter", ColorUtilsCompanion = "PageEvent.kt", FlutterError = "androidx.paging.PageEvent$Insert", IsEnabledMessage = {0, 0, 0, 0, 0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {104}, ToggleMessage = {"L$0", "L$1", "L$3", "L$5", "L$6", "L$7", "L$9", "I$0", "I$1"}, ToggleMessageCompanion = {"predicate", "this_$iv$iv", "destination$iv$iv$iv", "it", "originalIndices", "data", "t", "index$iv", FirebaseAnalytics.Param.INDEX})
final class PageEvent$Insert$filter$1 extends ContinuationImpl {
    Object ArtificialStackFrames;
    Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ PageEvent.Insert ICustomTabsCallbackDefault;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    Object Messages_gKt;
    Object ToggleMessage;
    Object ToggleMessageCompanion;
    Object WakelockPlusApi;
    int WakelockPlusApiCodec;
    Object WakelockPlusApiCompanion;
    Object WakelockPlusApiCompanionExternalSyntheticLambda0;
    Object WakelockPlusApiCompanionExternalSyntheticLambda1;
    /* synthetic */ Object WakelockPlusApiCompanioncodec2;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCompanioncodec2 = obj;
        this.WakelockPlusApiCodec |= Integer.MIN_VALUE;
        return this.ICustomTabsCallbackDefault.ColorUtils(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PageEvent$Insert$filter$1(PageEvent.Insert insert, Continuation continuation) {
        super(continuation);
        this.ICustomTabsCallbackDefault = insert;
    }
}
