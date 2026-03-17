package androidx.paging;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.concurrent.Executor;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: Add missing generic type declarations: [R, T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0006\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u00002\b\u0010\u0003\u001a\u0004\u0018\u00018\u00012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "T", "p0", "p1", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PagingDataTransforms.kt", FlutterError = "androidx.paging.PagingDataTransforms$insertSeparators$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {261}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PagingDataTransforms$insertSeparators$1<R, T> extends SuspendLambda implements Function3<T, T, Continuation<? super R>, Object> {
    final /* synthetic */ Function2 $ColorUtils;
    final /* synthetic */ Executor $ColorUtilsCompanion;
    private /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$insertSeparators$1$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "T", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PagingDataTransforms.kt", FlutterError = "androidx.paging.PagingDataTransforms$insertSeparators$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
        final /* synthetic */ Object $FlutterError;
        final /* synthetic */ Object $IsEnabledMessageCompanion;
        int IsEnabledMessage;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.IsEnabledMessage != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return PagingDataTransforms$insertSeparators$1.this.$ColorUtils.invoke(this.$FlutterError, this.$IsEnabledMessageCompanion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Object obj) {
            return ((AnonymousClass1) create(coroutineScope, (Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            return new AnonymousClass1(this.$FlutterError, this.$IsEnabledMessageCompanion, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Object obj, Object obj2, Continuation continuation) {
            super(2, continuation);
            this.$FlutterError = obj;
            this.$IsEnabledMessageCompanion = obj2;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.IsEnabledMessageCompanion;
            Object obj3 = this.FlutterError;
            CoroutineDispatcher coroutineDispatcherIsEnabledMessageCompanion = ExecutorsKt.IsEnabledMessageCompanion(this.$ColorUtilsCompanion);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(obj2, obj3, null);
            this.IsEnabledMessageCompanion = null;
            this.IsEnabledMessage = 1;
            obj = BuildersKt.IsEnabledMessageCompanion(coroutineDispatcherIsEnabledMessageCompanion, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Continuation continuation = (Continuation) obj3;
        Intrinsics.checkNotNullParameter(continuation, "");
        PagingDataTransforms$insertSeparators$1 pagingDataTransforms$insertSeparators$1 = new PagingDataTransforms$insertSeparators$1(this.$ColorUtilsCompanion, this.$ColorUtils, continuation);
        pagingDataTransforms$insertSeparators$1.IsEnabledMessageCompanion = obj;
        pagingDataTransforms$insertSeparators$1.FlutterError = obj2;
        return pagingDataTransforms$insertSeparators$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PagingDataTransforms$insertSeparators$1(Executor executor, Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.$ColorUtilsCompanion = executor;
        this.$ColorUtils = function2;
    }
}
