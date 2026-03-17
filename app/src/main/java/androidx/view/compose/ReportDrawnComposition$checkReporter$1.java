package androidx.view.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class ReportDrawnComposition$checkReporter$1 extends FunctionReferenceImpl implements Function1<Function0<? extends Boolean>, Unit> {
    public final void ColorUtils(Function0<Boolean> function0) {
        ((ReportDrawnComposition) this.receiver).IsEnabledMessageCompanion(function0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Function0<? extends Boolean> function0) {
        ColorUtils(function0);
        return Unit.INSTANCE;
    }

    ReportDrawnComposition$checkReporter$1(Object obj) {
        super(1, obj, ReportDrawnComposition.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lkotlin/jvm/functions/Function0;)V", 0);
    }
}
