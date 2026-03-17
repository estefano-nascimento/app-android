package androidx.paging.rxjava2;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@"}, d2 = {"", "Key", "Value", "Landroidx/paging/LoadType;", "loadType", "Landroidx/paging/PagingState;", "state", "Lkotlin/coroutines/Continuation;", "Landroidx/paging/RemoteMediator$MediatorResult;", "continuation", "load"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "load", ColorUtilsCompanion = "RxRemoteMediator.kt", FlutterError = "androidx.paging.rxjava2.RxRemoteMediator", IsEnabledMessage = {}, IsEnabledMessageCompanion = {93}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class RxRemoteMediator$load$1 extends ContinuationImpl {
    int ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ RxRemoteMediator IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.IsEnabledMessage();
    }
}
