package androidx.paging;

import androidx.paging.DataSource;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [Value, Key] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/paging/PagingSource$LoadResult$Page;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LegacyPagingSource.kt", FlutterError = "androidx.paging.LegacyPagingSource$load$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {116}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class LegacyPagingSource$load$2<Key, Value> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PagingSource.LoadResult.Page<Key, Value>>, Object> {
    final /* synthetic */ PagingSource.LoadParams $ColorUtils;
    final /* synthetic */ Ref.ObjectRef $IsEnabledMessageCompanion;
    final /* synthetic */ LegacyPagingSource ColorUtilsCompanion;
    int IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DataSource<Key, Value> dataSourceIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
            DataSource.Params<Key> params = (DataSource.Params) this.$IsEnabledMessageCompanion.element;
            this.IsEnabledMessage = 1;
            obj = dataSourceIsEnabledMessage.IsEnabledMessageCompanion(params, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DataSource.BaseResult baseResult = (DataSource.BaseResult) obj;
        return new PagingSource.LoadResult.Page(baseResult.IsEnabledMessageCompanion, (baseResult.IsEnabledMessageCompanion.isEmpty() && (this.$ColorUtils instanceof PagingSource.LoadParams.Prepend)) ? null : baseResult.getColorUtils(), (baseResult.IsEnabledMessageCompanion.isEmpty() && (this.$ColorUtils instanceof PagingSource.LoadParams.Append)) ? null : baseResult.getIsEnabledMessage(), baseResult.getFlutterError(), baseResult.getColorUtilsCompanion());
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Object obj) {
        return ((LegacyPagingSource$load$2) create(coroutineScope, (Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new LegacyPagingSource$load$2(this.ColorUtilsCompanion, this.$IsEnabledMessageCompanion, this.$ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LegacyPagingSource$load$2(LegacyPagingSource legacyPagingSource, Ref.ObjectRef objectRef, PagingSource.LoadParams loadParams, Continuation continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = legacyPagingSource;
        this.$IsEnabledMessageCompanion = objectRef;
        this.$ColorUtils = loadParams;
    }
}
