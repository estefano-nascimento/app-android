package retrofit2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00060\u0000j\u0002`\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lkotlin/coroutines/Continuation;", "", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
@DebugMetadata(ColorUtils = "suspendAndThrow", ColorUtilsCompanion = "KotlinExtensions.kt", FlutterError = "retrofit2.KotlinExtensions", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {113}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$suspendAndThrow"})
final class KotlinExtensions$suspendAndThrow$1 extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return KotlinExtensions.IsEnabledMessageCompanion((Exception) null, this);
    }

    KotlinExtensions$suspendAndThrow$1(Continuation continuation) {
        super(continuation);
    }
}
