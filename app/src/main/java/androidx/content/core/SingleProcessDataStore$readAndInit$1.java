package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(ColorUtils = "readAndInit", ColorUtilsCompanion = "SingleProcessDataStore.kt", FlutterError = "androidx.datastore.core.SingleProcessDataStore", IsEnabledMessage = {0, 0, 1, 1, 1, 2}, IsEnabledMessageCompanion = {322, 348, 505}, ToggleMessage = {"L$1", "L$2", "L$1", "L$2", "L$3", "L$3"}, ToggleMessageCompanion = {"updateLock", "initData", "updateLock", "initData", "initializationComplete", "$this$withLock_u24default$iv"})
final class SingleProcessDataStore$readAndInit$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    Object Messages_gKt;
    /* synthetic */ Object ToggleMessageCompanion;
    int WakelockPlusApi;
    final /* synthetic */ SingleProcessDataStore<T> WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessageCompanion = obj;
        this.WakelockPlusApi |= Integer.MIN_VALUE;
        return this.WakelockPlusApiCompanion.ColorUtils(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$readAndInit$1(SingleProcessDataStore<T> singleProcessDataStore, Continuation<? super SingleProcessDataStore$readAndInit$1> continuation) {
        super(continuation);
        this.WakelockPlusApiCompanion = singleProcessDataStore;
    }
}
