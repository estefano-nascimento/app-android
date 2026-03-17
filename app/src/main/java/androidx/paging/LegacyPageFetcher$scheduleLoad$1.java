package androidx.paging;

import androidx.paging.PagingSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "K", "V", "Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LegacyPageFetcher.kt", FlutterError = "androidx.paging.LegacyPageFetcher$scheduleLoad$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {53}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$launch"})
final class LegacyPageFetcher$scheduleLoad$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LoadType $ColorUtils;
    final /* synthetic */ PagingSource.LoadParams $FlutterError;
    private /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessage;
    final /* synthetic */ LegacyPageFetcher IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.ColorUtilsCompanion;
            PagingSource pagingSourceIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
            PagingSource.LoadParams loadParams = this.$FlutterError;
            this.ColorUtilsCompanion = coroutineScope2;
            this.IsEnabledMessage = 1;
            Object objIsEnabledMessage = pagingSourceIsEnabledMessage.IsEnabledMessage(loadParams, this);
            if (objIsEnabledMessage == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope = coroutineScope2;
            obj = objIsEnabledMessage;
        } else if (i == 1) {
            CoroutineScope coroutineScope3 = (CoroutineScope) this.ColorUtilsCompanion;
            ResultKt.throwOnFailure(obj);
            coroutineScope = coroutineScope3;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PagingSource.LoadResult loadResult = (PagingSource.LoadResult) obj;
        if (!this.IsEnabledMessageCompanion.IsEnabledMessage().IsEnabledMessageCompanion.get()) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, this.IsEnabledMessageCompanion.WakelockPlusApiCompanion, null, new AnonymousClass1(loadResult, null), 2, null);
            return Unit.INSTANCE;
        }
        this.IsEnabledMessageCompanion.FlutterError.set(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.paging.LegacyPageFetcher$scheduleLoad$1$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "K", "V", "Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LegacyPageFetcher.kt", FlutterError = "androidx.paging.LegacyPageFetcher$scheduleLoad$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PagingSource.LoadResult $ColorUtilsCompanion;
        int ColorUtils;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.ColorUtils != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PagingSource.LoadResult loadResult = this.$ColorUtilsCompanion;
            if (loadResult instanceof PagingSource.LoadResult.Page) {
                LegacyPageFetcher$scheduleLoad$1.this.IsEnabledMessageCompanion.ColorUtils(LegacyPageFetcher$scheduleLoad$1.this.$ColorUtils, (PagingSource.LoadResult.Page) this.$ColorUtilsCompanion);
            } else if (loadResult instanceof PagingSource.LoadResult.Error) {
                LegacyPageFetcher.IsEnabledMessage(LegacyPageFetcher$scheduleLoad$1.this.IsEnabledMessageCompanion, LegacyPageFetcher$scheduleLoad$1.this.$ColorUtils, ((PagingSource.LoadResult.Error) this.$ColorUtilsCompanion).getIsEnabledMessageCompanion());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            return LegacyPageFetcher$scheduleLoad$1.this.new AnonymousClass1(this.$ColorUtilsCompanion, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PagingSource.LoadResult loadResult, Continuation continuation) {
            super(2, continuation);
            this.$ColorUtilsCompanion = loadResult;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LegacyPageFetcher$scheduleLoad$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        LegacyPageFetcher$scheduleLoad$1 legacyPageFetcher$scheduleLoad$1 = new LegacyPageFetcher$scheduleLoad$1(this.IsEnabledMessageCompanion, this.$FlutterError, this.$ColorUtils, continuation);
        legacyPageFetcher$scheduleLoad$1.ColorUtilsCompanion = obj;
        return legacyPageFetcher$scheduleLoad$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LegacyPageFetcher$scheduleLoad$1(LegacyPageFetcher legacyPageFetcher, PagingSource.LoadParams loadParams, LoadType loadType, Continuation continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = legacyPageFetcher;
        this.$FlutterError = loadParams;
        this.$ColorUtils = loadType;
    }
}
