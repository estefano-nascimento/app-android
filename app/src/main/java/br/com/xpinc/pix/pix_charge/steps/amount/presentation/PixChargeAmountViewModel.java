package br.com.xpinc.pix.pix_charge.steps.amount.presentation;

import androidx.view.MutableLiveData;
import androidx.view.ViewModelKt;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_charge.steps.amount.domain.IPixChargeAmountInteractor;
import br.com.xpinc.pix.pix_charge.steps.amount.domain.model.PixKeyDropdownItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0007¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R'\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00158GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u0010\u0010\u0019R!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u001d8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u000f\u0010\u001e"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/amount/presentation/PixChargeAmountViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/IPixChargeAmountInteractor;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "<init>", "(Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/IPixChargeAmountInteractor;Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "onCreate", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/IPixChargeAmountInteractor;", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "ColorUtilsCompanion", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Landroidx/lifecycle/MutableLiveData;", "", "ColorUtils", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/model/PixKeyDropdownItem;", "Lkotlin/Lazy;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeAmountViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<Integer> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final DispatcherFacade ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IPixChargeAmountInteractor FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i4;
        int i9 = ~i2;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i4 | i5);
        int i12 = i2 | i11;
        int i13 = (~(i2 | i5)) | (~(i7 | i8 | i9)) | i11 | (~(i4 | i2));
        int i14 = i4 + i5 + i3 + (1272450877 * i6) + ((-51365948) * i);
        int i15 = i14 * i14;
        int i16 = ((-261444822) * i4) + 922746880 + ((-1437248296) * i5) + ((-1175803474) * i10) + (i12 * 587901737) + (587901737 * i13) + ((-849346560) * i3) + ((-1881145344) * i6) + ((-578813952) * i) + ((-124846080) * i15);
        int i17 = (i4 * 1187242746) + 1002376400 + (i5 * 1187242392) + (i10 * (-354)) + (i12 * 177) + (i13 * 177) + (i3 * 1187242569) + (i6 * (-1484311963)) + (i * 1141305060) + (i15 * 516358144);
        return i16 + ((i17 * i17) * (-861863936)) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public static final /* synthetic */ DispatcherFacade ColorUtils(PixChargeAmountViewModel pixChargeAmountViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 65;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        DispatcherFacade dispatcherFacade = pixChargeAmountViewModel.ColorUtilsCompanion;
        int i5 = i2 + 55;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return dispatcherFacade;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PixChargeAmountViewModel pixChargeAmountViewModel = (PixChargeAmountViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IReporter iReporter = pixChargeAmountViewModel.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 2 / 0;
        }
        return iReporter;
    }

    public static final /* synthetic */ IPixChargeAmountInteractor FlutterError(PixChargeAmountViewModel pixChargeAmountViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 37;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        IPixChargeAmountInteractor iPixChargeAmountInteractor = pixChargeAmountViewModel.FlutterError;
        if (i4 != 0) {
            int i5 = 0 / 0;
        }
        int i6 = i2 + 99;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            return iPixChargeAmountInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Inject
    public PixChargeAmountViewModel(IPixChargeAmountInteractor iPixChargeAmountInteractor, DispatcherFacade dispatcherFacade, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iPixChargeAmountInteractor, "");
        Intrinsics.checkNotNullParameter(dispatcherFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.FlutterError = iPixChargeAmountInteractor;
        this.ColorUtilsCompanion = dispatcherFacade;
        this.IsEnabledMessage = iReporter;
        this.IsEnabledMessageCompanion = new MutableLiveData<>();
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 115;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtilsCompanion = PixChargeAmountViewModel.ColorUtilsCompanion();
                int i4 = ColorUtils + 71;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 22 / 0;
                }
                return mutableLiveDataColorUtilsCompanion;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 81;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    PixChargeAmountViewModel.IsEnabledMessageCompanion();
                    throw null;
                }
                SingleLiveEvent singleLiveEventIsEnabledMessageCompanion = PixChargeAmountViewModel.IsEnabledMessageCompanion();
                int i3 = FlutterError + 31;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 18 / 0;
                }
                return singleLiveEventIsEnabledMessageCompanion;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/amount/presentation/PixChargeAmountViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<List<PixKeyDropdownItem>> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return (MutableLiveData) this.ColorUtils.getValue();
        }
        int i3 = 22 / 0;
        return (MutableLiveData) this.ColorUtils.getValue();
    }

    private static final SingleLiveEvent Messages_gKt() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanion + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> FlutterError() {
        SingleLiveEvent<Unit> singleLiveEvent;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            singleLiveEvent = (SingleLiveEvent) this.ToggleMessageCompanion.getValue();
            int i3 = 45 / 0;
        } else {
            singleLiveEvent = (SingleLiveEvent) this.ToggleMessageCompanion.getValue();
        }
        int i4 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
        int i2 = WakelockPlusApiCompanion + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountViewModel$onCreate$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixChargeAmountViewModel.kt", FlutterError = "br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountViewModel$onCreate$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {56}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        int ColorUtilsCompanion;
        private /* synthetic */ Object FlutterError;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = 2 % 2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.ColorUtilsCompanion;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.FlutterError;
                PixChargeAmountViewModel.this.ColorUtils().setValue(Boxing.boxInt(1));
                CoroutineDispatcher coroutineDispatcherColorUtils = PixChargeAmountViewModel.ColorUtils(PixChargeAmountViewModel.this).ColorUtils();
                Object[] objArr = {PixChargeAmountViewModel.this};
                int iFlutterError = R.animator.FlutterError();
                int iFlutterError2 = R.animator.FlutterError();
                int iFlutterError3 = R.animator.FlutterError();
                this.ColorUtilsCompanion = 1;
                obj = BuildersKt.IsEnabledMessageCompanion(coroutineDispatcherColorUtils, new PixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1(coroutineScope, (IReporter) PixChargeAmountViewModel.IsEnabledMessageCompanion(R.animator.FlutterError(), iFlutterError, iFlutterError2, -1018765114, objArr, 1018765115, iFlutterError3), null, PixChargeAmountViewModel.this), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object value = ((Result) obj).getValue();
            PixChargeAmountViewModel pixChargeAmountViewModel = PixChargeAmountViewModel.this;
            if (Result.m1879isSuccessimpl(value)) {
                List<PixKeyDropdownItem> list = (List) value;
                if (list.isEmpty()) {
                    int i3 = IsEnabledMessage + 119;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        pixChargeAmountViewModel.FlutterError().setValue(Unit.INSTANCE);
                        int i4 = 78 / 0;
                    } else {
                        pixChargeAmountViewModel.FlutterError().setValue(Unit.INSTANCE);
                    }
                } else {
                    pixChargeAmountViewModel.IsEnabledMessage().setValue(list);
                    pixChargeAmountViewModel.ColorUtils().setValue(Boxing.boxInt(0));
                }
            }
            PixChargeAmountViewModel pixChargeAmountViewModel2 = PixChargeAmountViewModel.this;
            if (Result.m1875exceptionOrNullimpl(value) != null) {
                int i5 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                pixChargeAmountViewModel2.ColorUtils().setValue(Boxing.boxInt(2));
            }
            return Unit.INSTANCE;
        }

        private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(coroutineScope, continuation);
            Unit unit = Unit.INSTANCE;
            if (i3 == 0) {
                anonymousClass1.invokeSuspend(unit);
                throw null;
            }
            Object objInvokeSuspend = anonymousClass1.invokeSuspend(unit);
            int i4 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return objInvokeSuspend;
            }
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            CoroutineScope coroutineScope2 = coroutineScope;
            Continuation<? super Unit> continuation2 = continuation;
            if (i2 % 2 != 0) {
                IsEnabledMessageCompanion(coroutineScope2, continuation2);
                obj.hashCode();
                throw null;
            }
            Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope2, continuation2);
            int i3 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return objIsEnabledMessageCompanion;
            }
            obj.hashCode();
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int i = 2 % 2;
            AnonymousClass1 anonymousClass1 = PixChargeAmountViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.FlutterError = obj;
            AnonymousClass1 anonymousClass12 = anonymousClass1;
            int i2 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return anonymousClass12;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }
    }

    public final MutableLiveData<Integer> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 57;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = this.IsEnabledMessageCompanion;
        int i5 = i2 + 59;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData ToggleMessage() {
        int iFlutterError = R.animator.FlutterError();
        int iFlutterError2 = R.animator.FlutterError();
        int iFlutterError3 = R.animator.FlutterError();
        return (MutableLiveData) IsEnabledMessageCompanion(R.animator.FlutterError(), iFlutterError, iFlutterError2, 9314144, new Object[0], -9314144, iFlutterError3);
    }

    public static final /* synthetic */ IReporter ColorUtilsCompanion(PixChargeAmountViewModel pixChargeAmountViewModel) {
        return (IReporter) IsEnabledMessageCompanion(R.animator.FlutterError(), R.animator.FlutterError(), R.animator.FlutterError(), -1018765114, new Object[]{pixChargeAmountViewModel}, 1018765115, R.animator.FlutterError());
    }

    static {
        int i = ToggleMessageCompanion + 75;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventMessages_gKt = Messages_gKt();
        int i4 = WakelockPlusApi + 11;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventMessages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = R.animator.FlutterError();
        int iFlutterError2 = R.animator.FlutterError();
        int iFlutterError3 = R.animator.FlutterError();
        MutableLiveData mutableLiveData = (MutableLiveData) IsEnabledMessageCompanion(R.animator.FlutterError(), iFlutterError, iFlutterError2, 9314144, new Object[0], -9314144, iFlutterError3);
        int i4 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }
}
