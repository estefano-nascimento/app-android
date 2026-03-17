package androidx.content.core;

import androidx.content.core.SingleProcessDataStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(ColorUtils = "handleUpdate", ColorUtilsCompanion = "SingleProcessDataStore.kt", FlutterError = "androidx.datastore.core.SingleProcessDataStore", IsEnabledMessage = {1, 1}, IsEnabledMessageCompanion = {276, 281, 284}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"update", "$this$handleUpdate_u24lambda_u2d0"})
final class SingleProcessDataStore$handleUpdate$1 extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ SingleProcessDataStore<T> Messages_gKt;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.Messages_gKt.ColorUtils((SingleProcessDataStore.Message.Update) null, (Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$handleUpdate$1(SingleProcessDataStore<T> singleProcessDataStore, Continuation<? super SingleProcessDataStore$handleUpdate$1> continuation) {
        super(continuation);
        this.Messages_gKt = singleProcessDataStore;
    }
}
