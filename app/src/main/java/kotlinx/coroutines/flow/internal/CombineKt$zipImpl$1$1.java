package kotlinx.coroutines.flow.internal;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"T1", "T2", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Combine.kt", FlutterError = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {126}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"second"})
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FlowCollector<R> ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ Function3<T1, T2, Continuation<? super R>, Object> FlutterError;
    final /* synthetic */ Flow<T2> IsEnabledMessage;
    final /* synthetic */ Flow<T1> IsEnabledMessageCompanion;
    private /* synthetic */ Object ToggleMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, kotlinx.coroutines.channels.ReceiveChannel] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? IsEnabledMessageCompanion;
        ?? r0;
        CoroutineContext coroutineContext;
        Object objIsEnabledMessageCompanion;
        CoroutineContext coroutineContextPlus;
        ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0 = (ReceiveChannel) this.ToggleMessageCompanion;
                try {
                    ResultKt.throwOnFailure(obj);
                    coroutine_suspended = r0;
                } catch (AbortFlowException e) {
                    e = e;
                    FlowExceptions_commonKt.IsEnabledMessage(e, this.ColorUtils);
                    coroutine_suspended = r0;
                }
                coroutine_suspended.cancel(null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.ToggleMessageCompanion;
            IsEnabledMessageCompanion = ProduceKt.IsEnabledMessageCompanion(coroutineScope, null, 0, new CombineKt$zipImpl$1$1$second$1(this.IsEnabledMessage, null), 3);
            final CompletableJob completableJobIsEnabledMessage$default = JobKt__JobKt.IsEnabledMessage$default(null, 1, null);
            Intrinsics.checkNotNull(IsEnabledMessageCompanion, "");
            final FlowCollector flowCollector = this.ColorUtils;
            ((SendChannel) IsEnabledMessageCompanion).ColorUtilsCompanion((Function1<? super Throwable, Unit>) new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Throwable th) {
                    FlutterError(th);
                    return Unit.INSTANCE;
                }

                public final void FlutterError(Throwable th) {
                    if (completableJobIsEnabledMessage$default.isActive()) {
                        completableJobIsEnabledMessage$default.cancel((CancellationException) new AbortFlowException(flowCollector));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            });
            try {
                coroutineContext = coroutineScope.getCoroutineContext();
                objIsEnabledMessageCompanion = ThreadContextKt.IsEnabledMessageCompanion(coroutineContext);
                coroutineContextPlus = coroutineScope.getCoroutineContext().plus(completableJobIsEnabledMessage$default);
                this.ToggleMessageCompanion = IsEnabledMessageCompanion;
                this.ColorUtilsCompanion = 1;
            } catch (AbortFlowException e2) {
                e = e2;
                r0 = IsEnabledMessageCompanion;
                FlowExceptions_commonKt.IsEnabledMessage(e, this.ColorUtils);
                coroutine_suspended = r0;
            } catch (Throwable th) {
                th = th;
                IsEnabledMessageCompanion.cancel(null);
                throw th;
            }
            if (ChannelFlowKt.ColorUtilsCompanion(coroutineContextPlus, Unit.INSTANCE, ThreadContextKt.IsEnabledMessageCompanion(coroutineContextPlus), new AnonymousClass2(this.IsEnabledMessageCompanion, coroutineContext, objIsEnabledMessageCompanion, IsEnabledMessageCompanion, this.ColorUtils, this.FlutterError, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutine_suspended = IsEnabledMessageCompanion;
            coroutine_suspended.cancel(null);
            return Unit.INSTANCE;
            FlowExceptions_commonKt.IsEnabledMessage(e, this.ColorUtils);
            coroutine_suspended = r0;
            coroutine_suspended.cancel(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            IsEnabledMessageCompanion = coroutine_suspended;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@"}, d2 = {"T1", "T2", CoreConstants.Wrapper.Type.REACT_NATIVE, "", "it", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Combine.kt", FlutterError = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {127}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
        final /* synthetic */ Object ColorUtils;
        final /* synthetic */ ReceiveChannel<Object> ColorUtilsCompanion;
        final /* synthetic */ Flow<T1> FlutterError;
        final /* synthetic */ FlowCollector<R> IsEnabledMessage;
        final /* synthetic */ CoroutineContext IsEnabledMessageCompanion;
        final /* synthetic */ Function3<T1, T2, Continuation<? super R>, Object> ToggleMessage;
        int WakelockPlusApi;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", CoreConstants.Wrapper.Type.REACT_NATIVE, "p0", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ ReceiveChannel<Object> $ColorUtils;
            final /* synthetic */ FlowCollector<R> $ColorUtilsCompanion;
            final /* synthetic */ CoroutineContext $FlutterError;
            final /* synthetic */ Function3<T1, T2, Continuation<? super R>, Object> $IsEnabledMessage;
            final /* synthetic */ Object $IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@"}, d2 = {"T1", "T2", CoreConstants.Wrapper.Type.REACT_NATIVE, "", "it", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Combine.kt", FlutterError = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_AC3, 132, 132}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class C02851 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
                final /* synthetic */ FlowCollector<R> ColorUtils;
                Object ColorUtilsCompanion;
                final /* synthetic */ T1 FlutterError;
                final /* synthetic */ Function3<T1, T2, Continuation<? super R>, Object> IsEnabledMessage;
                final /* synthetic */ ReceiveChannel<Object> IsEnabledMessageCompanion;
                int WakelockPlusApiCompanion;

                /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[RETURN] */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
                    /*
                        r8 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r8.WakelockPlusApiCompanion
                        r2 = 0
                        r3 = 3
                        r4 = 2
                        r5 = 1
                        if (r1 == 0) goto L2e
                        if (r1 == r5) goto L26
                        if (r1 == r4) goto L1e
                        if (r1 != r3) goto L16
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto L75
                    L16:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r0)
                        throw r9
                    L1e:
                        java.lang.Object r1 = r8.ColorUtilsCompanion
                        kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto L67
                    L26:
                        kotlin.ResultKt.throwOnFailure(r9)
                        kotlinx.coroutines.channels.ChannelResult r9 = (kotlinx.coroutines.channels.ChannelResult) r9
                        java.lang.Object r9 = r9.ColorUtils
                        goto L3f
                    L2e:
                        kotlin.ResultKt.throwOnFailure(r9)
                        kotlinx.coroutines.channels.ReceiveChannel<java.lang.Object> r9 = r8.IsEnabledMessageCompanion
                        r1 = r8
                        kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                        r8.WakelockPlusApiCompanion = r5
                        java.lang.Object r9 = r9.IsEnabledMessageCompanion(r1)
                        if (r9 != r0) goto L3f
                        return r0
                    L3f:
                        kotlinx.coroutines.flow.FlowCollector<R> r1 = r8.ColorUtils
                        boolean r5 = r9 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
                        if (r5 == 0) goto L53
                        java.lang.Throwable r9 = kotlinx.coroutines.channels.ChannelResult.FlutterError(r9)
                        if (r9 != 0) goto L52
                        kotlinx.coroutines.flow.internal.AbortFlowException r9 = new kotlinx.coroutines.flow.internal.AbortFlowException
                        r9.<init>(r1)
                        java.lang.Throwable r9 = (java.lang.Throwable) r9
                    L52:
                        throw r9
                    L53:
                        kotlin.jvm.functions.Function3<T1, T2, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r5 = r8.IsEnabledMessage
                        T1 r6 = r8.FlutterError
                        kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.flow.internal.NullSurrogateKt.IsEnabledMessage
                        if (r9 != r7) goto L5c
                        r9 = r2
                    L5c:
                        r8.ColorUtilsCompanion = r1
                        r8.WakelockPlusApiCompanion = r4
                        java.lang.Object r9 = r5.invoke(r6, r9, r8)
                        if (r9 != r0) goto L67
                        return r0
                    L67:
                        r4 = r8
                        kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                        r8.ColorUtilsCompanion = r2
                        r8.WakelockPlusApiCompanion = r3
                        java.lang.Object r9 = r1.emit(r9, r4)
                        if (r9 != r0) goto L75
                        return r0
                    L75:
                        kotlin.Unit r9 = kotlin.Unit.INSTANCE
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.AnonymousClass2.AnonymousClass1.C02851.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                    return ((C02851) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C02851(this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage, this.FlutterError, continuation);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C02851(ReceiveChannel<? extends Object> receiveChannel, FlowCollector<? super R> flowCollector, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3, T1 t1, Continuation<? super C02851> continuation) {
                    super(2, continuation);
                    this.IsEnabledMessageCompanion = receiveChannel;
                    this.ColorUtils = flowCollector;
                    this.IsEnabledMessage = function3;
                    this.FlutterError = t1;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(T1 r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1
                    if (r0 == 0) goto L14
                    r0 = r14
                    kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1 r0 = (kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1) r0
                    int r1 = r0.FlutterError
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r1 = r1 & r2
                    if (r1 == 0) goto L14
                    int r14 = r0.FlutterError
                    int r14 = r14 + r2
                    r0.FlutterError = r14
                    goto L19
                L14:
                    kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1 r0 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$emit$1
                    r0.<init>(r12, r14)
                L19:
                    java.lang.Object r14 = r0.ColorUtilsCompanion
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.FlutterError
                    r3 = 1
                    if (r2 == 0) goto L32
                    if (r2 != r3) goto L2a
                    kotlin.ResultKt.throwOnFailure(r14)
                    goto L54
                L2a:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L32:
                    kotlin.ResultKt.throwOnFailure(r14)
                    kotlin.coroutines.CoroutineContext r14 = r12.$FlutterError
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r4 = r12.$IsEnabledMessageCompanion
                    kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1 r11 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1
                    kotlinx.coroutines.channels.ReceiveChannel<java.lang.Object> r6 = r12.$ColorUtils
                    kotlinx.coroutines.flow.FlowCollector<R> r7 = r12.$ColorUtilsCompanion
                    kotlin.jvm.functions.Function3<T1, T2, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r8 = r12.$IsEnabledMessage
                    r10 = 0
                    r5 = r11
                    r9 = r13
                    r5.<init>(r6, r7, r8, r9, r10)
                    kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
                    r0.FlutterError = r3
                    java.lang.Object r13 = kotlinx.coroutines.flow.internal.ChannelFlowKt.ColorUtilsCompanion(r14, r2, r4, r11, r0)
                    if (r13 != r1) goto L54
                    return r1
                L54:
                    kotlin.Unit r13 = kotlin.Unit.INSTANCE
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.AnonymousClass2.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(CoroutineContext coroutineContext, Object obj, ReceiveChannel<? extends Object> receiveChannel, FlowCollector<? super R> flowCollector, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3) {
                this.$FlutterError = coroutineContext;
                this.$IsEnabledMessageCompanion = obj;
                this.$ColorUtils = receiveChannel;
                this.$ColorUtilsCompanion = flowCollector;
                this.$IsEnabledMessage = function3;
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.WakelockPlusApi;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<T1> flow = this.FlutterError;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ToggleMessage);
                this.WakelockPlusApi = 1;
                if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ToggleMessage, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Flow<? extends T1> flow, CoroutineContext coroutineContext, Object obj, ReceiveChannel<? extends Object> receiveChannel, FlowCollector<? super R> flowCollector, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.FlutterError = flow;
            this.IsEnabledMessageCompanion = coroutineContext;
            this.ColorUtils = obj;
            this.ColorUtilsCompanion = receiveChannel;
            this.IsEnabledMessage = flowCollector;
            this.ToggleMessage = function3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CombineKt$zipImpl$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError, continuation);
        combineKt$zipImpl$1$1.ToggleMessageCompanion = obj;
        return combineKt$zipImpl$1$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CombineKt$zipImpl$1$1(FlowCollector<? super R> flowCollector, Flow<? extends T2> flow, Flow<? extends T1> flow2, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super CombineKt$zipImpl$1$1> continuation) {
        super(2, continuation);
        this.ColorUtils = flowCollector;
        this.IsEnabledMessage = flow;
        this.IsEnabledMessageCompanion = flow2;
        this.FlutterError = function3;
    }
}
