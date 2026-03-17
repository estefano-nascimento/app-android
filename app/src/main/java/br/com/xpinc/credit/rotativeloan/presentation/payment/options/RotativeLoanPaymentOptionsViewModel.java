package br.com.xpinc.credit.rotativeloan.presentation.payment.options;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.di.payment.options.RotativeLoanPaymentOptionsQualifier;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentOptionsRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.options.analytics.RotativeLoanPaymentOptionsAnalytics;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001e\u0010 \u001a\f\u0012\b\u0012\u0006*\u00020\u001e0\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0!8G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\""}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentOptionsRepository;", "p1", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/analytics/RotativeLoanPaymentOptionsAnalytics;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentOptionsRepository;Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/analytics/RotativeLoanPaymentOptionsAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "FlutterError", "()V", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "", "ColorUtilsCompanion", "(Z)V", "Ljava/lang/String;", "ColorUtils", "WakelockPlusApiCompanion", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentOptionsRepository;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/analytics/RotativeLoanPaymentOptionsAnalytics;", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewState;", "Landroidx/lifecycle/MutableLiveData;", "Messages_gKt", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentOptionsViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RotativeLoanPaymentOptionsAnalytics FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<RotativeLoanPaymentOptionsViewState> Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final RotativeLoanPaymentOptionsRepository ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i8 | i2));
        int i10 = ~((~i2) | i | i5);
        int i11 = i9 | i10;
        int i12 = (~(i2 | i8 | i)) | i10;
        int i13 = i | i5;
        int i14 = i + i5 + i6 + ((-1865910757) * i3) + ((-1665280692) * i4);
        int i15 = i14 * i14;
        int i16 = ((i * (-906343980)) - 215482368) + ((-906343980) * i5) + (i11 * (-2063747539)) + (2063747539 * i12) + ((-2063747539) * i13) + (1324875776 * i6) + ((-1540882432) * i3) + ((-912261120) * i4) + (1566179328 * i15);
        int i17 = (i * (-52584228)) + 761582770 + (i5 * (-52584228)) + (i11 * 415) + (i12 * (-415)) + (i13 * 415) + (i6 * (-52583813)) + (i3 * (-195242759)) + (i4 * 1657508740) + (i15 * (-834797568));
        int i18 = i16 + (i17 * i17 * 1251344384);
        return i18 != 1 ? i18 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    @Inject
    public RotativeLoanPaymentOptionsViewModel(@RotativeLoanPaymentOptionsQualifier String str, RotativeLoanPaymentOptionsRepository rotativeLoanPaymentOptionsRepository, RotativeLoanPaymentOptionsAnalytics rotativeLoanPaymentOptionsAnalytics, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsRepository, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtils = str;
        this.ColorUtilsCompanion = rotativeLoanPaymentOptionsRepository;
        this.FlutterError = rotativeLoanPaymentOptionsAnalytics;
        this.IsEnabledMessageCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.Messages_gKt = new MutableLiveData<>(new RotativeLoanPaymentOptionsViewState(false, false, false, null, null, null, null, null, null, null, 0, null, null, 8191, null));
        FlutterError();
    }

    public final LiveData<RotativeLoanPaymentOptionsViewState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        MutableLiveData<RotativeLoanPaymentOptionsViewState> mutableLiveData = this.Messages_gKt;
        int i5 = i3 + 99;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return mutableLiveData;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel) {
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewStateWakelockPlusApiCompanionExternalSyntheticLambda0;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsViewModel, "");
        MutableLiveData<RotativeLoanPaymentOptionsViewState> mutableLiveData = rotativeLoanPaymentOptionsViewModel.Messages_gKt;
        RotativeLoanPaymentOptionsViewState value = mutableLiveData.getValue();
        Object obj = null;
        if (value != null) {
            int i2 = Messages_gKt + 75;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            rotativeLoanPaymentOptionsViewStateWakelockPlusApiCompanionExternalSyntheticLambda0 = value.WakelockPlusApiCompanionExternalSyntheticLambda0();
        } else {
            int i4 = ToggleMessageCompanion + 87;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            rotativeLoanPaymentOptionsViewStateWakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        }
        mutableLiveData.setValue(rotativeLoanPaymentOptionsViewStateWakelockPlusApiCompanionExternalSyntheticLambda0);
        Unit unit = Unit.INSTANCE;
        int i6 = Messages_gKt + 107;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 73;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewStateFlutterError;
        RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel = (RotativeLoanPaymentOptionsViewModel) objArr[0];
        RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModel = (RotativeLoanPaymentOptionsModel) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsViewModel, "");
        MutableLiveData<RotativeLoanPaymentOptionsViewState> mutableLiveData = rotativeLoanPaymentOptionsViewModel.Messages_gKt;
        RotativeLoanPaymentOptionsViewState value = mutableLiveData.getValue();
        if (value != null) {
            int i4 = Messages_gKt + 59;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.checkNotNull(rotativeLoanPaymentOptionsModel);
                rotativeLoanPaymentOptionsViewStateFlutterError = value.FlutterError(rotativeLoanPaymentOptionsModel);
                int i5 = 71 / 0;
            } else {
                Intrinsics.checkNotNull(rotativeLoanPaymentOptionsModel);
                rotativeLoanPaymentOptionsViewStateFlutterError = value.FlutterError(rotativeLoanPaymentOptionsModel);
            }
        } else {
            int i6 = Messages_gKt + 29;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            rotativeLoanPaymentOptionsViewStateFlutterError = null;
        }
        mutableLiveData.setValue(rotativeLoanPaymentOptionsViewStateFlutterError);
        return Unit.INSTANCE;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel, Throwable th) {
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewStateColorUtils;
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsViewModel, "");
        MutableLiveData<RotativeLoanPaymentOptionsViewState> mutableLiveData = rotativeLoanPaymentOptionsViewModel.Messages_gKt;
        RotativeLoanPaymentOptionsViewState value = mutableLiveData.getValue();
        if (value != null) {
            int i4 = Messages_gKt + 11;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.checkNotNull(th);
            rotativeLoanPaymentOptionsViewStateColorUtils = value.ColorUtils(ThrowableExtKt.ColorUtils(th));
        } else {
            rotativeLoanPaymentOptionsViewStateColorUtils = null;
        }
        mutableLiveData.setValue(rotativeLoanPaymentOptionsViewStateColorUtils);
        return Unit.INSTANCE;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        Single<RotativeLoanPaymentOptionsModel> singleObserveOn = this.ColorUtilsCompanion.ColorUtils(this.ColorUtils).subscribeOn(this.IsEnabledMessage).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 119;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanPaymentOptionsViewModel.ColorUtils(this.IsEnabledMessage);
                    throw null;
                }
                Unit unitColorUtils = RotativeLoanPaymentOptionsViewModel.ColorUtils(this.IsEnabledMessage);
                int i4 = FlutterError + 75;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        };
        Single<RotativeLoanPaymentOptionsModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 81;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentOptionsViewModel.ColorUtilsCompanion(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) RotativeLoanPaymentOptionsViewModel.ColorUtilsCompanion(246385064, DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), -246385062, DeferredScalarSubscriber.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage, (RotativeLoanPaymentOptionsModel) obj});
                int i5 = ColorUtils + 109;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Consumer<? super RotativeLoanPaymentOptionsModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsViewModel$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanPaymentOptionsViewModel.IsEnabledMessageCompanion(function12, obj);
                    throw null;
                }
                RotativeLoanPaymentOptionsViewModel.IsEnabledMessageCompanion(function12, obj);
                int i4 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RotativeLoanPaymentOptionsViewModel.FlutterError(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtils + 97;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentOptionsViewModel.IsEnabledMessage(function13, obj);
                int i5 = IsEnabledMessage + 125;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ToggleMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.FlutterError(p0);
        int i4 = Messages_gKt + 71;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError.IsEnabledMessage(p0, p1);
        int i4 = ToggleMessageCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState_CREATION;
        RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel = (RotativeLoanPaymentOptionsViewModel) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 43;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (zBooleanValue) {
            int i5 = i2 + 33;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            MutableLiveData<RotativeLoanPaymentOptionsViewState> mutableLiveData = rotativeLoanPaymentOptionsViewModel.Messages_gKt;
            RotativeLoanPaymentOptionsViewState value = mutableLiveData.getValue();
            mutableLiveData.setValue(value != null ? value.WakelockPlusApiCompanioncodec2() : null);
            return null;
        }
        MutableLiveData<RotativeLoanPaymentOptionsViewState> mutableLiveData2 = rotativeLoanPaymentOptionsViewModel.Messages_gKt;
        RotativeLoanPaymentOptionsViewState value2 = mutableLiveData2.getValue();
        if (value2 != null) {
            rotativeLoanPaymentOptionsViewState_CREATION = value2._CREATION();
            int i7 = ToggleMessageCompanion + 109;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
        } else {
            rotativeLoanPaymentOptionsViewState_CREATION = null;
        }
        mutableLiveData2.setValue(rotativeLoanPaymentOptionsViewState_CREATION);
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel = (RotativeLoanPaymentOptionsViewModel) objArr[0];
        RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModel = (RotativeLoanPaymentOptionsModel) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(-2103902563, DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), 2103902564, DeferredScalarSubscriber.IsEnabledMessageCompanion(), new Object[]{rotativeLoanPaymentOptionsViewModel, rotativeLoanPaymentOptionsModel});
        int i4 = ToggleMessageCompanion + 111;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public final void ColorUtilsCompanion(boolean p0) {
        ColorUtilsCompanion(1280548695, DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), -1280548695, DeferredScalarSubscriber.IsEnabledMessageCompanion(), new Object[]{this, Boolean.valueOf(p0)});
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel, RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModel) {
        return (Unit) ColorUtilsCompanion(-2103902563, DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), 2103902564, DeferredScalarSubscriber.IsEnabledMessageCompanion(), new Object[]{rotativeLoanPaymentOptionsViewModel, rotativeLoanPaymentOptionsModel});
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanPaymentOptionsViewModel, th);
        int i4 = Messages_gKt + 109;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel, RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModel) {
        return (Unit) ColorUtilsCompanion(246385064, DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), -246385062, DeferredScalarSubscriber.IsEnabledMessageCompanion(), new Object[]{rotativeLoanPaymentOptionsViewModel, rotativeLoanPaymentOptionsModel});
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ToggleMessageCompanion + 23;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanPaymentOptionsViewModel);
        int i4 = Messages_gKt + 59;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = Messages_gKt + 85;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
