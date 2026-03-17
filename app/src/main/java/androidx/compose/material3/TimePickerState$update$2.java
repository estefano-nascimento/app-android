package androidx.compose.material3;

import androidx.compose.material3.Selection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TimePicker.kt", FlutterError = "androidx.compose.material3.TimePickerState$update$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {689, 691}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TimePickerState$update$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int ColorUtils;
    final /* synthetic */ TimePickerState ColorUtilsCompanion;
    final /* synthetic */ float FlutterError;
    final /* synthetic */ boolean IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iToggleMessageCompanion = this.ColorUtilsCompanion.ToggleMessageCompanion();
            Selection.Companion companion = Selection.INSTANCE;
            if (Selection.ColorUtils(iToggleMessageCompanion, Selection.Companion.ColorUtilsCompanion())) {
                this.ColorUtilsCompanion.WakelockPlusApi((TimePickerState.IsEnabledMessageCompanion(this.FlutterError) % 12) * 0.5235988f);
            } else if (this.IsEnabledMessage) {
                this.ColorUtilsCompanion.ToggleMessageCompanion((TimePickerState.IsEnabledMessage(this.FlutterError) - (TimePickerState.IsEnabledMessage(this.FlutterError) % 5)) * 0.10471976f);
            } else {
                this.ColorUtilsCompanion.ToggleMessageCompanion(TimePickerState.IsEnabledMessage(this.FlutterError) * 0.10471976f);
            }
            if (this.IsEnabledMessage) {
                this.ColorUtils = 1;
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion().ColorUtils(Boxing.boxFloat(this.ColorUtilsCompanion.ColorUtils()), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.ColorUtils = 2;
                if (this.ColorUtilsCompanion.IsEnabledMessageCompanion().ColorUtils(Boxing.boxFloat(TimePickerState.ColorUtils(this.FlutterError)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
        return ((TimePickerState$update$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TimePickerState$update$2(this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimePickerState$update$2(TimePickerState timePickerState, float f, boolean z, Continuation<? super TimePickerState$update$2> continuation) {
        super(1, continuation);
        this.ColorUtilsCompanion = timePickerState;
        this.FlutterError = f;
        this.IsEnabledMessage = z;
    }
}
