package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "settle", ColorUtilsCompanion = "TimePicker.kt", FlutterError = "androidx.compose.material3.TimePickerState", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {733, 734}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "targetValue"})
final class TimePickerState$settle$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ TimePickerState IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.FlutterError(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimePickerState$settle$1(TimePickerState timePickerState, Continuation<? super TimePickerState$settle$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = timePickerState;
    }
}
