package br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.widgets.pdf.domain.IPdfViewerInteractor;
import br.com.xpinc.acquisition.widgets.pdf.presentation.mapper.PdfViewerPresentationMapper;
import br.com.xpinc.acquisition.widgets.pdf.presentation.model.PdfViewerWidgetData;
import br.com.xpinc.acquisition.widgets.pdf.presentation.model.PdfViewerWidgetVO;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\u000b\b\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R)\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00180\u00178\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0013\u0010\u001dR$\u0010\u001b\u001a\f\u0012\b\u0012\u0006*\u00020\u001f0\u001f0\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u0011\u0010\u001d"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/presentation/viewmodel/PdfViewerWidgetViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/acquisition/widgets/pdf/domain/IPdfViewerInteractor;", "p0", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/mapper/PdfViewerPresentationMapper;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xpinc/acquisition/widgets/pdf/domain/IPdfViewerInteractor;Lbr/com/xpinc/acquisition/widgets/pdf/presentation/mapper/PdfViewerPresentationMapper;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetData;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetData;)V", "ColorUtils", "Lbr/com/xpinc/acquisition/widgets/pdf/domain/IPdfViewerInteractor;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/mapper/PdfViewerPresentationMapper;", "IsEnabledMessageCompanion", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetVO;", "", "WakelockPlusApiCompanion", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "FlutterError", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerWidgetViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IPdfViewerInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PdfViewerPresentationMapper ColorUtils;
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<AcquisitionState> FlutterError;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~((~i2) | i7);
        int i9 = ~(i | i7);
        int i10 = i8 | i9;
        int i11 = i9 | i2;
        int i12 = ~(i7 | i2);
        int i13 = i5 + i2 + i6 + (1577873432 * i4) + (977123338 * i3);
        int i14 = i13 * i13;
        int i15 = (((-1026819430) * i5) - 865599488) + ((-647756440) * i2) + (i10 * 189531495) + ((-189531495) * i11) + (189531495 * i12) + ((-837287936) * i6) + ((-767557632) * i4) + (1290797056 * i3) + ((-539361280) * i14);
        int i16 = (i5 * (-1177406726)) + 1326046462 + (i2 * (-1177405720)) + (i10 * 503) + (i11 * AppToAppConstants.ERROR_INVALID_CARDINPUT) + (i12 * 503) + (i6 * (-1177406223)) + (i4 * 1546282648) + (i3 * (-1884272278)) + (i14 * 70909952);
        int i17 = i15 + (i16 * i16 * 451280896);
        if (i17 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i17 != 2) {
            return FlutterError(objArr);
        }
        final PdfViewerWidgetViewModel pdfViewerWidgetViewModel = (PdfViewerWidgetViewModel) objArr[0];
        PdfViewerWidgetData pdfViewerWidgetData = (PdfViewerWidgetData) objArr[1];
        int i18 = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerWidgetData, "");
        CompositeDisposable compositeDisposable = pdfViewerWidgetViewModel.getCompositeDisposable();
        Single<byte[]> singleDelay = pdfViewerWidgetViewModel.ColorUtilsCompanion.FlutterError(pdfViewerWidgetData.getUrl()).delay(100L, TimeUnit.MILLISECONDS, pdfViewerWidgetViewModel.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel.PdfViewerWidgetViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i19 = 2 % 2;
                int i20 = IsEnabledMessageCompanion + 85;
                FlutterError = i20 % 128;
                int i21 = i20 % 2;
                PdfViewerWidgetVO pdfViewerWidgetVOColorUtils = PdfViewerWidgetViewModel.ColorUtils(this.ColorUtilsCompanion, (byte[]) obj);
                int i22 = FlutterError + 17;
                IsEnabledMessageCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    return pdfViewerWidgetVOColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleObserveOn = singleDelay.map(new Function() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel.PdfViewerWidgetViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i19 = 2 % 2;
                int i20 = FlutterError + 61;
                ColorUtilsCompanion = i20 % 128;
                int i21 = i20 % 2;
                PdfViewerWidgetVO pdfViewerWidgetVOIsEnabledMessageCompanion = PdfViewerWidgetViewModel.IsEnabledMessageCompanion(function1, obj);
                int i22 = ColorUtilsCompanion + 17;
                FlutterError = i22 % 128;
                int i23 = i22 % 2;
                return pdfViewerWidgetVOIsEnabledMessageCompanion;
            }
        }).subscribeOn(pdfViewerWidgetViewModel.IsEnabledMessage).observeOn(pdfViewerWidgetViewModel.IsEnabledMessageCompanion);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel.PdfViewerWidgetViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i19 = 2 % 2;
                int i20 = IsEnabledMessage + 17;
                IsEnabledMessageCompanion = i20 % 128;
                int i21 = i20 % 2;
                PdfViewerWidgetViewModel pdfViewerWidgetViewModel2 = this.ColorUtilsCompanion;
                if (i21 == 0) {
                    return PdfViewerWidgetViewModel.IsEnabledMessage(pdfViewerWidgetViewModel2);
                }
                PdfViewerWidgetViewModel.IsEnabledMessage(pdfViewerWidgetViewModel2);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel.PdfViewerWidgetViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i19 = 2 % 2;
                int i20 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i20 % 128;
                int i21 = i20 % 2;
                PdfViewerWidgetViewModel.FlutterError(function12, obj);
                if (i21 != 0) {
                    int i22 = 49 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        pdfViewerWidgetViewModel.plus(compositeDisposable, SubscribersKt.subscribeBy(singleDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel.PdfViewerWidgetViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i19 = 2 % 2;
                int i20 = ColorUtilsCompanion + 45;
                ColorUtils = i20 % 128;
                if (i20 % 2 == 0) {
                    PdfViewerWidgetViewModel.FlutterError(this.IsEnabledMessage, (Throwable) obj);
                    throw null;
                }
                Unit unitFlutterError = PdfViewerWidgetViewModel.FlutterError(this.IsEnabledMessage, (Throwable) obj);
                int i21 = ColorUtils + 81;
                ColorUtilsCompanion = i21 % 128;
                if (i21 % 2 != 0) {
                    int i22 = 79 / 0;
                }
                return unitFlutterError;
            }
        }, new Function1() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel.PdfViewerWidgetViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i19 = 2 % 2;
                int i20 = IsEnabledMessage + 77;
                ColorUtils = i20 % 128;
                int i21 = i20 % 2;
                Unit unitFlutterError = PdfViewerWidgetViewModel.FlutterError(this.IsEnabledMessageCompanion, (PdfViewerWidgetVO) obj);
                int i22 = IsEnabledMessage + 97;
                ColorUtils = i22 % 128;
                int i23 = i22 % 2;
                return unitFlutterError;
            }
        }));
        int i19 = ToggleMessageCompanion + 109;
        Messages_gKt = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    @Inject
    public PdfViewerWidgetViewModel(IPdfViewerInteractor iPdfViewerInteractor, PdfViewerPresentationMapper pdfViewerPresentationMapper, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iPdfViewerInteractor, "");
        Intrinsics.checkNotNullParameter(pdfViewerPresentationMapper, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtilsCompanion = iPdfViewerInteractor;
        this.ColorUtils = pdfViewerPresentationMapper;
        this.IsEnabledMessageCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.FlutterError = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>(Boolean.FALSE);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        super.onCreate();
        if (this.FlutterError.getValue() == null) {
            int i2 = Messages_gKt + 99;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.WakelockPlusApiCompanion.setValue(Boolean.TRUE);
            int i4 = ToggleMessageCompanion + 23;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static final PdfViewerWidgetVO IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (PdfViewerWidgetVO) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final PdfViewerWidgetVO IsEnabledMessageCompanion(PdfViewerWidgetViewModel pdfViewerWidgetViewModel, byte[] bArr) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerWidgetViewModel, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        PdfViewerPresentationMapper pdfViewerPresentationMapper = pdfViewerWidgetViewModel.ColorUtils;
        PdfViewerWidgetVO pdfViewerWidgetVOColorUtilsCompanion = PdfViewerPresentationMapper.ColorUtilsCompanion(bArr);
        int i4 = ToggleMessageCompanion + 77;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return pdfViewerWidgetVOColorUtilsCompanion;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        Messages_gKt = i2 % 128;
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

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PdfViewerWidgetViewModel pdfViewerWidgetViewModel = (PdfViewerWidgetViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerWidgetViewModel, "");
        pdfViewerWidgetViewModel.FlutterError.setValue(AcquisitionState.Loading.INSTANCE);
        pdfViewerWidgetViewModel.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 21;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(PdfViewerWidgetViewModel pdfViewerWidgetViewModel, PdfViewerWidgetVO pdfViewerWidgetVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerWidgetViewModel, "");
        MutableLiveData<AcquisitionState> mutableLiveData = pdfViewerWidgetViewModel.FlutterError;
        Intrinsics.checkNotNull(pdfViewerWidgetVO);
        mutableLiveData.setValue(new AcquisitionState.Success(pdfViewerWidgetVO));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PdfViewerWidgetViewModel pdfViewerWidgetViewModel = (PdfViewerWidgetViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerWidgetViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        pdfViewerWidgetViewModel.FlutterError.setValue(new AcquisitionState.Error(null, null, 2, null));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
        return unit;
    }

    public final void IsEnabledMessage(PdfViewerWidgetData p0) {
        int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        int iColorUtils2 = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        FlutterError(iColorUtils, 1739573793, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this, p0}, -1739573791, iColorUtils2);
    }

    public final MutableLiveData<AcquisitionState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<AcquisitionState> mutableLiveData = this.FlutterError;
        int i5 = i3 + 69;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 121;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i2 + 81;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return mutableLiveData;
    }

    private static final Unit IsEnabledMessageCompanion(PdfViewerWidgetViewModel pdfViewerWidgetViewModel, Throwable th) {
        Object[] objArr = {pdfViewerWidgetViewModel, th};
        return (Unit) FlutterError(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1762844569, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), objArr, -1762844568, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    private static final Unit IsEnabledMessageCompanion(PdfViewerWidgetViewModel pdfViewerWidgetViewModel) {
        Object[] objArr = {pdfViewerWidgetViewModel};
        return (Unit) FlutterError(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 936581329, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), objArr, -936581329, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessage(PdfViewerWidgetViewModel pdfViewerWidgetViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {pdfViewerWidgetViewModel};
            return (Unit) FlutterError(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 936581329, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), objArr, -936581329, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        }
        Object[] objArr2 = {pdfViewerWidgetViewModel};
        int i3 = 9 / 0;
        return (Unit) FlutterError(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 936581329, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), objArr2, -936581329, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ PdfViewerWidgetVO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        PdfViewerWidgetVO pdfViewerWidgetVOIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = Messages_gKt + 7;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 79 / 0;
        }
        return pdfViewerWidgetVOIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(PdfViewerWidgetViewModel pdfViewerWidgetViewModel, PdfViewerWidgetVO pdfViewerWidgetVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(pdfViewerWidgetViewModel, pdfViewerWidgetVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(pdfViewerWidgetViewModel, pdfViewerWidgetVO);
        int i3 = Messages_gKt + 23;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ PdfViewerWidgetVO ColorUtils(PdfViewerWidgetViewModel pdfViewerWidgetViewModel, byte[] bArr) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(pdfViewerWidgetViewModel, bArr);
        }
        IsEnabledMessageCompanion(pdfViewerWidgetViewModel, bArr);
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = Messages_gKt + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(PdfViewerWidgetViewModel pdfViewerWidgetViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        int iColorUtils2 = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        Unit unit = (Unit) FlutterError(iColorUtils, 1762844569, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{pdfViewerWidgetViewModel, th}, -1762844568, iColorUtils2);
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }
}
