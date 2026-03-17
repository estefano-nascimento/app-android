package br.com.xpinc.pdfviewer.presentation;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.data.PdfViewerCache;
import br.com.xpinc.pdfviewer.domain.PdfViewerV2Interactor;
import br.com.xpinc.pdfviewer.presentation.model.AdditionalResourcesVO;
import br.com.xpinc.pdfviewer.presentation.model.OperationResult;
import com.google.android.gms.internal.measurement.zzee;
import io.reactivex.Scheduler;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u000f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u000f\u0010\u0016R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\"R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020!0$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020&0 8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0018\u0010\u001e\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010)"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PdfViewerViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/pdfviewer/domain/PdfViewerV2Interactor;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/pdfviewer/data/PdfViewerCache;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xpinc/pdfviewer/domain/PdfViewerV2Interactor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/pdfviewer/data/PdfViewerCache;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "", "FlutterError", "(Ljava/lang/String;)V", "IsEnabledMessage", "()V", "onDestroy", "ColorUtilsCompanion", "Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Error;", "()Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult$Error;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pdfviewer/domain/PdfViewerV2Interactor;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "WakelockPlusApi", "Lbr/com/xpinc/pdfviewer/data/PdfViewerCache;", "ColorUtils", "WakelockPlusApiCompanion", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/pdfviewer/presentation/model/OperationResult;", "()Landroidx/lifecycle/LiveData;", "ToggleMessage", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/pdfviewer/presentation/model/AdditionalResourcesVO;", "ToggleMessageCompanion", "Ljava/io/File;", "Ljava/io/File;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerViewModel extends BaseViewModel {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<OperationResult> Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private File WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<AdditionalResourcesVO> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PdfViewerV2Interactor ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final PdfViewerCache ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = (~((~i5) | i6)) | (~(i6 | i));
        int i8 = (~i6) | (~i);
        int i9 = i7 | (~(i8 | i5));
        int i10 = (~i8) | i5;
        int i11 = ~(i | i5);
        int i12 = i5 + i6 + i2 + ((-417414852) * i4) + (1247522396 * i3);
        int i13 = i12 * i12;
        int i14 = (i5 * (-1219797419)) + 1526988800 + ((-1219797419) * i6) + (825712212 * i9) + ((-1651424424) * i10) + ((-825712212) * i11) + ((-2045509632) * i2) + ((-2135949312) * i4) + ((-953155584) * i3) + ((-430374912) * i13);
        int i15 = ((i5 * 184508743) - 476012450) + (i6 * 184508743) + (i9 * (-996)) + (i10 * 1992) + (i11 * 996) + (i2 * 184509739) + (i4 * (-953474796)) + (i3 * (-288057996)) + (i13 * (-839712768));
        int i16 = i14 + (i15 * i15 * 1709113344);
        if (i16 == 1) {
            return FlutterError(objArr);
        }
        if (i16 != 2) {
            return ColorUtils(objArr);
        }
        PdfViewerViewModel pdfViewerViewModel = (PdfViewerViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i17 = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        pdfViewerViewModel.Messages_gKt.setValue(new OperationResult.Error(th));
        pdfViewerViewModel.IsEnabledMessageCompanion.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i18 = ToggleMessageCompanion + 37;
        ToggleMessage = i18 % 128;
        int i19 = i18 % 2;
        return unit;
    }

    @Inject
    public PdfViewerViewModel(PdfViewerV2Interactor pdfViewerV2Interactor, IReporter iReporter, PdfViewerCache pdfViewerCache, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(pdfViewerV2Interactor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(pdfViewerCache, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtilsCompanion = pdfViewerV2Interactor;
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtils = pdfViewerCache;
        this.IsEnabledMessage = scheduler;
        this.FlutterError = scheduler2;
        this.Messages_gKt = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
    }

    public final LiveData<OperationResult> IsEnabledMessageCompanion() {
        MutableLiveData<OperationResult> mutableLiveData;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 == 0) {
            mutableLiveData = this.Messages_gKt;
            int i4 = 51 / 0;
        } else {
            mutableLiveData = this.Messages_gKt;
        }
        int i5 = i3 + 113;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
        return mutableLiveData;
    }

    public final LiveData<AdditionalResourcesVO> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<AdditionalResourcesVO> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i3 + 49;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 15;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(PdfViewerViewModel pdfViewerViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerViewModel, "");
        pdfViewerViewModel.Messages_gKt.setValue(OperationResult.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 95;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
        return unit;
    }

    private static final Unit IsEnabledMessage(PdfViewerViewModel pdfViewerViewModel, File file) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerViewModel, "");
        pdfViewerViewModel.WakelockPlusApiCompanion = file;
        MutableLiveData<OperationResult> mutableLiveData = pdfViewerViewModel.Messages_gKt;
        Intrinsics.checkNotNull(file);
        mutableLiveData.setValue(new OperationResult.Success(file));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0012, code lost:
    
        if (r4 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0015, code lost:
    
        if (r4 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0017, code lost:
    
        r4 = r3.ColorUtilsCompanion.IsEnabledMessage(r4).subscribeOn(r3.FlutterError);
        r2 = new br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda0(r3);
        r4 = r4.doOnSubscribe(new br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda1(r2)).observeOn(r3.IsEnabledMessage);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "");
        io.reactivex.rxkotlin.DisposableKt.addTo(io.reactivex.rxkotlin.SubscribersKt.subscribeBy(r4, (kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit>) new br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda2(r3), new br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda3(r3)), getCompositeDisposable());
        r4 = br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel.ToggleMessage + 101;
        br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel.ToggleMessageCompanion = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if ((r4 % 2) != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        r4 = null;
        r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        r3.Messages_gKt.setValue(FlutterError());
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel.ToggleMessageCompanion
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L15
            r1 = 15
            int r1 = r1 / 0
            if (r4 == 0) goto L62
            goto L17
        L15:
            if (r4 == 0) goto L62
        L17:
            br.com.xpinc.pdfviewer.domain.PdfViewerV2Interactor r1 = r3.ColorUtilsCompanion
            io.reactivex.Single r4 = r1.IsEnabledMessage(r4)
            io.reactivex.Scheduler r1 = r3.FlutterError
            io.reactivex.Single r4 = r4.subscribeOn(r1)
            br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda1 r1 = new br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda1
            br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda0 r2 = new br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda0
            r2.<init>()
            r1.<init>()
            io.reactivex.Single r4 = r4.doOnSubscribe(r1)
            io.reactivex.Scheduler r1 = r3.IsEnabledMessage
            io.reactivex.Single r4 = r4.observeOn(r1)
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda2 r1 = new br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda2
            r1.<init>()
            br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda3 r2 = new br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel$$ExternalSyntheticLambda3
            r2.<init>()
            io.reactivex.disposables.Disposable r4 = io.reactivex.rxkotlin.SubscribersKt.subscribeBy(r4, r1, r2)
            io.reactivex.disposables.CompositeDisposable r1 = r3.getCompositeDisposable()
            io.reactivex.rxkotlin.DisposableKt.addTo(r4, r1)
            int r4 = br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel.ToggleMessage
            int r4 = r4 + 101
            int r1 = r4 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel.ToggleMessageCompanion = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L5d
            return
        L5d:
            r4 = 0
            r4.hashCode()
            throw r4
        L62:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.pdfviewer.presentation.model.OperationResult> r4 = r3.Messages_gKt
            br.com.xpinc.pdfviewer.presentation.model.OperationResult$Error r0 = FlutterError()
            r4.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel.FlutterError(java.lang.String):void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PdfViewerViewModel pdfViewerViewModel = (PdfViewerViewModel) objArr[0];
        int i = 2 % 2;
        PdfViewerCache pdfViewerCache = pdfViewerViewModel.ColorUtils;
        pdfViewerViewModel.ToggleMessageCompanion.setValue(new AdditionalResourcesVO(pdfViewerCache.ColorUtilsCompanion(), pdfViewerCache.ColorUtils(), pdfViewerCache.FlutterError()));
        int i2 = ToggleMessage + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onDestroy();
            ColorUtilsCompanion();
            int i3 = 82 / 0;
        } else {
            super.onDestroy();
            ColorUtilsCompanion();
        }
        int i4 = ToggleMessageCompanion + 105;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        File file = this.WakelockPlusApiCompanion;
        if (file != null) {
            file.delete();
        }
        this.ColorUtils.IsEnabledMessageCompanion();
        int i4 = ToggleMessage + 53;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static OperationResult.Error FlutterError() {
        int i = 2 % 2;
        OperationResult.Error error = new OperationResult.Error(new Exception());
        int i2 = ToggleMessage + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return error;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PdfViewerViewModel pdfViewerViewModel = (PdfViewerViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -1206017101, new Object[]{pdfViewerViewModel, th}, 1206017103);
        int i3 = ToggleMessageCompanion + 123;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public final void IsEnabledMessage() {
        ColorUtilsCompanion(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), 1285872144, new Object[]{this}, -1285872144);
    }

    private static final Unit FlutterError(PdfViewerViewModel pdfViewerViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -1206017101, new Object[]{pdfViewerViewModel, th}, 1206017103);
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(PdfViewerViewModel pdfViewerViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pdfViewerViewModel);
        int i4 = ToggleMessage + 117;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PdfViewerViewModel pdfViewerViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -1265958679, new Object[]{pdfViewerViewModel, th}, 1265958680);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PdfViewerViewModel pdfViewerViewModel, File file) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(pdfViewerViewModel, file);
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
        int i5 = ToggleMessageCompanion + 7;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }
}
