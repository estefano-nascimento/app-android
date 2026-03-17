package br.com.xpinc.financecomponenents.success.base;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BaseExpandedReceiptActivity$generatePDFToShare$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            ((BaseExpandedReceiptViewModel) this.receiver).IsEnabledMessageCompanion(th);
        } else {
            Intrinsics.checkNotNullParameter(th, "");
            ((BaseExpandedReceiptViewModel) this.receiver).IsEnabledMessageCompanion(th);
            int i3 = 39 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(th);
        if (i3 != 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    BaseExpandedReceiptActivity$generatePDFToShare$2(Object obj) {
        super(1, obj, BaseExpandedReceiptViewModel.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Throwable;)V", 0);
    }
}
