package androidx.paging;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00032.\u0010\u0006\u001a*\b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0005H\u0080@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "T", "Landroidx/paging/TransformablePage;", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "p0", "p1", "IsEnabledMessageCompanion", "(Landroidx/paging/TransformablePage;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "insertInternalSeparators", ColorUtilsCompanion = "Separators.kt", FlutterError = "androidx.paging.SeparatorsKt", IsEnabledMessage = {0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {82}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4"}, ToggleMessageCompanion = {"$this$insertInternalSeparators", "generator", "outputList", "outputIndices", "item"})
final class SeparatorsKt$insertInternalSeparators$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    int Messages_gKt;
    Object ToggleMessageCompanion;
    /* synthetic */ Object WakelockPlusApi;
    Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApi = obj;
        this.Messages_gKt |= Integer.MIN_VALUE;
        return SeparatorsKt.IsEnabledMessageCompanion(null, null, this);
    }

    SeparatorsKt$insertInternalSeparators$1(Continuation continuation) {
        super(continuation);
    }
}
