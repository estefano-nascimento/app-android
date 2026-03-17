package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
@DebugMetadata(ColorUtils = "whileSelect", ColorUtilsCompanion = "WhileSelect.kt", FlutterError = "kotlinx.coroutines.selects.WhileSelectKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {41}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"builder"})
final class WhileSelectKt$whileSelect$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return WhileSelectKt.IsEnabledMessageCompanion(null, this);
    }

    WhileSelectKt$whileSelect$1(Continuation<? super WhileSelectKt$whileSelect$1> continuation) {
        super(continuation);
    }
}
