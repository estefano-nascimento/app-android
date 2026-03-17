package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0086@"}, d2 = {"", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "block", "continuation", "runInIsolation"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "runInIsolation", ColorUtilsCompanion = "SingleRunner.kt", FlutterError = "androidx.paging.SingleRunner", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {49}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class SingleRunner$runInIsolation$1 extends ContinuationImpl {
    int ColorUtils;
    final /* synthetic */ SingleRunner ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.IsEnabledMessage(0, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleRunner$runInIsolation$1(SingleRunner singleRunner, Continuation continuation) {
        super(continuation);
        this.ColorUtilsCompanion = singleRunner;
    }
}
