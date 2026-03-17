package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(ColorUtils = "writeData$datastore_core", ColorUtilsCompanion = "SingleProcessDataStore.kt", FlutterError = "androidx.datastore.core.SingleProcessDataStore", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {426}, ToggleMessage = {"L$0", "L$1", "L$4"}, ToggleMessageCompanion = {"this", "scratchFile", "stream"})
final class SingleProcessDataStore$writeData$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    int Messages_gKt;
    /* synthetic */ Object ToggleMessageCompanion;
    final /* synthetic */ SingleProcessDataStore<T> WakelockPlusApiCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessageCompanion = obj;
        this.Messages_gKt |= Integer.MIN_VALUE;
        return this.WakelockPlusApiCompanion.ColorUtils((Object) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$writeData$1(SingleProcessDataStore<T> singleProcessDataStore, Continuation<? super SingleProcessDataStore$writeData$1> continuation) {
        super(continuation);
        this.WakelockPlusApiCompanion = singleProcessDataStore;
    }
}
