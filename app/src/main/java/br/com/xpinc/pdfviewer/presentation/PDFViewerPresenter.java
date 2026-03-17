package br.com.xpinc.pdfviewer.presentation;

import android.content.Intent;
import android.net.Uri;
import androidx.documentfile.provider.DocumentFile;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import br.com.xpinc.mobile.commons.documentfile.data.model.exception.InaccessibleRootException;
import br.com.xpinc.mobile.commons.documentfile.data.model.exception.RemovedDirectoryException;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.google.android.gms.internal.gtm.zzqq;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.io.IOException;
import java.io.InputStream;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00182\b\u0010\u0007\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u0010\u0010\u001aJ\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u001bJ\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u001cR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0014\u0010&\u001a\u00020$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u0018\u0010!\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010("}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PDFViewerPresenter;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IPresenter;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IView;", "p0", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IInteractor;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IView;Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "Landroid/net/Uri;", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)V", "", "FlutterError", "(Ljava/lang/Throwable;)V", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessage", "", "Landroid/content/Intent;", "(IILandroid/content/Intent;)V", "(Ljava/lang/String;)V", "()V", "WakelockPlusApiCompanion", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IView;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IInteractor;", "IsEnabledMessageCompanion", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/Scheduler;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "ToggleMessage", "Landroidx/documentfile/provider/DocumentFile;", "Landroidx/documentfile/provider/DocumentFile;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PDFViewerPresenter implements PDFViewerContract.IPresenter {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PDFViewerContract.IInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private DocumentFile Messages_gKt;
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final PDFViewerContract.IView ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = (~(i7 | i5)) | i3;
        int i9 = (~(i7 | (~i5))) | (~((~i3) | i7)) | (~(i3 | i4 | i5));
        int i10 = ~(i5 | i3);
        int i11 = i3 + i4 + i6 + ((-813770285) * i) + (135932771 * i2);
        int i12 = i11 * i11;
        int i13 = (526900465 * i3) + 74317824 + ((-1745228167) * i4) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i6) + (1331953664 * i) + ((-366739456) * i2) + ((-1308753920) * i12);
        int i14 = (i3 * 1149714451) + 247108311 + (i4 * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i6 * 1149713731) + (i * 1918847289) + (i2 * (-2006650391)) + (i12 * 460980224);
        int i15 = i13 + (i14 * i14 * (-1418592256));
        return i15 != 1 ? i15 != 2 ? i15 != 3 ? i15 != 4 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public PDFViewerPresenter(PDFViewerContract.IView iView, PDFViewerContract.IInteractor iInteractor, IReporter iReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtilsCompanion = iView;
        this.IsEnabledMessageCompanion = iInteractor;
        this.ColorUtils = iReporter;
        this.IsEnabledMessage = scheduler;
        this.FlutterError = scheduler2;
        this.ToggleMessage = new CompositeDisposable();
    }

    public static final /* synthetic */ void ColorUtils(PDFViewerPresenter pDFViewerPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        pDFViewerPresenter.IsEnabledMessage(th);
        int i4 = ToggleMessageCompanion + 49;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        ToggleMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PDFViewerPresenter pDFViewerPresenter = (PDFViewerPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pDFViewerPresenter, "");
            pDFViewerPresenter.ColorUtilsCompanion.ColorUtils();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pDFViewerPresenter, "");
        pDFViewerPresenter.ColorUtilsCompanion.ColorUtils();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 51 / 0;
        return singleSource;
    }

    private static final SingleSource FlutterError(PDFViewerPresenter pDFViewerPresenter, String str, Uri uri, Pair pair) {
        Single<DocumentFile> singleError;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pDFViewerPresenter, "");
        Intrinsics.checkNotNullParameter(uri, "");
        Intrinsics.checkNotNullParameter(pair, "");
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        InputStream inputStream = (InputStream) pair.component2();
        if (!(!zBooleanValue)) {
            int i2 = ToggleMessageCompanion + 35;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                PDFViewerContract.IInteractor iInteractor = pDFViewerPresenter.IsEnabledMessageCompanion;
                throw null;
            }
            PDFViewerContract.IInteractor iInteractor2 = pDFViewerPresenter.IsEnabledMessageCompanion;
            if (str == null) {
                str = PendingItemContent.TYPE_PDF;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(".pdf");
            singleError = iInteractor2.ColorUtilsCompanion(sb.toString(), inputStream, uri);
        } else {
            singleError = Single.error(new IOException("Could not possible to download the pdf."));
            Intrinsics.checkNotNull(singleError);
        }
        Single<DocumentFile> single = singleError;
        int i3 = ToggleMessageCompanion + 125;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 27 / 0;
        }
        return single;
    }

    private static final Unit ColorUtilsCompanion(PDFViewerPresenter pDFViewerPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pDFViewerPresenter, "");
            Intrinsics.checkNotNullParameter(th, "");
            pDFViewerPresenter.ColorUtils.FlutterError(th);
            pDFViewerPresenter.FlutterError(th);
            pDFViewerPresenter.ColorUtilsCompanion.ColorUtilsCompanion();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(pDFViewerPresenter, "");
        Intrinsics.checkNotNullParameter(th, "");
        pDFViewerPresenter.ColorUtils.FlutterError(th);
        pDFViewerPresenter.FlutterError(th);
        pDFViewerPresenter.ColorUtilsCompanion.ColorUtilsCompanion();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 73;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit IsEnabledMessage(PDFViewerPresenter pDFViewerPresenter, DocumentFile documentFile) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pDFViewerPresenter, "");
        pDFViewerPresenter.Messages_gKt = documentFile;
        PDFViewerContract.IView iView = pDFViewerPresenter.ColorUtilsCompanion;
        Intrinsics.checkNotNull(documentFile);
        iView.IsEnabledMessage(documentFile);
        pDFViewerPresenter.ColorUtilsCompanion.FlutterError();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 71;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 76 / 0;
        }
        return unit;
    }

    public final void ColorUtilsCompanion(String p0, final String p1, final Uri p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p2, "");
        if (p0 == null) {
            this.ColorUtilsCompanion.Messages_gKt();
            int i2 = ToggleMessage + 123;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Single<Pair<Boolean, InputStream>> singleSubscribeOn = this.IsEnabledMessageCompanion.IsEnabledMessage(p0).subscribeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerPresenter$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 79;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessageCompanion = PDFViewerPresenter.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                int i6 = FlutterError + 67;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Single<Pair<Boolean, InputStream>> singleDoOnSubscribe = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerPresenter$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 11;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                PDFViewerPresenter.ColorUtils(function1, obj2);
                int i6 = FlutterError + 37;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerPresenter$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                SingleSource singleSource = (SingleSource) PDFViewerPresenter.FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{this.ColorUtils, p1, p2, (Pair) obj2}, zzqq.ColorUtilsCompanion(), -915069694, 915069696, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
                int i6 = IsEnabledMessage + 19;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return singleSource;
                }
                throw null;
            }
        };
        Single singleObserveOn = singleDoOnSubscribe.flatMap(new Function() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerPresenter$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 125;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Function1 function13 = function12;
                if (i5 != 0) {
                    return PDFViewerPresenter.FlutterError(function13, obj2);
                }
                PDFViewerPresenter.FlutterError(function13, obj2);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        }).observeOn(this.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerPresenter$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 57;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                PDFViewerPresenter pDFViewerPresenter = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj2;
                if (i5 == 0) {
                    return PDFViewerPresenter.FlutterError(pDFViewerPresenter, th);
                }
                PDFViewerPresenter.FlutterError(pDFViewerPresenter, th);
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerPresenter$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 13;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return (Unit) PDFViewerPresenter.FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (DocumentFile) obj2}, zzqq.ColorUtilsCompanion(), 1794699016, -1794699016, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        }), this.ToggleMessage);
        int i3 = ToggleMessageCompanion + 49;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void FlutterError(Throwable p0) {
        int i = 2 % 2;
        if (p0 instanceof InaccessibleRootException) {
            int i2 = ToggleMessage + 123;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtilsCompanion.WakelockPlusApiCompanion();
            return;
        }
        if (!(p0 instanceof RemovedDirectoryException)) {
            this.ColorUtilsCompanion.Messages_gKt();
            return;
        }
        int i4 = ToggleMessage + 51;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        } else {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
            throw null;
        }
    }

    private static final Unit ColorUtils(PDFViewerPresenter pDFViewerPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pDFViewerPresenter, "");
        pDFViewerPresenter.ColorUtilsCompanion.ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 103;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessage + 1;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(PDFViewerPresenter pDFViewerPresenter, String str, String str2, Uri uri) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pDFViewerPresenter, "");
        Intrinsics.checkNotNull(uri);
        pDFViewerPresenter.ColorUtilsCompanion(str, str2, uri);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 99;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final PDFViewerPresenter pDFViewerPresenter = (PDFViewerPresenter) objArr[0];
        final String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        int i = 2 % 2;
        Single<Uri> singleIsEnabledMessageCompanion = pDFViewerPresenter.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerPresenter$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PDFViewerPresenter.FlutterError(this.FlutterError);
                int i5 = ColorUtils + 77;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        };
        Single<Uri> singleSubscribeOn = singleIsEnabledMessageCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerPresenter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PDFViewerPresenter.IsEnabledMessage(function1, obj);
                int i5 = ColorUtilsCompanion + 107;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }).subscribeOn(pDFViewerPresenter.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleSubscribeOn, new PDFViewerPresenter$showPDF$2(pDFViewerPresenter), new Function1() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerPresenter$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 35;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    PDFViewerPresenter.IsEnabledMessageCompanion(this.ColorUtilsCompanion, str, str2, (Uri) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = PDFViewerPresenter.IsEnabledMessageCompanion(this.ColorUtilsCompanion, str, str2, (Uri) obj);
                int i4 = FlutterError + 31;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }), pDFViewerPresenter.ToggleMessage);
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 83 / 0;
        }
        return null;
    }

    private final void IsEnabledMessage(Throwable p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.FlutterError(p0);
        this.ColorUtilsCompanion.ToggleMessage();
        int i4 = ToggleMessageCompanion + 105;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(int p0, int p1, Intent p2) {
        Uri data;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 103;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0 ? p0 == 1277 : p0 == 15080) {
            if (p1 != -1) {
                int i4 = i2 + 65;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                if (p1 == 0) {
                    this.ColorUtilsCompanion.Messages_gKt();
                    return;
                }
            } else if (p2 != null && (data = p2.getData()) != null) {
                this.ColorUtilsCompanion.IsEnabledMessage(data);
            }
        }
        int i6 = ToggleMessageCompanion + 125;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 91 / 0;
        }
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        DocumentFile documentFile = this.Messages_gKt;
        if (documentFile != null) {
            int i4 = ToggleMessage + 123;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            this.ColorUtilsCompanion.FlutterError(documentFile, p0);
        }
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessage.dispose();
        } else {
            this.ToggleMessage.dispose();
            int i3 = 18 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PDFViewerPresenter pDFViewerPresenter = (PDFViewerPresenter) objArr[0];
        String str = (String) objArr[1];
        Uri uri = (Uri) objArr[2];
        Pair pair = (Pair) objArr[3];
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(pDFViewerPresenter, str, uri, pair);
        }
        FlutterError(pDFViewerPresenter, str, uri, pair);
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PDFViewerPresenter pDFViewerPresenter = (PDFViewerPresenter) objArr[0];
        DocumentFile documentFile = (DocumentFile) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(pDFViewerPresenter, documentFile);
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        int i5 = ToggleMessage + 75;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
        return unitIsEnabledMessage;
    }

    public final void ColorUtils(String p0, String p1) {
        FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{this, p0, p1}, zzqq.ColorUtilsCompanion(), 2021725310, -2021725306, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion(), -1621670962, 1621670963, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    private static final Unit IsEnabledMessage(PDFViewerPresenter pDFViewerPresenter) {
        return (Unit) FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{pDFViewerPresenter}, zzqq.ColorUtilsCompanion(), -463065101, 463065104, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PDFViewerPresenter pDFViewerPresenter, String str, String str2, Uri uri) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(pDFViewerPresenter, str, str2, uri);
        int i4 = ToggleMessageCompanion + 69;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(PDFViewerPresenter pDFViewerPresenter, DocumentFile documentFile) {
        return (Unit) FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{pDFViewerPresenter, documentFile}, zzqq.ColorUtilsCompanion(), 1794699016, -1794699016, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = ToggleMessageCompanion + 47;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(PDFViewerPresenter pDFViewerPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(pDFViewerPresenter, th);
        int i4 = ToggleMessageCompanion + 77;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ToggleMessage + 85;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceColorUtilsCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PDFViewerPresenter pDFViewerPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{pDFViewerPresenter}, zzqq.ColorUtilsCompanion(), -463065101, 463065104, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(PDFViewerPresenter pDFViewerPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(pDFViewerPresenter);
        int i4 = ToggleMessageCompanion + 79;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(PDFViewerPresenter pDFViewerPresenter, String str, Uri uri, Pair pair) {
        return (SingleSource) FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{pDFViewerPresenter, str, uri, pair}, zzqq.ColorUtilsCompanion(), -915069694, 915069696, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion(), -1621670962, 1621670963, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        int i4 = ToggleMessage + 11;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
