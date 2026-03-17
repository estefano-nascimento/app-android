package kotlinx.coroutines.flow;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"kotlinx/coroutines/flow/FlowKt__BuildersKt", "kotlinx/coroutines/flow/FlowKt__ChannelsKt", "kotlinx/coroutines/flow/FlowKt__CollectKt", "kotlinx/coroutines/flow/FlowKt__CollectionKt", "kotlinx/coroutines/flow/FlowKt__ContextKt", "kotlinx/coroutines/flow/FlowKt__CountKt", "kotlinx/coroutines/flow/FlowKt__DelayKt", "kotlinx/coroutines/flow/FlowKt__DistinctKt", "kotlinx/coroutines/flow/FlowKt__EmittersKt", "kotlinx/coroutines/flow/FlowKt__ErrorsKt", "kotlinx/coroutines/flow/FlowKt__LimitKt", "kotlinx/coroutines/flow/FlowKt__MergeKt", "kotlinx/coroutines/flow/FlowKt__MigrationKt", "kotlinx/coroutines/flow/FlowKt__ReduceKt", "kotlinx/coroutines/flow/FlowKt__ShareKt", "kotlinx/coroutines/flow/FlowKt__TransformKt", "kotlinx/coroutines/flow/FlowKt__ZipKt"}, k = 4, mv = {1, 8, 0}, xi = 48)
public final class FlowKt {
    public static final <T, C extends Collection<? super T>> Object ColorUtils(Flow<? extends T> flow, C c, Continuation<? super C> continuation) {
        return FlowKt__CollectionKt.ColorUtils(flow, c, continuation);
    }

    public static final <T> Object ColorUtils(Flow<? extends T> flow, Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.ColorUtils(flow, continuation);
    }

    public static final <T> Object ColorUtils(FlowCollector<? super T> flowCollector, Flow<? extends T> flow, Continuation<? super Unit> continuation) {
        return FlowKt__CollectKt.ColorUtils(flowCollector, flow, continuation);
    }

    public static final <T> Flow<T> ColorUtils(Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return FlowKt__BuildersKt.ColorUtils(function2);
    }

    public static final <T> Flow<T> ColorUtils(Flow<? extends Flow<? extends T>> flow) {
        return FlowKt__MergeKt.ColorUtils(flow);
    }

    public static final <T, R> Flow<R> ColorUtils(Flow<? extends T> flow, R r, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return FlowKt__TransformKt.ColorUtils(flow, r, function3);
    }

    public static final <T> Flow<T> ColorUtils(Flow<? extends T> flow, CoroutineContext coroutineContext) {
        return FlowKt__ContextKt.ColorUtils(flow, coroutineContext);
    }

    public static final <T> Flow<T> ColorUtils(Flow<? extends T> flow, Function2<? super T, ? super T, Boolean> function2) {
        return FlowKt__DistinctKt.ColorUtils(flow, function2);
    }

    public static final <T> Flow<T> ColorUtils(Flow<? extends T> flow, Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return FlowKt__ErrorsKt.ColorUtils(flow, function3);
    }

    public static final Object ColorUtilsCompanion(Flow<?> flow, Continuation<? super Unit> continuation) {
        return FlowKt__CollectKt.ColorUtilsCompanion(flow, continuation);
    }

    public static final <T> Object ColorUtilsCompanion(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        return FlowKt__CollectKt.ColorUtilsCompanion(flow, function2, continuation);
    }

    public static final <S, T extends S> Object ColorUtilsCompanion(Flow<? extends T> flow, Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> function3, Continuation<? super S> continuation) {
        return FlowKt__ReduceKt.ColorUtilsCompanion(flow, function3, continuation);
    }

    public static final <T> Flow<T> ColorUtilsCompanion(Flow<? extends T> flow) {
        return FlowKt__DistinctKt.ColorUtilsCompanion(flow);
    }

    public static final <T, R> Flow<R> ColorUtilsCompanion(Flow<? extends T> flow, R r, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return FlowKt__TransformKt.ColorUtilsCompanion(flow, r, function3);
    }

    public static final <T, R> Flow<R> ColorUtilsCompanion(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return FlowKt__MergeKt.ColorUtilsCompanion(flow, function2);
    }

    public static final <T> Flow<T> ColorUtilsCompanion(Flow<? extends T> flow, Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return FlowKt__EmittersKt.ColorUtilsCompanion(flow, function3);
    }

    public static final <T> Flow<T> ColorUtilsCompanion(T... tArr) {
        return FlowKt__BuildersKt.ColorUtilsCompanion(tArr);
    }

    public static final <T> Object FlutterError(Flow<? extends T> flow, Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.FlutterError(flow, continuation);
    }

    public static final <T> Object FlutterError(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super Integer> continuation) {
        return FlowKt__CountKt.FlutterError(flow, function2, continuation);
    }

    public static final <T> Object FlutterError(Flow<? extends T> flow, FlowCollector<? super T> flowCollector, Continuation<? super Throwable> continuation) {
        return FlowKt__ErrorsKt.FlutterError(flow, flowCollector, continuation);
    }

    public static final <T> ReceiveChannel<T> FlutterError(Flow<? extends T> flow, CoroutineScope coroutineScope) {
        return FlowKt__ChannelsKt.FlutterError(flow, coroutineScope);
    }

