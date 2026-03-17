package androidx.compose.material3;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animateToCurrent$material3_release", ColorUtilsCompanion = "TimePicker.kt", FlutterError = "androidx.compose.material3.TimePickerState", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {703, 704}, ToggleMessage = {"L$0", "F$0"}, ToggleMessageCompanion = {"this", TtmlNode.END})
final class TimePickerState$animateToCurrent$1 extends ContinuationImpl {
    float ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ TimePickerState FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.FlutterError.IsEnabledMessage(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimePickerState$animateToCurrent$1(TimePickerState timePickerState, Continuation<? super TimePickerState$animateToCurrent$1> continuation) {
        super(continuation);
        this.FlutterError = timePickerState;
    }
}
