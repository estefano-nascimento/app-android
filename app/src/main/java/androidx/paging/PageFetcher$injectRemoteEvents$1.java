package androidx.paging;

import androidx.paging.LoadStates;
import androidx.paging.PageEvent;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: Add missing generic type declarations: [Value] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Landroidx/paging/SimpleProducerScope;", "Landroidx/paging/PageEvent;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PageFetcher.kt", FlutterError = "androidx.paging.PageFetcher$injectRemoteEvents$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {253}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PageFetcher$injectRemoteEvents$1<Value> extends SuspendLambda implements Function2<SimpleProducerScope<PageEvent<Value>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ PageFetcherSnapshot $IsEnabledMessage;
    final /* synthetic */ RemoteMediatorAccessor $IsEnabledMessageCompanion;
    int ColorUtilsCompanion;
    private /* synthetic */ Object FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SimpleProducerScope simpleProducerScope = (SimpleProducerScope) this.FlutterError;
            MutableLoadStateCollection mutableLoadStateCollection = new MutableLoadStateCollection();
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(simpleProducerScope, null, null, new AnonymousClass2(mutableLoadStateCollection, new AnonymousClass1(simpleProducerScope, null), null), 3, null);
            Flow<PageEvent<Value>> flowColorUtilsCompanion = this.$IsEnabledMessage.ColorUtilsCompanion();
            PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1 pageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1 = new PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1(this, simpleProducerScope, mutableLoadStateCollection);
            this.ColorUtilsCompanion = 1;
            if (flowColorUtilsCompanion.collect(pageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$collect$1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "Key", "Value", "Landroidx/paging/LoadType;", "p0", "Landroidx/paging/LoadState;", "p1", "", "IsEnabledMessage", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PageFetcher.kt", FlutterError = "androidx.paging.PageFetcher$injectRemoteEvents$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {140}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<LoadType, LoadState, Continuation<? super Unit>, Object> {
        final /* synthetic */ SimpleProducerScope $IsEnabledMessageCompanion;
        int ColorUtils;
        private /* synthetic */ Object ColorUtilsCompanion;
        private /* synthetic */ Object FlutterError;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoadType loadType = (LoadType) this.ColorUtilsCompanion;
                LoadState loadState = (LoadState) this.FlutterError;
                PageEvent.LoadStateUpdate.Companion companion = PageEvent.LoadStateUpdate.INSTANCE;
                if (PageEvent.LoadStateUpdate.Companion.IsEnabledMessageCompanion(loadState, true)) {
                    SimpleProducerScope simpleProducerScope = this.$IsEnabledMessageCompanion;
                    PageEvent.LoadStateUpdate loadStateUpdate = new PageEvent.LoadStateUpdate(loadType, true, loadState);
                    this.ColorUtilsCompanion = null;
                    this.ColorUtils = 1;
                    if (simpleProducerScope.IsEnabledMessage(loadStateUpdate, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Object invoke(LoadType loadType, LoadState loadState, Continuation<? super Unit> continuation) {
            Intrinsics.checkNotNullParameter(loadType, "");
            Intrinsics.checkNotNullParameter(loadState, "");
            Intrinsics.checkNotNullParameter(continuation, "");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$IsEnabledMessageCompanion, continuation);
            anonymousClass1.ColorUtilsCompanion = loadType;
            anonymousClass1.FlutterError = loadState;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SimpleProducerScope simpleProducerScope, Continuation continuation) {
            super(3, continuation);
            this.$IsEnabledMessageCompanion = simpleProducerScope;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PageFetcher.kt", FlutterError = "androidx.paging.PageFetcher$injectRemoteEvents$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {253}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnonymousClass1 $IsEnabledMessage;
        final /* synthetic */ MutableLoadStateCollection $IsEnabledMessageCompanion;
        int ColorUtilsCompanion;

        /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.paging.LoadStates] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtilsCompanion;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                LoadStates.Companion companion = LoadStates.INSTANCE;
                objectRef.element = LoadStates.Companion.ColorUtilsCompanion();
                StateFlow<LoadStates> stateFlowIsEnabledMessage = PageFetcher$injectRemoteEvents$1.this.$IsEnabledMessageCompanion.IsEnabledMessage();
                PageFetcher$injectRemoteEvents$1$2$invokeSuspend$$inlined$collect$1 pageFetcher$injectRemoteEvents$1$2$invokeSuspend$$inlined$collect$1 = new PageFetcher$injectRemoteEvents$1$2$invokeSuspend$$inlined$collect$1(this, objectRef);
                this.ColorUtilsCompanion = 1;
                if (stateFlowIsEnabledMessage.collect(pageFetcher$injectRemoteEvents$1$2$invokeSuspend$$inlined$collect$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            return new AnonymousClass2(this.$IsEnabledMessageCompanion, this.$IsEnabledMessage, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MutableLoadStateCollection mutableLoadStateCollection, AnonymousClass1 anonymousClass1, Continuation continuation) {
            super(2, continuation);
            this.$IsEnabledMessageCompanion = mutableLoadStateCollection;
            this.$IsEnabledMessage = anonymousClass1;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((PageFetcher$injectRemoteEvents$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        PageFetcher$injectRemoteEvents$1 pageFetcher$injectRemoteEvents$1 = new PageFetcher$injectRemoteEvents$1(this.$IsEnabledMessage, this.$IsEnabledMessageCompanion, continuation);
        pageFetcher$injectRemoteEvents$1.FlutterError = obj;
        return pageFetcher$injectRemoteEvents$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PageFetcher$injectRemoteEvents$1(PageFetcherSnapshot pageFetcherSnapshot, RemoteMediatorAccessor remoteMediatorAccessor, Continuation continuation) {
        super(2, continuation);
        this.$IsEnabledMessage = pageFetcherSnapshot;
        this.$IsEnabledMessageCompanion = remoteMediatorAccessor;
    }
}
