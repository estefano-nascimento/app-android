package kotlinx.coroutines.flow;

import android.os.Process;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "catchImpl", ColorUtilsCompanion = "Errors.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {156}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"fromDownstream"})
public final class FlowKt__ErrorsKt$catchImpl$1<T> extends ContinuationImpl {
    public static int IsEnabledMessage;
    public static int IsEnabledMessageCompanion;
    int ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;

    public static int ColorUtils() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 8088664;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int iMyUid = Process.myUid();
        IsEnabledMessage = iMyUid;
        return iMyUid;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return FlowKt.FlutterError((Flow) null, (FlowCollector) null, this);
    }

    FlowKt__ErrorsKt$catchImpl$1(Continuation<? super FlowKt__ErrorsKt$catchImpl$1> continuation) {
        super(continuation);
    }
}
