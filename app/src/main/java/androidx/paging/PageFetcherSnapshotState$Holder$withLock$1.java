package androidx.paging;

import androidx.paging.PageFetcherSnapshotState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0001*\u00020\u0000\"\b\b\u0003\u0010\u0002*\u00020\u00002#\u0010\u0006\u001a\u001f\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00028\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00040\u0007H\u0086H¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "Key", "Value", "Lkotlin/Function1;", "Landroidx/paging/PageFetcherSnapshotState;", "Lkotlin/ParameterName;", "p0", "Lkotlin/coroutines/Continuation;", "p1", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "withLock", ColorUtilsCompanion = "PageFetcherSnapshotState.kt", FlutterError = "androidx.paging.PageFetcherSnapshotState$Holder", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {415}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "block", "$this$withLock$iv"})
public final class PageFetcherSnapshotState$Holder$withLock$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final /* synthetic */ PageFetcherSnapshotState.Holder WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.WakelockPlusApi.ColorUtilsCompanion(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcherSnapshotState$Holder$withLock$1(PageFetcherSnapshotState.Holder holder, Continuation continuation) {
        super(continuation);
        this.WakelockPlusApi = holder;
    }
}
