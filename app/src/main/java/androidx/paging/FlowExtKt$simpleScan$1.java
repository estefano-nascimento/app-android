package androidx.paging;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/flow/FlowCollector;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "FlowExt.kt", FlutterError = "androidx.paging.FlowExtKt$simpleScan$1", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {42, 102}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"$this$flow", "accumulator"})
final class FlowExtKt$simpleScan$1<R> extends SuspendLambda implements Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow $ColorUtilsCompanion;
    final /* synthetic */ Function3 $IsEnabledMessage;
    final /* synthetic */ Object $IsEnabledMessageCompanion;
    Object ColorUtils;
    int FlutterError;
    private /* synthetic */ Object WakelockPlusApiCompanion;

    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        FlowCollector flowCollector;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector2 = (FlowCollector) this.WakelockPlusApiCompanion;
            objectRef = new Ref.ObjectRef();
            objectRef.element = this.$IsEnabledMessageCompanion;
            T t = objectRef.element;
            this.WakelockPlusApiCompanion = flowCollector2;
            this.ColorUtils = objectRef;
            this.FlutterError = 1;
            if (flowCollector2.emit(t, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowCollector = flowCollector2;
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.ColorUtils;
            flowCollector = (FlowCollector) this.WakelockPlusApiCompanion;
            ResultKt.throwOnFailure(obj);
        }
        Flow flow = this.$ColorUtilsCompanion;
        FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1 flowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1 = new FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1(this, flowCollector, objectRef);
        this.WakelockPlusApiCompanion = null;
        this.ColorUtils = null;
        this.FlutterError = 2;
        if (flow.collect(flowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((FlowExtKt$simpleScan$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        FlowExtKt$simpleScan$1 flowExtKt$simpleScan$1 = new FlowExtKt$simpleScan$1(this.$ColorUtilsCompanion, this.$IsEnabledMessageCompanion, this.$IsEnabledMessage, continuation);
        flowExtKt$simpleScan$1.WakelockPlusApiCompanion = obj;
        return flowExtKt$simpleScan$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowExtKt$simpleScan$1(Flow flow, Object obj, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$ColorUtilsCompanion = flow;
        this.$IsEnabledMessageCompanion = obj;
        this.$IsEnabledMessage = function3;
    }
}
