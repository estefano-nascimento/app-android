package androidx.paging.multicast;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/coroutines/Continuation;", "", "p0", "", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "close", ColorUtilsCompanion = "StoreRealActor.kt", FlutterError = "androidx.paging.multicast.StoreRealActor", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {74, 76}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class StoreRealActor$close$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    Object FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ StoreRealActor IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreRealActor$close$1(StoreRealActor storeRealActor, Continuation continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = storeRealActor;
    }
}