    public static final <T> Flow<T> FlutterError(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return FlowKt__BuildersKt.FlutterError(function2);
    }

    public static final <T> Flow<T> FlutterError(Flow<? extends T> flow) {
        return FlowKt__TransformKt.FlutterError(flow);
    }

    public static final <T> Flow<T> FlutterError(Flow<? extends T> flow, int i) {
        return FlowKt__LimitKt.FlutterError(flow, i);
    }

    public static final <T> Flow<T> FlutterError(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return FlowKt__LimitKt.FlutterError(flow, function2);
    }

    public static final <T, R> Flow<R> FlutterError(Flow<? extends T> flow, Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return FlowKt__MergeKt.FlutterError(flow, function3);
    }

    public static final <T> StateFlow<T> FlutterError(Flow<? extends T> flow, CoroutineScope coroutineScope, SharingStarted sharingStarted, T t) {
        return FlowKt__ShareKt.FlutterError(flow, coroutineScope, sharingStarted, t);
    }

    public static final <T> Object IsEnabledMessage(Flow<? extends T> flow, Continuation<? super Integer> continuation) {
        return FlowKt__CountKt.IsEnabledMessage(flow, continuation);
    }

    public static final <T> Object IsEnabledMessage(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.IsEnabledMessage(flow, function2, continuation);
    }

    public static final <T> Job IsEnabledMessage(Flow<? extends T> flow, CoroutineScope coroutineScope) {
        return FlowKt__CollectKt.IsEnabledMessage(flow, coroutineScope);
    }

    public static final <T> Flow<T> IsEnabledMessage(T t) {
        return FlowKt__BuildersKt.IsEnabledMessage(t);
    }

    public static final <T> Flow<T> IsEnabledMessage(Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return FlowKt__BuildersKt.IsEnabledMessage((Function2) function2);
    }

    public static final <T> Flow<T> IsEnabledMessage(ReceiveChannel<? extends T> receiveChannel) {
        return FlowKt__ChannelsKt.IsEnabledMessage(receiveChannel);
    }

    public static final <T> Flow<IndexedValue<T>> IsEnabledMessage(Flow<? extends T> flow) {
        return FlowKt__TransformKt.IsEnabledMessage(flow);
    }

    public static final <T> Flow<T> IsEnabledMessage(Flow<? extends T> flow, int i, BufferOverflow bufferOverflow) {
        return FlowKt__ContextKt.IsEnabledMessage(flow, i, bufferOverflow);
    }

    public static final <T> Flow<T> IsEnabledMessage(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return FlowKt__TransformKt.IsEnabledMessage(flow, function2);
    }

    public static final <T> StateFlow<T> IsEnabledMessage(MutableStateFlow<T> mutableStateFlow) {
        return FlowKt__ShareKt.IsEnabledMessage(mutableStateFlow);
    }

    public static final <T> Object IsEnabledMessageCompanion(Flow<? extends T> flow, Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.IsEnabledMessageCompanion(flow, continuation);
    }

    public static final <T> Object IsEnabledMessageCompanion(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.IsEnabledMessageCompanion(flow, function2, continuation);
    }

    public static final <T> Object IsEnabledMessageCompanion(FlowCollector<? super T> flowCollector, ReceiveChannel<? extends T> receiveChannel, Continuation<? super Unit> continuation) {
        return FlowKt__ChannelsKt.IsEnabledMessageCompanion(flowCollector, receiveChannel, continuation);
    }

    public static final ReceiveChannel<Unit> IsEnabledMessageCompanion(CoroutineScope coroutineScope, long j, long j2) {
        return FlowKt__DelayKt.IsEnabledMessageCompanion(coroutineScope, j, j2);
    }

    public static final <T> Flow<T> IsEnabledMessageCompanion(Flow<? extends T> flow) {
        return FlowKt__ContextKt.IsEnabledMessageCompanion(flow);
    }

    public static final <T> Flow<T> IsEnabledMessageCompanion(Flow<? extends T> flow, int i) {
        return FlowKt__LimitKt.IsEnabledMessageCompanion(flow, i);
    }

    public static final <T, R> Flow<R> IsEnabledMessageCompanion(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> function2) {
        return FlowKt__MergeKt.IsEnabledMessageCompanion(flow, function2);
    }

    public static final <T> SharedFlow<T> IsEnabledMessageCompanion(MutableSharedFlow<T> mutableSharedFlow) {
        return FlowKt__ShareKt.IsEnabledMessageCompanion(mutableSharedFlow);
    }

    public static final void IsEnabledMessageCompanion(FlowCollector<?> flowCollector) {
        FlowKt__EmittersKt.IsEnabledMessageCompanion(flowCollector);
    }

    public static final <T> Object Messages_gKt(Flow<? extends T> flow, Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.Messages_gKt(flow, continuation);
    }

    public static final <T> Flow<T> Messages_gKt(Flow<? extends T> flow, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return FlowKt__EmittersKt.Messages_gKt(flow, function2);
    }

    public static final <T> Object ToggleMessage(Flow<? extends T> flow, Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.ToggleMessage(flow, continuation);
    }

    public static final <T> Object WakelockPlusApiCompanion(Flow<? extends T> flow, Continuation<? super T> continuation) {
        return FlowKt__ReduceKt.WakelockPlusApiCompanion(flow, continuation);
    }
}
