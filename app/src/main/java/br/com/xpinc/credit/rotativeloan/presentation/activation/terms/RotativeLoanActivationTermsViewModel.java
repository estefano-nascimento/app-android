package br.com.xpinc.credit.rotativeloan.presentation.activation.terms;

import androidx.view.LiveData;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationTermsModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationTermsRepository;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewState;
import br.com.xpinc.credit.rotativeloan.presentation.activation.terms.analytics.RotativeLoanActivationTermsAnalytics;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001b8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001c"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationTermsRepository;", "p0", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalytics;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationTermsRepository;Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "IsEnabledMessage", "()V", "", "FlutterError", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationTermsRepository;", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/analytics/RotativeLoanActivationTermsAnalytics;", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewState;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/RotativeLoanActivationTermsViewAction;", "Messages_gKt", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationTermsViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanActivationTermsViewAction> Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RotativeLoanActivationTermsAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanActivationTermsViewState> ColorUtilsCompanion;
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final RotativeLoanActivationTermsRepository ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~((~i6) | i7 | i);
        int i9 = (~(i7 | (~i))) | (~(i | i6));
        int i10 = (~(i6 | i5)) | i;
        int i11 = i + i5 + i4 + ((-407681510) * i3) + ((-298114539) * i2);
        int i12 = i11 * i11;
        int i13 = ((-1498977624) * i) + 672923648 + (2103481690 * i5) + (i8 * 346253991) + (346253991 * i9) + ((-346253991) * i10) + ((-1845231616) * i4) + ((-328728576) * i3) + ((-2108424192) * i2) + ((-1296629760) * i12);
        int i14 = ((i * 57881544) - 1472685786) + (i5 * 57881954) + (i8 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i9 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i10 * 205) + (i4 * 57881749) + (i3 * 289608994) + (i2 * 969284153) + (i12 * 813891584);
        int i15 = i13 + (i14 * i14 * 454098944);
        return i15 != 1 ? i15 != 2 ? i15 != 3 ? i15 != 4 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    @Inject
    public RotativeLoanActivationTermsViewModel(RotativeLoanActivationTermsRepository rotativeLoanActivationTermsRepository, RotativeLoanActivationTermsAnalytics rotativeLoanActivationTermsAnalytics, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsRepository, "");
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtils = rotativeLoanActivationTermsRepository;
        this.IsEnabledMessageCompanion = rotativeLoanActivationTermsAnalytics;
        this.FlutterError = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.ColorUtilsCompanion = new SingleLiveEvent<>();
        this.Messages_gKt = new SingleLiveEvent<>();
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
        ColorUtilsCompanion(-28762603, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage2, 28762603, iIsEnabledMessage);
    }

    public final LiveData<RotativeLoanActivationTermsViewState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 113;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<RotativeLoanActivationTermsViewState> singleLiveEvent = this.ColorUtilsCompanion;
        int i5 = i2 + 97;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public final LiveData<RotativeLoanActivationTermsViewAction> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.Messages_gKt;
        }
        SingleLiveEvent<RotativeLoanActivationTermsViewAction> singleLiveEvent = this.Messages_gKt;
        throw null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel = (RotativeLoanActivationTermsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsViewModel, "");
            rotativeLoanActivationTermsViewModel.ColorUtilsCompanion.setValue(RotativeLoanActivationTermsViewState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsViewModel, "");
        rotativeLoanActivationTermsViewModel.ColorUtilsCompanion.setValue(RotativeLoanActivationTermsViewState.Loading.INSTANCE);
        int i3 = 77 / 0;
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 89;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel, RotativeLoanActivationTermsModel rotativeLoanActivationTermsModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsViewModel, "");
        SingleLiveEvent<RotativeLoanActivationTermsViewState> singleLiveEvent = rotativeLoanActivationTermsViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(rotativeLoanActivationTermsModel);
        singleLiveEvent.setValue(new RotativeLoanActivationTermsViewState.Success(rotativeLoanActivationTermsModel));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 109;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsViewModel, "");
        SingleLiveEvent<RotativeLoanActivationTermsViewState> singleLiveEvent = rotativeLoanActivationTermsViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        singleLiveEvent.setValue(new RotativeLoanActivationTermsViewState.Error(ThrowableExtKt.ColorUtils(th)));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel = (RotativeLoanActivationTermsViewModel) objArr[0];
        int i = 2 % 2;
        Single<RotativeLoanActivationTermsModel> singleObserveOn = rotativeLoanActivationTermsViewModel.ColorUtils.ColorUtils().subscribeOn(rotativeLoanActivationTermsViewModel.IsEnabledMessage).observeOn(rotativeLoanActivationTermsViewModel.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = RotativeLoanActivationTermsViewModel.ColorUtils(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        };
        Single<RotativeLoanActivationTermsModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr2 = {function1, obj};
                int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
                RotativeLoanActivationTermsViewModel.ColorUtilsCompanion(1757277676, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), objArr2, FinanceStringExtKt.IsEnabledMessage(), -1757277673, iIsEnabledMessage);
                int i5 = IsEnabledMessageCompanion + 35;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RotativeLoanActivationTermsViewModel.FlutterError(this.ColorUtils, (RotativeLoanActivationTermsModel) obj);
                int i5 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        };
        Consumer<? super RotativeLoanActivationTermsModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr2 = {function12, obj};
                    int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
                    RotativeLoanActivationTermsViewModel.ColorUtilsCompanion(-783157982, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), objArr2, FinanceStringExtKt.IsEnabledMessage(), 783157983, iIsEnabledMessage);
                    return;
                }
                Object[] objArr3 = {function12, obj};
                int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
                RotativeLoanActivationTermsViewModel.ColorUtilsCompanion(-783157982, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), objArr3, FinanceStringExtKt.IsEnabledMessage(), 783157983, iIsEnabledMessage2);
                int i4 = 77 / 0;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = RotativeLoanActivationTermsViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = FlutterError + 55;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 46 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        rotativeLoanActivationTermsViewModel.getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanActivationTermsViewModel.ColorUtilsCompanion(function13, obj);
                int i5 = IsEnabledMessage + 109;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = Messages_gKt + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.ColorUtils(p0);
        int i4 = ToggleMessage + 29;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 93;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsViewModel, "");
        rotativeLoanActivationTermsViewModel.Messages_gKt.setValue(RotativeLoanActivationTermsViewAction.FeedbackLoading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 55;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 117;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel, RotativeLoanFeedbackModel rotativeLoanFeedbackModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsViewModel, "");
        SingleLiveEvent<RotativeLoanActivationTermsViewAction> singleLiveEvent = rotativeLoanActivationTermsViewModel.Messages_gKt;
        RotativeLoanFeedbackVO rotativeLoanFeedbackVO = new RotativeLoanFeedbackVO(null, null, null, null, 15, null);
        Intrinsics.checkNotNull(rotativeLoanFeedbackModel);
        singleLiveEvent.setValue(new RotativeLoanActivationTermsViewAction.FeedbackSuccess(rotativeLoanFeedbackVO.map(rotativeLoanFeedbackModel, RotativeLoanFeedbackVO.AnalyticsType.ACTIVATION)));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 35;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
    }

    private static final Unit FlutterError(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsViewModel, "");
        SingleLiveEvent<RotativeLoanActivationTermsViewAction> singleLiveEvent = rotativeLoanActivationTermsViewModel.Messages_gKt;
        Intrinsics.checkNotNull(th);
        singleLiveEvent.setValue(new RotativeLoanActivationTermsViewAction.FeedbackError(ThrowableExtKt.ColorUtils(th)));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 70 / 0;
        }
        return unit;
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
        Single<RotativeLoanFeedbackModel> singleObserveOn = this.ColorUtils.IsEnabledMessageCompanion().subscribeOn(this.IsEnabledMessage).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RotativeLoanActivationTermsViewModel.FlutterError(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Single<RotativeLoanFeedbackModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanActivationTermsViewModel.WakelockPlusApiCompanion(function1, obj);
                int i5 = ColorUtils + 25;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 38 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RotativeLoanActivationTermsViewModel.FlutterError(this.ColorUtilsCompanion, (RotativeLoanFeedbackModel) obj);
                int i5 = ColorUtils + 85;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 82 / 0;
                }
                return unitFlutterError;
            }
        };
        Consumer<? super RotativeLoanFeedbackModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    RotativeLoanActivationTermsViewModel.FlutterError(function12, obj);
                    throw null;
                }
                RotativeLoanActivationTermsViewModel.FlutterError(function12, obj);
                int i4 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtils, (Throwable) obj};
                int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
                Unit unit = (Unit) RotativeLoanActivationTermsViewModel.ColorUtilsCompanion(-2130957718, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), objArr, FinanceStringExtKt.IsEnabledMessage(), 2130957720, iIsEnabledMessage);
                int i5 = FlutterError + 37;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 28 / 0;
                }
                return unit;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.RotativeLoanActivationTermsViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanActivationTermsViewModel.IsEnabledMessageCompanion(function13, obj);
                    throw null;
                }
                RotativeLoanActivationTermsViewModel.IsEnabledMessageCompanion(function13, obj);
                int i4 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 68 / 0;
                }
            }
        }));
        int i2 = ToggleMessage + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = Messages_gKt + 59;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel = (RotativeLoanActivationTermsViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(rotativeLoanActivationTermsViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(rotativeLoanActivationTermsViewModel, th);
        int i3 = ToggleMessage + 69;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = Messages_gKt + 67;
        ToggleMessage = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
        ColorUtilsCompanion(-28762603, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage2, 28762603, iIsEnabledMessage);
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel) {
        Object[] objArr = {rotativeLoanActivationTermsViewModel};
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        return (Unit) ColorUtilsCompanion(-505642589, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), objArr, FinanceStringExtKt.IsEnabledMessage(), 505642593, iIsEnabledMessage);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanActivationTermsViewModel, th);
        int i4 = ToggleMessage + 107;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(rotativeLoanActivationTermsViewModel);
        }
        IsEnabledMessage(rotativeLoanActivationTermsViewModel);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel, RotativeLoanActivationTermsModel rotativeLoanActivationTermsModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanActivationTermsViewModel, rotativeLoanActivationTermsModel);
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        int i4 = Messages_gKt + 83;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
        ColorUtilsCompanion(-783157982, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, 783157983, iIsEnabledMessage);
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
        Unit unit = (Unit) ColorUtilsCompanion(-505642589, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), new Object[]{rotativeLoanActivationTermsViewModel}, iIsEnabledMessage2, 505642593, iIsEnabledMessage);
        int i4 = ToggleMessage + 115;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec(function1, obj);
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        int i5 = ToggleMessage + 59;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel, Throwable th) {
        Object[] objArr = {rotativeLoanActivationTermsViewModel, th};
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        return (Unit) ColorUtilsCompanion(-2130957718, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), objArr, FinanceStringExtKt.IsEnabledMessage(), 2130957720, iIsEnabledMessage);
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
        ColorUtilsCompanion(1757277676, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -1757277673, iIsEnabledMessage);
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanActivationTermsViewModel rotativeLoanActivationTermsViewModel, RotativeLoanFeedbackModel rotativeLoanFeedbackModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(rotativeLoanActivationTermsViewModel, rotativeLoanFeedbackModel);
        }
        IsEnabledMessageCompanion(rotativeLoanActivationTermsViewModel, rotativeLoanFeedbackModel);
        throw null;
    }
}
