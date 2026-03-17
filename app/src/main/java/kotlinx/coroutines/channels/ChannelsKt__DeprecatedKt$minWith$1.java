package kotlinx.coroutines.channels;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "minWith", ColorUtilsCompanion = "Deprecated.kt", FlutterError = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", IsEnabledMessage = {0, 0, 0, 1, 1, 1, 1}, IsEnabledMessageCompanion = {434, 436}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, ToggleMessageCompanion = {"comparator", "$this$consume$iv", "iterator", "comparator", "$this$consume$iv", "iterator", "min"})
final class ChannelsKt__DeprecatedKt$minWith$1<E> extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    /* synthetic */ Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.ColorUtilsCompanion((ReceiveChannel) null, (Comparator) null, (Continuation) this);
    }

    ChannelsKt__DeprecatedKt$minWith$1(Continuation<? super ChannelsKt__DeprecatedKt$minWith$1> continuation) {
        super(continuation);
    }
}
