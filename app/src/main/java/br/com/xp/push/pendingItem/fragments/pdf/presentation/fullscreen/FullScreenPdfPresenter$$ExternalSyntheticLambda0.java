package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class FullScreenPdfPresenter$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ FullScreenPdfPresenter FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            FullScreenPdfPresenter.$r8$lambda$iWGBbhpW_MRgb7iQer6bcMhxOp4(this.FlutterError, (Disposable) obj);
            obj2.hashCode();
            throw null;
        }
        Unit unit$r8$lambda$iWGBbhpW_MRgb7iQer6bcMhxOp4 = FullScreenPdfPresenter.$r8$lambda$iWGBbhpW_MRgb7iQer6bcMhxOp4(this.FlutterError, (Disposable) obj);
        int i3 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit$r8$lambda$iWGBbhpW_MRgb7iQer6bcMhxOp4;
        }
        obj2.hashCode();
        throw null;
    }
}
