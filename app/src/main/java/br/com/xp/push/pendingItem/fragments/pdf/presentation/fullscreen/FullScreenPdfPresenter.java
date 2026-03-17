package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.InputStream;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0012\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfPresenter;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "p0", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "attachView", "()V", "detachView", "ColorUtils", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;", "FlutterError", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FullScreenPdfPresenter implements PdfViewContract.IPresenter {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PdfViewContract.IView IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PdfViewContract.IInteractor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtils;
    private final Scheduler IsEnabledMessageCompanion;

    @Inject
    public FullScreenPdfPresenter(PdfViewContract.IView iView, PdfViewContract.IInteractor iInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = iView;
        this.FlutterError = iInteractor;
        this.ColorUtils = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ColorUtilsCompanion = new CompositeDisposable();
    }

    private static final Unit IsEnabledMessageCompanion(FullScreenPdfPresenter fullScreenPdfPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fullScreenPdfPresenter, "");
        fullScreenPdfPresenter.IsEnabledMessage.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 9;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
    }

    private static final void FlutterError(FullScreenPdfPresenter fullScreenPdfPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fullScreenPdfPresenter, "");
        fullScreenPdfPresenter.IsEnabledMessage.hideLoadingNow();
        int i4 = ToggleMessageCompanion + 91;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(FullScreenPdfPresenter fullScreenPdfPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fullScreenPdfPresenter, "");
        if (((Boolean) pair.getFirst()).booleanValue()) {
            fullScreenPdfPresenter.IsEnabledMessage.FlutterError((InputStream) pair.getSecond());
        } else {
            fullScreenPdfPresenter.IsEnabledMessage.ColorUtils();
            int i4 = WakelockPlusApi + 117;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 23 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(FullScreenPdfPresenter fullScreenPdfPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fullScreenPdfPresenter, "");
            fullScreenPdfPresenter.IsEnabledMessage.ColorUtils();
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fullScreenPdfPresenter, "");
        fullScreenPdfPresenter.IsEnabledMessage.ColorUtils();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 83;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 17 / 0;
        }
        return unit2;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.dispose();
        int i4 = ToggleMessageCompanion + 65;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$iwdvpEsnh_V6NPdKRqKb31TZen4(FullScreenPdfPresenter fullScreenPdfPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(fullScreenPdfPresenter);
        int i4 = ToggleMessageCompanion + 29;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$iWGBbhpW_MRgb7iQer6bcMhxOp4(FullScreenPdfPresenter fullScreenPdfPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(fullScreenPdfPresenter);
        }
        IsEnabledMessageCompanion(fullScreenPdfPresenter);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$daaDDud7PVGdNW2cERUezJr470E(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        int i5 = ToggleMessageCompanion + 11;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void $r8$lambda$VKT0HFY57fsG8g0On4ic9MQGIog(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$PtCPkxXMReAIcTCRKfNHzRcUpjc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        int i5 = ToggleMessageCompanion + 103;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$3SQSYbrOPnY2EHssngWoAymL7Lw(FullScreenPdfPresenter fullScreenPdfPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(fullScreenPdfPresenter, pair);
        }
        ColorUtils(fullScreenPdfPresenter, pair);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$-ulYFaA6jdgvtT3DliLJbYw88iA, reason: not valid java name */
    public static /* synthetic */ Unit m370$r8$lambda$ulYFaA6jdgvtT3DliLJbYw88iA(FullScreenPdfPresenter fullScreenPdfPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(fullScreenPdfPresenter);
        }
        ColorUtilsCompanion(fullScreenPdfPresenter);
        throw null;
    }
}
