package br.com.xpinc.credit.rotativeloan.presentation.payment.resume;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumePaymentValueQualifier;
import br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeProposalCodeQualifier;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentResumeModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentResumeRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanPaymentResumeAnalytics;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import com.google.android.gms.internal.measurement.zzee;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B?\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u001e\u0010 \u001a\f\u0012\b\u0012\u0006*\u00020\u001e0\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001e0!8G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020$0!8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\""}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "", "p0", "p1", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalytics;", "p2", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentResumeRepository;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalytics;Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentResumeRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "IsEnabledMessage", "()V", "ColorUtils", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "Messages_gKt", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalytics;", "WakelockPlusApi", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentResumeRepository;", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewState;", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewAction;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentResumeViewModel extends BaseViewModel {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanPaymentResumeViewAction> ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanPaymentResumeAnalytics ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<RotativeLoanPaymentResumeViewState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final RotativeLoanPaymentResumeRepository IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = ~i3;
        int i9 = (~(i7 | i8)) | (~(i5 | i3)) | (~(i | i3));
        int i10 = ~i;
        int i11 = (~(i10 | i3)) | i5;
        int i12 = (~(i3 | i5 | i)) | (~(i8 | i10));
        int i13 = i5 + i + i2 + ((-373584967) * i6) + ((-1711780345) * i4);
        int i14 = i13 * i13;
        int i15 = (i5 * 1075882953) + 1902575616 + (1075882953 * i) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i2) + ((-375259136) * i6) + ((-1109524480) * i4) + (585564160 * i14);
        int i16 = ((i5 * 235012993) - 778813113) + (i * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i2 * 235013625) + (i6 * 915899377) + (i4 * (-1709701169)) + (i14 * 1974403072);
        int i17 = i15 + (i16 * i16 * (-848756736));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public RotativeLoanPaymentResumeViewModel(@RotativeLoanPaymentResumeProposalCodeQualifier String str, @RotativeLoanPaymentResumePaymentValueQualifier String str2, RotativeLoanPaymentResumeAnalytics rotativeLoanPaymentResumeAnalytics, RotativeLoanPaymentResumeRepository rotativeLoanPaymentResumeRepository, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeAnalytics, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = str2;
        this.ColorUtils = rotativeLoanPaymentResumeAnalytics;
        this.IsEnabledMessage = rotativeLoanPaymentResumeRepository;
        this.ColorUtilsCompanion = scheduler;
        this.Messages_gKt = scheduler2;
        this.WakelockPlusApiCompanion = new MutableLiveData<>(new RotativeLoanPaymentResumeViewState(false, false, false, null, null, null, null, false, null, 511, null));
        this.ToggleMessage = new SingleLiveEvent<>();
        IsEnabledMessage();
    }

    public final LiveData<RotativeLoanPaymentResumeViewState> ColorUtilsCompanion() {
        MutableLiveData<RotativeLoanPaymentResumeViewState> mutableLiveData;
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 == 0) {
            mutableLiveData = this.WakelockPlusApiCompanion;
            int i4 = 20 / 0;
        } else {
            mutableLiveData = this.WakelockPlusApiCompanion;
        }
        int i5 = i3 + 51;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final LiveData<RotativeLoanPaymentResumeViewAction> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 63;
        ToggleMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            SingleLiveEvent<RotativeLoanPaymentResumeViewAction> singleLiveEvent = this.ToggleMessage;
            throw null;
        }
        SingleLiveEvent<RotativeLoanPaymentResumeViewAction> singleLiveEvent2 = this.ToggleMessage;
        int i4 = i2 + 41;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent2;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i2 % 128;
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeViewModel, "");
            rotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion.getValue();
            rotativeLoanPaymentResumeViewState.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeViewModel, "");
        MutableLiveData<RotativeLoanPaymentResumeViewState> mutableLiveData = rotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion;
        RotativeLoanPaymentResumeViewState value = mutableLiveData.getValue();
        if (value != null) {
            rotativeLoanPaymentResumeViewState = (RotativeLoanPaymentResumeViewState) RotativeLoanPaymentResumeViewState.FlutterError(804315318, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -804315318, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{value});
        } else {
            int i3 = ToggleMessage + 59;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        mutableLiveData.setValue(rotativeLoanPaymentResumeViewState);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 38 / 0;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewStateColorUtilsCompanion;
        RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel = (RotativeLoanPaymentResumeViewModel) objArr[0];
        RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel = (RotativeLoanPaymentResumeModel) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeViewModel, "");
        MutableLiveData<RotativeLoanPaymentResumeViewState> mutableLiveData = rotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion;
        RotativeLoanPaymentResumeViewState value = mutableLiveData.getValue();
        if (value != null) {
            int i2 = ToggleMessage + 33;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNull(rotativeLoanPaymentResumeModel);
            rotativeLoanPaymentResumeViewStateColorUtilsCompanion = value.ColorUtilsCompanion(rotativeLoanPaymentResumeModel);
        } else {
            rotativeLoanPaymentResumeViewStateColorUtilsCompanion = null;
        }
        mutableLiveData.setValue(rotativeLoanPaymentResumeViewStateColorUtilsCompanion);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 117;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 5;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState;
        RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel = (RotativeLoanPaymentResumeViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeViewModel, "");
        MutableLiveData<RotativeLoanPaymentResumeViewState> mutableLiveData = rotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion;
        RotativeLoanPaymentResumeViewState value = mutableLiveData.getValue();
        if (value != null) {
            int i2 = WakelockPlusApiCompanion + 99;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNull(th);
            rotativeLoanPaymentResumeViewState = (RotativeLoanPaymentResumeViewState) RotativeLoanPaymentResumeViewState.FlutterError(-1552328892, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1552328893, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{value, ThrowableExtKt.ColorUtils(th)});
            int i4 = ToggleMessage + 25;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            rotativeLoanPaymentResumeViewState = null;
        }
        mutableLiveData.setValue(rotativeLoanPaymentResumeViewState);
        Unit unit = Unit.INSTANCE;
        int i6 = WakelockPlusApiCompanion + 55;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        Single<RotativeLoanPaymentResumeModel> singleObserveOn = this.IsEnabledMessage.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.FlutterError).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    RotativeLoanPaymentResumeViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = RotativeLoanPaymentResumeViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                int i4 = IsEnabledMessage + 111;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Single<RotativeLoanPaymentResumeModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentResumeViewModel.FlutterError(function1, obj);
                int i5 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.FlutterError, (RotativeLoanPaymentResumeModel) obj};
                Unit unit = (Unit) RotativeLoanPaymentResumeViewModel.ColorUtilsCompanion(-1146348720, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), 1146348720, zzee.ColorUtils(), objArr);
                int i5 = ColorUtilsCompanion + 63;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        };
        Consumer<? super RotativeLoanPaymentResumeModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentResumeViewModel.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessageCompanion + 125;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RotativeLoanPaymentResumeViewModel.FlutterError(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtils + 95;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 8 / 0;
                }
                return unitFlutterError;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    Object[] objArr = {function13, obj};
                    RotativeLoanPaymentResumeViewModel.ColorUtilsCompanion(-972333076, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), 972333078, zzee.ColorUtils(), objArr);
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr2 = {function13, obj};
                RotativeLoanPaymentResumeViewModel.ColorUtilsCompanion(-972333076, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), 972333078, zzee.ColorUtils(), objArr2);
                int i4 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 / 0;
        }
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessage(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessage(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 55;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d A[PHI: r4
      0x003d: PHI (r4v5 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState>) = 
      (r4v1 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState>)
      (r4v6 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState>)
     binds: [B:8:0x002d, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f A[PHI: r1 r4
      0x002f: PHI (r1v6 br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState) = 
      (r1v5 br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState)
      (r1v14 br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState)
     binds: [B:8:0x002d, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r4v2 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState>) = 
      (r4v1 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState>)
      (r4v6 androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState>)
     binds: [B:8:0x002d, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState> r4 = r4.WakelockPlusApiCompanion
            java.lang.Object r1 = r4.getValue()
            br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState r1 = (br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState) r1
            r2 = 24
            int r2 = r2 / 0
            if (r1 == 0) goto L3d
            goto L2f
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState> r4 = r4.WakelockPlusApiCompanion
            java.lang.Object r1 = r4.getValue()
            br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState r1 = (br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState) r1
            if (r1 == 0) goto L3d
        L2f:
            int r2 = br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel.ToggleMessage
            int r2 = r2 + 39
            int r3 = r2 % 128
            br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion = r3
            int r2 = r2 % r0
            br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewState r1 = r1.WakelockPlusApi()
            goto L3e
        L3d:
            r1 = 0
        L3e:
            r4.setValue(r1)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel.ToggleMessage
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L52
            r0 = 43
            int r0 = r0 / 0
        L52:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel.FlutterError(br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel):kotlin.Unit");
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel, RotativeLoanFeedbackModel rotativeLoanFeedbackModel) {
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewStateWakelockPlusApiCompanioncodec2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeViewModel, "");
        MutableLiveData<RotativeLoanPaymentResumeViewState> mutableLiveData = rotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion;
        RotativeLoanPaymentResumeViewState value = mutableLiveData.getValue();
        Object obj = null;
        if (value != null) {
            int i2 = ToggleMessage + 31;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                value.WakelockPlusApiCompanioncodec2();
                throw null;
            }
            rotativeLoanPaymentResumeViewStateWakelockPlusApiCompanioncodec2 = value.WakelockPlusApiCompanioncodec2();
        } else {
            rotativeLoanPaymentResumeViewStateWakelockPlusApiCompanioncodec2 = null;
        }
        mutableLiveData.setValue(rotativeLoanPaymentResumeViewStateWakelockPlusApiCompanioncodec2);
        SingleLiveEvent<RotativeLoanPaymentResumeViewAction> singleLiveEvent = rotativeLoanPaymentResumeViewModel.ToggleMessage;
        RotativeLoanFeedbackVO rotativeLoanFeedbackVO = new RotativeLoanFeedbackVO(null, null, null, null, 15, null);
        Intrinsics.checkNotNull(rotativeLoanFeedbackModel);
        singleLiveEvent.postValue(new RotativeLoanPaymentResumeViewAction.FeedbackSuccess(rotativeLoanFeedbackVO.map(rotativeLoanFeedbackModel, RotativeLoanFeedbackVO.AnalyticsType.PAYMENT)));
        Unit unit = Unit.INSTANCE;
        int i3 = ToggleMessage + 93;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        ToggleMessage = i2 % 128;
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewStateWakelockPlusApiCompanioncodec2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeViewModel, "");
            rotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion.getValue();
            rotativeLoanPaymentResumeViewStateWakelockPlusApiCompanioncodec2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeViewModel, "");
        MutableLiveData<RotativeLoanPaymentResumeViewState> mutableLiveData = rotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion;
        RotativeLoanPaymentResumeViewState value = mutableLiveData.getValue();
        if (value != null) {
            rotativeLoanPaymentResumeViewStateWakelockPlusApiCompanioncodec2 = value.WakelockPlusApiCompanioncodec2();
        } else {
            int i3 = WakelockPlusApiCompanion + 79;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        mutableLiveData.setValue(rotativeLoanPaymentResumeViewStateWakelockPlusApiCompanioncodec2);
        SingleLiveEvent<RotativeLoanPaymentResumeViewAction> singleLiveEvent = rotativeLoanPaymentResumeViewModel.ToggleMessage;
        Intrinsics.checkNotNull(th);
        singleLiveEvent.setValue(new RotativeLoanPaymentResumeViewAction.FeedbackError(ThrowableExtKt.ColorUtils(th)));
        return Unit.INSTANCE;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError();
        Single<RotativeLoanFeedbackModel> singleObserveOn = this.IsEnabledMessage.ColorUtils(this.IsEnabledMessageCompanion, this.FlutterError).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanPaymentResumeViewModel.IsEnabledMessageCompanion(this.FlutterError);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = RotativeLoanPaymentResumeViewModel.IsEnabledMessageCompanion(this.FlutterError);
                int i4 = ColorUtilsCompanion + 81;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Single<RotativeLoanFeedbackModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 19;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    RotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                RotativeLoanPaymentResumeViewModel.WakelockPlusApiCompanion(function1, obj);
                int i4 = FlutterError + 49;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel = this.FlutterError;
                RotativeLoanFeedbackModel rotativeLoanFeedbackModel = (RotativeLoanFeedbackModel) obj;
                if (i4 == 0) {
                    return RotativeLoanPaymentResumeViewModel.FlutterError(rotativeLoanPaymentResumeViewModel, rotativeLoanFeedbackModel);
                }
                RotativeLoanPaymentResumeViewModel.FlutterError(rotativeLoanPaymentResumeViewModel, rotativeLoanFeedbackModel);
                throw null;
            }
        };
        Consumer<? super RotativeLoanFeedbackModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentResumeViewModel.ColorUtilsCompanion(function12, obj);
                int i5 = ColorUtilsCompanion + 43;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return RotativeLoanPaymentResumeViewModel.IsEnabledMessageCompanion(rotativeLoanPaymentResumeViewModel, th);
                }
                RotativeLoanPaymentResumeViewModel.IsEnabledMessageCompanion(rotativeLoanPaymentResumeViewModel, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanPaymentResumeViewModel.ColorUtils(function13, obj);
                    int i4 = 19 / 0;
                } else {
                    RotativeLoanPaymentResumeViewModel.ColorUtils(function13, obj);
                }
                int i5 = ColorUtils + 67;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 71;
        ToggleMessage = i5 % 128;
        Object obj2 = null;
        if (i5 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel = (RotativeLoanPaymentResumeViewModel) objArr[0];
        RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel = (RotativeLoanPaymentResumeModel) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr2 = {rotativeLoanPaymentResumeViewModel, rotativeLoanPaymentResumeModel};
            return (Unit) ColorUtilsCompanion(-1390440568, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), 1390440571, zzee.ColorUtils(), objArr2);
        }
        int iColorUtils = zzee.ColorUtils();
        throw null;
    }

    private static final Unit IsEnabledMessage(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel, Throwable th) {
        Object[] objArr = {rotativeLoanPaymentResumeViewModel, th};
        return (Unit) ColorUtilsCompanion(761106322, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -761106318, zzee.ColorUtils(), objArr);
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int iColorUtils = zzee.ColorUtils();
        ColorUtilsCompanion(1701012956, zzee.ColorUtils(), iColorUtils, zzee.ColorUtils(), -1701012955, zzee.ColorUtils(), new Object[]{function1, obj});
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel, RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel) {
        Object[] objArr = {rotativeLoanPaymentResumeViewModel, rotativeLoanPaymentResumeModel};
        return (Unit) ColorUtilsCompanion(-1390440568, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), 1390440571, zzee.ColorUtils(), objArr);
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzee.ColorUtils();
        Unit unit = (Unit) ColorUtilsCompanion(761106322, zzee.ColorUtils(), iColorUtils, zzee.ColorUtils(), -761106318, zzee.ColorUtils(), new Object[]{rotativeLoanPaymentResumeViewModel, th});
        int i4 = WakelockPlusApiCompanion + 25;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanPaymentResumeViewModel);
        int i4 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = WakelockPlusApiCompanion + 123;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 19;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel, RotativeLoanFeedbackModel rotativeLoanFeedbackModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(rotativeLoanPaymentResumeViewModel, rotativeLoanFeedbackModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanPaymentResumeViewModel, rotativeLoanFeedbackModel);
        int i3 = ToggleMessage + 11;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(rotativeLoanPaymentResumeViewModel);
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        int i5 = ToggleMessage + 29;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = zzee.ColorUtils();
            ColorUtilsCompanion(1701012956, zzee.ColorUtils(), iColorUtils, zzee.ColorUtils(), -1701012955, zzee.ColorUtils(), new Object[]{function1, obj});
            return;
        }
        int iColorUtils2 = zzee.ColorUtils();
        ColorUtilsCompanion(1701012956, zzee.ColorUtils(), iColorUtils2, zzee.ColorUtils(), -1701012955, zzee.ColorUtils(), new Object[]{function1, obj});
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(rotativeLoanPaymentResumeViewModel, th);
        }
        ColorUtilsCompanion(rotativeLoanPaymentResumeViewModel, th);
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 117;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i4 = WakelockPlusApiCompanion + 121;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int iColorUtils = zzee.ColorUtils();
        ColorUtilsCompanion(-972333076, zzee.ColorUtils(), iColorUtils, zzee.ColorUtils(), 972333078, zzee.ColorUtils(), new Object[]{function1, obj});
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanPaymentResumeViewModel rotativeLoanPaymentResumeViewModel, RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel) {
        Object[] objArr = {rotativeLoanPaymentResumeViewModel, rotativeLoanPaymentResumeModel};
        return (Unit) ColorUtilsCompanion(-1146348720, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), 1146348720, zzee.ColorUtils(), objArr);
    }
}
