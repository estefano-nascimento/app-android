package androidx.paging;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Landroidx/paging/GenerationalViewportHint;", "p0", "p1", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PageFetcherSnapshot.kt", FlutterError = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PageFetcherSnapshot$collectAsGenerationalViewportHints$3 extends SuspendLambda implements Function3<GenerationalViewportHint, GenerationalViewportHint, Continuation<? super GenerationalViewportHint>, Object> {
    final /* synthetic */ LoadType $ColorUtilsCompanion;
    private /* synthetic */ Object ColorUtils;
    private /* synthetic */ Object FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.IsEnabledMessage != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        GenerationalViewportHint generationalViewportHint = (GenerationalViewportHint) this.ColorUtils;
        GenerationalViewportHint generationalViewportHint2 = (GenerationalViewportHint) this.FlutterError;
        return PageFetcherSnapshotKt.ColorUtilsCompanion(generationalViewportHint2, generationalViewportHint, this.$ColorUtilsCompanion) ? generationalViewportHint2 : generationalViewportHint;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(GenerationalViewportHint generationalViewportHint, GenerationalViewportHint generationalViewportHint2, Continuation<? super GenerationalViewportHint> continuation) {
        GenerationalViewportHint generationalViewportHint3 = generationalViewportHint;
        GenerationalViewportHint generationalViewportHint4 = generationalViewportHint2;
        Continuation<? super GenerationalViewportHint> continuation2 = continuation;
        Intrinsics.checkNotNullParameter(generationalViewportHint3, "");
        Intrinsics.checkNotNullParameter(generationalViewportHint4, "");
        Intrinsics.checkNotNullParameter(continuation2, "");
        PageFetcherSnapshot$collectAsGenerationalViewportHints$3 pageFetcherSnapshot$collectAsGenerationalViewportHints$3 = new PageFetcherSnapshot$collectAsGenerationalViewportHints$3(this.$ColorUtilsCompanion, continuation2);
        pageFetcherSnapshot$collectAsGenerationalViewportHints$3.ColorUtils = generationalViewportHint3;
        pageFetcherSnapshot$collectAsGenerationalViewportHints$3.FlutterError = generationalViewportHint4;
        return pageFetcherSnapshot$collectAsGenerationalViewportHints$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PageFetcherSnapshot$collectAsGenerationalViewportHints$3(LoadType loadType, Continuation continuation) {
        super(3, continuation);
        this.$ColorUtilsCompanion = loadType;
    }
}
