package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(ColorUtils = "readData", ColorUtilsCompanion = "SingleProcessDataStore.kt", FlutterError = "androidx.datastore.core.SingleProcessDataStore", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {381}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class SingleProcessDataStore$readData$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ SingleProcessDataStore<T> Messages_gKt;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.Messages_gKt.ColorUtilsCompanion(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$readData$1(SingleProcessDataStore<T> singleProcessDataStore, Continuation<? super SingleProcessDataStore$readData$1> continuation) {
        super(continuation);
        this.Messages_gKt = singleProcessDataStore;
    }
}
