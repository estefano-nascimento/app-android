package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Combine.kt", FlutterError = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {32, 33}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class CombineKt$combineInternal$2$1$1$emit$1 extends ContinuationImpl {
    int ColorUtils;
    final /* synthetic */ CombineKt$combineInternal$2.AnonymousClass1.C02841<T> ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.emit(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CombineKt$combineInternal$2$1$1$emit$1(CombineKt$combineInternal$2.AnonymousClass1.C02841<? super T> c02841, Continuation<? super CombineKt$combineInternal$2$1$1$emit$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = c02841;
    }
}
