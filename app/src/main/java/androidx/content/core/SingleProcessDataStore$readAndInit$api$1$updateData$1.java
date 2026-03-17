package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(ColorUtils = "updateData", ColorUtilsCompanion = "SingleProcessDataStore.kt", FlutterError = "androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1", IsEnabledMessage = {0, 0, 1, 2, 2}, IsEnabledMessageCompanion = {503, 337, 339}, ToggleMessage = {"L$0", "L$1", "L$0", "L$0", "L$2"}, ToggleMessageCompanion = {"transform", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "newData"})
final class SingleProcessDataStore$readAndInit$api$1$updateData$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    /* synthetic */ Object Messages_gKt;
    int ToggleMessageCompanion;
    final /* synthetic */ SingleProcessDataStore$readAndInit$api$1 WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.Messages_gKt = obj;
        this.ToggleMessageCompanion |= Integer.MIN_VALUE;
        return this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$readAndInit$api$1$updateData$1(SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$1, Continuation<? super SingleProcessDataStore$readAndInit$api$1$updateData$1> continuation) {
        super(continuation);
        this.WakelockPlusApiCompanion = singleProcessDataStore$readAndInit$api$1;
    }
}
