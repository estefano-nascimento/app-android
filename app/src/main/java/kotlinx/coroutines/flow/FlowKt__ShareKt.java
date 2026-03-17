package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlow;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"T", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/flow/MutableSharedFlow;)Lkotlinx/coroutines/flow/SharedFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "IsEnabledMessage", "(Lkotlinx/coroutines/flow/MutableStateFlow;)Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/CoroutineScope;", "p0", "Lkotlinx/coroutines/flow/SharingStarted;", "p1", "p2", "FlutterError", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/SharingStarted;Ljava/lang/Object;)Lkotlinx/coroutines/flow/StateFlow;"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class FlowKt__ShareKt {
    public static final <T> SharedFlow<T> IsEnabledMessageCompanion(MutableSharedFlow<T> mutableSharedFlow) {
        return new ReadonlySharedFlow(mutableSharedFlow);
    }

    public static final <T> StateFlow<T> IsEnabledMessage(MutableStateFlow<T> mutableStateFlow) {
        return new ReadonlyStateFlow(mutableStateFlow, null);
    }

    public static final <T> StateFlow<T> FlutterError(Flow<? extends T> flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, T t) {
        SharingConfig sharingConfig;
        ChannelFlow channelFlow;
        Flow<T> flowIsEnabledMessage;
        DebugKt.IsEnabledMessage();
        Channel.Companion companion = Channel.INSTANCE;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(1, Channel.Companion.FlutterError()) - 1;
        if ((flow instanceof ChannelFlow) && (flowIsEnabledMessage = (channelFlow = (ChannelFlow) flow).IsEnabledMessage()) != null) {
            int i = channelFlow.IsEnabledMessage;
            if (i == -3 || i == -2 || i == 0) {
                if (channelFlow.IsEnabledMessageCompanion != BufferOverflow.SUSPEND || channelFlow.IsEnabledMessage == 0) {
                    iCoerceAtLeast = 0;
                }
            } else {
                iCoerceAtLeast = channelFlow.IsEnabledMessage;
            }
            sharingConfig = new SharingConfig(flowIsEnabledMessage, iCoerceAtLeast, channelFlow.IsEnabledMessageCompanion, channelFlow.FlutterError);
        } else {
            sharingConfig = new SharingConfig(flow, iCoerceAtLeast, BufferOverflow.SUSPEND, EmptyCoroutineContext.INSTANCE);
        }
        MutableStateFlow mutableStateFlowIsEnabledMessage = StateFlowKt.IsEnabledMessage(t);
        CoroutineContext coroutineContext = sharingConfig.FlutterError;
        Flow<T> flow2 = sharingConfig.ColorUtils;
        MutableStateFlow mutableStateFlow = mutableStateFlowIsEnabledMessage;
        SharingStarted.Companion companion2 = SharingStarted.INSTANCE;
        return new ReadonlyStateFlow(mutableStateFlowIsEnabledMessage, BuildersKt.ColorUtilsCompanion(coroutineScope, coroutineContext, Intrinsics.areEqual(sharingStarted, SharingStarted.Companion.IsEnabledMessage()) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(sharingStarted, flow2, mutableStateFlow, t, null)));
    }
}
