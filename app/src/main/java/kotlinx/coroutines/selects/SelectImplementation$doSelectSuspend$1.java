package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "doSelectSuspend", ColorUtilsCompanion = "Select.kt", FlutterError = "kotlinx.coroutines.selects.SelectImplementation", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {431, 434}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class SelectImplementation$doSelectSuspend$1 extends ContinuationImpl {
    int ColorUtilsCompanion;
    final /* synthetic */ SelectImplementation<R> FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.ColorUtilsCompanion(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectImplementation$doSelectSuspend$1(SelectImplementation<R> selectImplementation, Continuation<? super SelectImplementation$doSelectSuspend$1> continuation) {
        super(continuation);
        this.FlutterError = selectImplementation;
    }
}
