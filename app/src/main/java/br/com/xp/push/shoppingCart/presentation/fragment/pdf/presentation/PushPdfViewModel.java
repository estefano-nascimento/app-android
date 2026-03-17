package br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfInteractor;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModelState;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import com.google.common.primitives.ImmutableDoubleArray;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.InputStream;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0014\u0010\u001cR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u0012\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010 "}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfInteractor;", "p0", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfInteractor;Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "Messages_gKt", "ToggleMessage", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfInteractor;", "ColorUtilsCompanion", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModelState;", "ToggleMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "", "WakelockPlusApiCompanion", "WakelockPlusApi", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushPdfViewModel extends BaseViewModel {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XPDynamicPushPdf FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtils;
    private final PushPdfInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<String> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<PushPdfViewModelState> ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<String> WakelockPlusApi;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = ~i3;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i2 | i3);
        int i12 = (~(i3 | i2)) | (~(i7 | i9)) | i8;
        int i13 = i5 + i2 + i4 + (62936680 * i) + ((-2032430997) * i6);
        int i14 = i13 * i13;
        int i15 = ((-476632153) * i5) + 797966336 + (1756943451 * i2) + (i10 * (-1030695846)) + ((-1030695846) * i11) + (1030695846 * i12) + ((-1507328000) * i4) + ((-264241152) * i) + ((-222822400) * i6) + (2040594432 * i14);
        int i16 = ((i5 * 1175661207) - 43826732) + (i2 * 1175659659) + (i10 * (-774)) + (i11 * (-774)) + (i12 * 774) + (i4 * 1175660433) + (i * 1188219112) + (i6 * (-816965221)) + (i14 * 1798373376);
        if (i15 + (i16 * i16 * 914292736) == 1) {
            return ColorUtilsCompanion(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i17 = 2 % 2;
        int i18 = ToggleMessage + 111;
        WakelockPlusApi = i18 % 128;
        int i19 = i18 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i20 = ToggleMessage + 33;
        WakelockPlusApi = i20 % 128;
        int i21 = i20 % 2;
        return null;
    }

    @Inject
    public PushPdfViewModel(PushPdfInteractor pushPdfInteractor, XPDynamicPushPdf xPDynamicPushPdf, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(pushPdfInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessageCompanion = pushPdfInteractor;
        this.FlutterError = xPDynamicPushPdf;
        this.ColorUtils = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.ColorUtilsCompanion = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        this.ToggleMessage = "";
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        Messages_gKt();
        int i4 = WakelockPlusApi + 99;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdf = this.FlutterError;
        if (xPDynamicPushPdf != null) {
            this.ToggleMessage = xPDynamicPushPdf.getUrl();
            this.WakelockPlusApiCompanion.setValue(xPDynamicPushPdf.getTitle());
            this.WakelockPlusApi.setValue(xPDynamicPushPdf.getHeader());
            ToggleMessage();
            return;
        }
        this.ColorUtilsCompanion.setValue(PushPdfViewModelState.PdfError.INSTANCE);
        int i4 = ToggleMessage + 121;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<InputStream> singleObserveOn = this.IsEnabledMessageCompanion.IsEnabledMessage(this.ToggleMessage).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PushPdfViewModel pushPdfViewModel = this.IsEnabledMessageCompanion;
                Disposable disposable = (Disposable) obj;
                if (i4 != 0) {
                    return PushPdfViewModel.m386$r8$lambda$Yte5eKKApNTflMObsYiVtYuP9M(pushPdfViewModel, disposable);
                }
                PushPdfViewModel.m386$r8$lambda$Yte5eKKApNTflMObsYiVtYuP9M(pushPdfViewModel, disposable);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<InputStream> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PushPdfViewModel.$r8$lambda$QO6FFLecDiTiM5YzxuaGsGDD4oY(function1, obj);
                int i5 = FlutterError + 13;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$byz5IQurzsNVHMPmA2hMAiTPryw = PushPdfViewModel.$r8$lambda$byz5IQurzsNVHMPmA2hMAiTPryw(this.ColorUtilsCompanion, (InputStream) obj);
                int i5 = FlutterError + 81;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 38 / 0;
                }
                return unit$r8$lambda$byz5IQurzsNVHMPmA2hMAiTPryw;
            }
        };
        Consumer<? super InputStream> consumer = new Consumer() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PushPdfViewModel.$r8$lambda$qqMEWJkkq1p6kul29FWA6edHudI(function12, obj);
                int i5 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM385$r8$lambda$YqoCW33TdwQi0qxMhozKNcIEG0 = PushPdfViewModel.m385$r8$lambda$YqoCW33TdwQi0qxMhozKNcIEG0(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitM385$r8$lambda$YqoCW33TdwQi0qxMhozKNcIEG0;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PushPdfViewModel.$r8$lambda$FU0twWMl9aK4xjhaEHOLtk7qIgQ(function13, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessage + 47;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 80 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 47;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(PushPdfViewModel pushPdfViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pushPdfViewModel, "");
            pushPdfViewModel.ColorUtilsCompanion.setValue(PushPdfViewModelState.PdfShowLoading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pushPdfViewModel, "");
        pushPdfViewModel.ColorUtilsCompanion.setValue(PushPdfViewModelState.PdfShowLoading.INSTANCE);
        int i3 = 60 / 0;
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(PushPdfViewModel pushPdfViewModel, InputStream inputStream) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pushPdfViewModel, "");
        MutableLiveData<PushPdfViewModelState> mutableLiveData = pushPdfViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(inputStream);
        mutableLiveData.setValue(new PushPdfViewModelState.OpenFragment(inputStream));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApi + 71;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 48 / 0;
        }
        return unit;
    }

    private static final Unit FlutterError(PushPdfViewModel pushPdfViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pushPdfViewModel, "");
            pushPdfViewModel.ColorUtilsCompanion.setValue(PushPdfViewModelState.PdfError.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pushPdfViewModel, "");
        pushPdfViewModel.ColorUtilsCompanion.setValue(PushPdfViewModelState.PdfError.INSTANCE);
        int i3 = 73 / 0;
        return Unit.INSTANCE;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.setValue(new PushPdfViewModelState.Share(this.ToggleMessage));
        int i2 = WakelockPlusApi + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel.ToggleMessage
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel.WakelockPlusApi = r2
            int r1 = r1 % r0
            androidx.lifecycle.MutableLiveData<br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModelState> r1 = r6.ColorUtilsCompanion
            java.lang.String r3 = r6.ToggleMessage
            br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf r4 = r6.FlutterError
            if (r4 == 0) goto L2a
            int r2 = r2 + 59
            int r5 = r2 % 128
            br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel.ToggleMessage = r5
            int r2 = r2 % r0
            java.lang.String r0 = r4.getTitle()
            if (r2 != 0) goto L28
            r2 = 25
            int r2 = r2 / 0
            if (r0 != 0) goto L2c
            goto L2a
        L28:
            if (r0 != 0) goto L2c
        L2a:
            java.lang.String r0 = ""
        L2c:
            br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModelState$Fullscreen r2 = new br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModelState$Fullscreen
            r2.<init>(r3, r0)
            r1.setValue(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel.FlutterError():void");
    }

    public final MutableLiveData<String> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<PushPdfViewModelState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        MutableLiveData<PushPdfViewModelState> mutableLiveData = this.ColorUtilsCompanion;
        int i4 = i3 + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{function1, obj}, -1371867978, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1371867978, ImmutableDoubleArray.Builder.IsEnabledMessage());
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{function1, obj}, -1853567765, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1853567766, ImmutableDoubleArray.Builder.IsEnabledMessage());
    }

    public static /* synthetic */ void $r8$lambda$qqMEWJkkq1p6kul29FWA6edHudI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = ToggleMessage + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$byz5IQurzsNVHMPmA2hMAiTPryw(PushPdfViewModel pushPdfViewModel, InputStream inputStream) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pushPdfViewModel, inputStream);
        int i4 = WakelockPlusApi + 81;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$Yte5eKKApNTflMOb-sYiVtYuP9M, reason: not valid java name */
    public static /* synthetic */ Unit m386$r8$lambda$Yte5eKKApNTflMObsYiVtYuP9M(PushPdfViewModel pushPdfViewModel, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(pushPdfViewModel);
        }
        IsEnabledMessageCompanion(pushPdfViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$YqoCW33TdwQi0qxMho-zKNcIEG0, reason: not valid java name */
    public static /* synthetic */ Unit m385$r8$lambda$YqoCW33TdwQi0qxMhozKNcIEG0(PushPdfViewModel pushPdfViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(pushPdfViewModel);
        if (i3 == 0) {
            int i4 = 5 / 0;
        }
        int i5 = WakelockPlusApi + 13;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void $r8$lambda$QO6FFLecDiTiM5YzxuaGsGDD4oY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{function1, obj}, -1853567765, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1853567766, ImmutableDoubleArray.Builder.IsEnabledMessage());
            throw null;
        }
        FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{function1, obj}, -1853567765, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1853567766, ImmutableDoubleArray.Builder.IsEnabledMessage());
        int i3 = ToggleMessage + 81;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 28 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$FU0twWMl9aK4xjhaEHOLtk7qIgQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{function1, obj}, -1371867978, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1371867978, ImmutableDoubleArray.Builder.IsEnabledMessage());
        } else {
            FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{function1, obj}, -1371867978, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1371867978, ImmutableDoubleArray.Builder.IsEnabledMessage());
            throw null;
        }
    }
}
