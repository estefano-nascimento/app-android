package androidx.paging.rxjava2;

import androidx.paging.RemoteMediator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0086@"}, d2 = {"", "Key", "Value", "Lkotlin/coroutines/Continuation;", "Landroidx/paging/RemoteMediator$InitializeAction;", "continuation", "initialize"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "initialize", ColorUtilsCompanion = "RxRemoteMediator.kt", FlutterError = "androidx.paging.rxjava2.RxRemoteMediator", IsEnabledMessage = {}, IsEnabledMessageCompanion = {97}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class RxRemoteMediator$initialize$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ RxRemoteMediator IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return RemoteMediator.IsEnabledMessageCompanion();
    }
}
