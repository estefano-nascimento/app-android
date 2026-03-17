package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onTap$material3_release", ColorUtilsCompanion = "TimePicker.kt", FlutterError = "androidx.compose.material3.TimePickerState", IsEnabledMessage = {0, 0, 0, 0, 0, 1, 1}, IsEnabledMessageCompanion = {738, 746, 747, 750}, ToggleMessage = {"L$0", "F$0", "F$1", "F$2", "Z$0", "L$0", "L$1"}, ToggleMessageCompanion = {"this", "x", "y", "maxDist", "autoSwitchToMinute", "this", "targetValue"})
final class TimePickerState$onTap$1 extends ContinuationImpl {
    Object ColorUtils;
    float ColorUtilsCompanion;
    float FlutterError;
    float IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    int Messages_gKt;
    /* synthetic */ Object ToggleMessageCompanion;
    boolean WakelockPlusApi;
    final /* synthetic */ TimePickerState WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessageCompanion = obj;
        this.Messages_gKt |= Integer.MIN_VALUE;
        return this.WakelockPlusApiCompanion.ColorUtils(0.0f, 0.0f, 0.0f, false, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimePickerState$onTap$1(TimePickerState timePickerState, Continuation<? super TimePickerState$onTap$1> continuation) {
        super(continuation);
        this.WakelockPlusApiCompanion = timePickerState;
    }
}
