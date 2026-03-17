package androidx.paging.multicast;

import androidx.paging.multicast.ChannelManager;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"T", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "p0", "Lkotlin/coroutines/Continuation;", "", "p1", "", "ColorUtils", "(Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "doDispatchValue", ColorUtilsCompanion = "ChannelManager.kt", FlutterError = "androidx.paging.multicast.ChannelManager$Actor", IsEnabledMessage = {0, 0, 1}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_AC4, 181}, ToggleMessage = {"L$0", "L$1", "L$0"}, ToggleMessageCompanion = {"this", "msg", "msg"})
final class ChannelManager$Actor$doDispatchValue$1 extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ ChannelManager.Actor IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.ColorUtils((ChannelManager.Message.Dispatch.Value) null, (Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelManager$Actor$doDispatchValue$1(ChannelManager.Actor actor, Continuation continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = actor;
    }
}
