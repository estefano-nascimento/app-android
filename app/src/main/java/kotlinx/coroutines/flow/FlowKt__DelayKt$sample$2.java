package kotlinx.coroutines.flow;

import com.google.android.gms.wallet.WalletConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/flow/FlowCollector;", "downstream", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Delay.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", IsEnabledMessage = {0, 0, 0, 0}, IsEnabledMessageCompanion = {WalletConstants.ERROR_CODE_UNKNOWN}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3"}, ToggleMessageCompanion = {"downstream", "values", "lastValue", "ticker"})
final class FlowKt__DelayKt$sample$2<T> extends SuspendLambda implements Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object> {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ Flow<T> ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    final /* synthetic */ long IsEnabledMessageCompanion;
    int ToggleMessageCompanion;
    private /* synthetic */ Object WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        ReceiveChannel receiveChannel;
        ReceiveChannel receiveChannelIsEnabledMessageCompanion$default;
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ToggleMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.WakelockPlusApi;
            FlowCollector flowCollector2 = (FlowCollector) this.ColorUtils;
            ReceiveChannel receiveChannelIsEnabledMessageCompanion = ProduceKt.IsEnabledMessageCompanion(coroutineScope, null, -1, new FlowKt__DelayKt$sample$2$values$1(this.ColorUtilsCompanion, null), 1);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            flowCollector = flowCollector2;
            receiveChannel = receiveChannelIsEnabledMessageCompanion;
            receiveChannelIsEnabledMessageCompanion$default = FlowKt__DelayKt.IsEnabledMessageCompanion$default(coroutineScope, this.IsEnabledMessageCompanion, 0L, 2, null);
            objectRef = objectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            receiveChannelIsEnabledMessageCompanion$default = (ReceiveChannel) this.FlutterError;
            objectRef = (Ref.ObjectRef) this.IsEnabledMessage;
            receiveChannel = (ReceiveChannel) this.ColorUtils;
            flowCollector = (FlowCollector) this.WakelockPlusApi;
            ResultKt.throwOnFailure(obj);
        }
        while (objectRef.element != NullSurrogateKt.ColorUtils) {
            SelectImplementation selectImplementation = new SelectImplementation(getContext());
            SelectImplementation selectImplementation2 = selectImplementation;
            selectImplementation2.IsEnabledMessageCompanion(receiveChannel.WakelockPlusApiCompanion(), new FlowKt__DelayKt$sample$2$1$1(objectRef, receiveChannelIsEnabledMessageCompanion$default, null));
            selectImplementation2.IsEnabledMessageCompanion(receiveChannelIsEnabledMessageCompanion$default.ToggleMessage(), new FlowKt__DelayKt$sample$2$1$2(objectRef, flowCollector, null));
            this.WakelockPlusApi = flowCollector;
            this.ColorUtils = receiveChannel;
            this.IsEnabledMessage = objectRef;
            this.FlutterError = receiveChannelIsEnabledMessageCompanion$default;
            this.ToggleMessageCompanion = 1;
            if (selectImplementation.IsEnabledMessage((Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj, Continuation<? super Unit> continuation) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, continuation);
        flowKt__DelayKt$sample$2.WakelockPlusApi = coroutineScope;
        flowKt__DelayKt$sample$2.ColorUtils = (FlowCollector) obj;
        return flowKt__DelayKt$sample$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    private FlowKt__DelayKt$sample$2(long j, Flow<? extends T> flow, Continuation<? super FlowKt__DelayKt$sample$2> continuation) {
        super(3, continuation);
        this.IsEnabledMessageCompanion = j;
        this.ColorUtilsCompanion = flow;
    }
}
