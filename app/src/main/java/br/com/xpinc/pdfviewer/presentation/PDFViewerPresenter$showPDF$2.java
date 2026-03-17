package br.com.xpinc.pdfviewer.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PDFViewerPresenter$showPDF$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        PDFViewerPresenter.ColorUtils((PDFViewerPresenter) this.receiver, th);
        int i4 = FlutterError + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(th);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    PDFViewerPresenter$showPDF$2(Object obj) {
        super(1, obj, PDFViewerPresenter.class, "IsEnabledMessage", "IsEnabledMessage(Ljava/lang/Throwable;)V", 0);
    }
}
