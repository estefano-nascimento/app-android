package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(ColorUtils = "readObject", ColorUtilsCompanion = "JsonTreeReader.kt", FlutterError = "kotlinx.serialization.json.internal.JsonTreeReader", IsEnabledMessage = {0, 0, 0, 0}, IsEnabledMessageCompanion = {23}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3"}, ToggleMessageCompanion = {"$this$readObject", "this_$iv", "result$iv", "key$iv"})
final class JsonTreeReader$readObject$2 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ JsonTreeReader ToggleMessageCompanion;
    /* synthetic */ Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return JsonTreeReader.FlutterError(this.ToggleMessageCompanion, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JsonTreeReader$readObject$2(JsonTreeReader jsonTreeReader, Continuation<? super JsonTreeReader$readObject$2> continuation) {
        super(continuation);
        this.ToggleMessageCompanion = jsonTreeReader;
    }
}
