package br.com.xpinc.mobile.commons.session.balanceprovider;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.IBalanceRepository;
import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model.DigitalAccountBalanceResponse;
import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.model.FutureEntriesBalanceResponse;
import br.com.xpinc.mobile.commons.session.balanceprovider.di.IScheduler;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.mapper.IAccountBalanceMapper;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.BalanceIntent;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.FutureEntriesBalanceIntent;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.FutureEntriesBalanceResult;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableAutoConnect;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.androidx.viewmodel.R;

/* JADX INFO: loaded from: classes.dex */
@Singleton
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J'\u0010\u0019\u001a\u001a\u0012\b\u0012\u0006*\u00020\u00120\u0012*\f\u0012\b\u0012\u0006*\u00020\u00120\u00120\u00110\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J'\u0010\u001a\u001a\u001a\u0012\b\u0012\u0006*\u00020\u00150\u0015*\f\u0012\b\u0012\u0006*\u00020\u00150\u00150\u00110\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0016\u001a\f\u0012\b\u0012\u0006*\u00020 0 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u001e\u0010\u0019\u001a\f\u0012\b\u0012\u0006*\u00020#0#0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\""}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/BalanceProvider;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/repository/IBalanceRepository;", "p0", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/mapper/IAccountBalanceMapper;", "p1", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/IScheduler;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/repository/IBalanceRepository;Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/mapper/IAccountBalanceMapper;Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/IScheduler;)V", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "ColorUtils", "()Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult;", "IsEnabledMessage", "FlutterError", "ToggleMessage", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/data/repository/IBalanceRepository;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/mapper/IAccountBalanceMapper;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/IScheduler;", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/BalanceIntent;", "Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceIntent;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BalanceProvider implements IBalanceProvider {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PublishSubject<FutureEntriesBalanceIntent> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAccountBalanceMapper ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Observable<AccountBalanceResult> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Observable<FutureEntriesBalanceResult> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PublishSubject<BalanceIntent> IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IScheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IBalanceRepository FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i7 | i)) | (~(i8 | i));
        int i10 = ~(i2 | i7);
        int i11 = i | i10 | (~(i8 | i3));
        int i12 = i + i3 + i6 + (1997535707 * i4) + (1930545336 * i5);
        int i13 = i12 * i12;
        int i14 = ((-1352905585) * i) + 1468203008 + ((-417352845) * i3) + (i9 * 1679707278) + (1679707278 * i10) + ((-1679707278) * i11) + (1262354432 * i6) + ((-1408630784) * i4) + ((-2070937600) * i5) + (392888320 * i13);
        int i15 = (i * (-2054695253)) + 138751921 + (i3 * (-2054693473)) + (i9 * (-890)) + (i10 * (-890)) + (i11 * 890) + (i6 * (-2054694363)) + (i4 * 1502648999) + (i5 * 931574424) + (i13 * (-2139684864));
        switch (i14 + (i15 * i15 * (-174260224))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return ToggleMessage(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public BalanceProvider(IBalanceRepository iBalanceRepository, IAccountBalanceMapper iAccountBalanceMapper, IScheduler iScheduler) {
        Intrinsics.checkNotNullParameter(iBalanceRepository, "");
        Intrinsics.checkNotNullParameter(iAccountBalanceMapper, "");
        Intrinsics.checkNotNullParameter(iScheduler, "");
        this.FlutterError = iBalanceRepository;
        this.ColorUtils = iAccountBalanceMapper;
        this.IsEnabledMessageCompanion = iScheduler;
        PublishSubject<BalanceIntent> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.IsEnabledMessage = publishSubjectIsEnabledMessage;
        this.ColorUtilsCompanion = FlutterError();
        PublishSubject<FutureEntriesBalanceIntent> publishSubjectIsEnabledMessage2 = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage2, "");
        this.WakelockPlusApiCompanion = publishSubjectIsEnabledMessage2;
        this.WakelockPlusApi = ToggleMessage();
    }

    @Override // br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider
    public final Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = BalanceProvider.ColorUtils(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 99;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = WakelockPlusApi + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return completableFromCallable;
    }

    private static final Unit IsEnabledMessageCompanion(BalanceProvider balanceProvider) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(balanceProvider, "");
            balanceProvider.IsEnabledMessage.onNext(BalanceIntent.ForceUpdate.INSTANCE);
            balanceProvider.WakelockPlusApiCompanion.onNext(FutureEntriesBalanceIntent.ForceUpdate.INSTANCE);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(balanceProvider, "");
        balanceProvider.IsEnabledMessage.onNext(BalanceIntent.ForceUpdate.INSTANCE);
        balanceProvider.WakelockPlusApiCompanion.onNext(FutureEntriesBalanceIntent.ForceUpdate.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 93;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 85 / 0;
        }
        return unit2;
    }

    private static final AccountBalance WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AccountBalance accountBalance = (AccountBalance) function1.invoke(obj);
        int i3 = WakelockPlusApi + 21;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return accountBalance;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider
    public final Single<AccountBalance> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<DigitalAccountBalanceResponse> singleIsEnabledMessage = this.FlutterError.IsEnabledMessage();
        final BalanceProvider$getBalance$1 balanceProvider$getBalance$1 = new BalanceProvider$getBalance$1(this.ColorUtils);
        Single<AccountBalance> singleSubscribeOn = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AccountBalance accountBalance = (AccountBalance) BalanceProvider.ColorUtils(-1942704639, new Object[]{balanceProvider$getBalance$1, obj}, R.FlutterError(), 1942704646, R.FlutterError(), R.FlutterError(), R.FlutterError());
                int i5 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return accountBalance;
            }
        }).subscribeOn(this.IsEnabledMessageCompanion.IsEnabledMessage());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        int i2 = WakelockPlusApi + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleSubscribeOn;
    }

    @Override // br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider
    public final Observable<AccountBalanceResult> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.onNext(BalanceIntent.LoadFromApi.INSTANCE);
            return this.ColorUtilsCompanion;
        }
        this.IsEnabledMessage.onNext(BalanceIntent.LoadFromApi.INSTANCE);
        throw null;
    }

    private static final Double IsEnabledMessageCompanion(FutureEntriesBalanceResponse futureEntriesBalanceResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(futureEntriesBalanceResponse, "");
            Double amount = futureEntriesBalanceResponse.getAmount();
            Intrinsics.checkNotNull(amount);
            return amount;
        }
        Intrinsics.checkNotNullParameter(futureEntriesBalanceResponse, "");
        Intrinsics.checkNotNull(futureEntriesBalanceResponse.getAmount());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Double WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Double d = (Double) function1.invoke(obj);
        int i4 = ToggleMessage + 83;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider
    public final Observable<FutureEntriesBalanceResult> IsEnabledMessage() {
        Observable<FutureEntriesBalanceResult> observable;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApiCompanion.onNext(FutureEntriesBalanceIntent.LoadFromApi.INSTANCE);
            observable = this.WakelockPlusApi;
            int i3 = 48 / 0;
        } else {
            this.WakelockPlusApiCompanion.onNext(FutureEntriesBalanceIntent.LoadFromApi.INSTANCE);
            observable = this.WakelockPlusApi;
        }
        int i4 = WakelockPlusApi + 29;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return observable;
    }

    private static final ObservableSource ColorUtils(BalanceProvider balanceProvider, BalanceIntent balanceIntent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(balanceProvider, "");
        Intrinsics.checkNotNullParameter(balanceIntent, "");
        Observable observable = (Observable) ColorUtils(-767299863, new Object[]{balanceProvider}, R.FlutterError(), 767299863, R.FlutterError(), R.FlutterError(), R.FlutterError());
        int i4 = WakelockPlusApi + 115;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return observable;
        }
        throw null;
    }

    private final Observable<AccountBalanceResult> FlutterError() {
        int i = 2 % 2;
        Observable<BalanceIntent> observableStartWith = this.IsEnabledMessage.startWith(BalanceIntent.LoadFromApi.INSTANCE);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return (ObservableSource) BalanceProvider.ColorUtils(-1058013955, new Object[]{this.FlutterError, (BalanceIntent) obj}, R.FlutterError(), 1058013957, R.FlutterError(), R.FlutterError(), R.FlutterError());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable<AccountBalanceResult> observableColorUtils = RxJavaPlugins.ColorUtils(new ObservableAutoConnect(observableStartWith.flatMap(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                ObservableSource observableSource = (ObservableSource) BalanceProvider.ColorUtils(-301481584, new Object[]{function1, obj}, R.FlutterError(), 301481589, R.FlutterError(), R.FlutterError(), R.FlutterError());
                int i4 = IsEnabledMessage + 47;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return observableSource;
                }
                obj2.hashCode();
                throw null;
            }
        }).replay(1), 1, Functions.IsEnabledMessageCompanion()));
        Intrinsics.checkNotNullExpressionValue(observableColorUtils, "");
        int i2 = WakelockPlusApi + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return observableColorUtils;
    }

    private static final ObservableSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ObservableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ObservableSource observableSource = (ObservableSource) function1.invoke(obj);
        int i3 = 45 / 0;
        return observableSource;
    }

    private static final ObservableSource ColorUtilsCompanion(BalanceProvider balanceProvider, FutureEntriesBalanceIntent futureEntriesBalanceIntent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(balanceProvider, "");
            Intrinsics.checkNotNullParameter(futureEntriesBalanceIntent, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(balanceProvider, "");
        Intrinsics.checkNotNullParameter(futureEntriesBalanceIntent, "");
        Observable observable = (Observable) ColorUtils(647609063, new Object[]{balanceProvider}, R.FlutterError(), -647609059, R.FlutterError(), R.FlutterError(), R.FlutterError());
        int i3 = WakelockPlusApi + 83;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return observable;
    }

    private final Observable<FutureEntriesBalanceResult> ToggleMessage() {
        int i = 2 % 2;
        Observable<FutureEntriesBalanceIntent> observableStartWith = this.WakelockPlusApiCompanion.startWith(FutureEntriesBalanceIntent.LoadFromApi.INSTANCE);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 91;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ObservableSource observableSourceFlutterError = BalanceProvider.FlutterError(this.FlutterError, (FutureEntriesBalanceIntent) obj);
                int i5 = ColorUtilsCompanion + 41;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 61 / 0;
                }
                return observableSourceFlutterError;
            }
        };
        Observable<FutureEntriesBalanceResult> observableColorUtils = RxJavaPlugins.ColorUtils(new ObservableAutoConnect(observableStartWith.flatMap(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                ObservableSource observableSourceIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    observableSourceIsEnabledMessage = BalanceProvider.IsEnabledMessage(function1, obj);
                    int i4 = 79 / 0;
                } else {
                    observableSourceIsEnabledMessage = BalanceProvider.IsEnabledMessage(function1, obj);
                }
                int i5 = ColorUtilsCompanion + 117;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return observableSourceIsEnabledMessage;
            }
        }).replay(1), 1, Functions.IsEnabledMessageCompanion()));
        Intrinsics.checkNotNullExpressionValue(observableColorUtils, "");
        int i2 = WakelockPlusApi + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
        }
        return observableColorUtils;
    }

    private static final ObservableSource WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ObservableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (AccountBalance) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final AccountBalanceResult.Success ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AccountBalanceResult.Success success = (AccountBalanceResult.Success) function1.invoke(obj);
        int i4 = ToggleMessage + 89;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return success;
    }

    private static final AccountBalanceResult.Success FlutterError(AccountBalance accountBalance) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountBalance, "");
        AccountBalanceResult.Success success = new AccountBalanceResult.Success(accountBalance);
        int i2 = ToggleMessage + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return success;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        BalanceProvider balanceProvider = (BalanceProvider) objArr[0];
        int i = 2 % 2;
        Observable<DigitalAccountBalanceResponse> observable = balanceProvider.FlutterError.IsEnabledMessage().subscribeOn(balanceProvider.IsEnabledMessageCompanion.IsEnabledMessage()).toObservable();
        final BalanceProvider$retrieveBalanceFromServer$1 balanceProvider$retrieveBalanceFromServer$1 = new BalanceProvider$retrieveBalanceFromServer$1(balanceProvider.ColorUtils);
        Observable<R> map = observable.map(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    BalanceProvider.ToggleMessageCompanion(balanceProvider$retrieveBalanceFromServer$1, obj);
                    throw null;
                }
                AccountBalance accountBalanceToggleMessageCompanion = BalanceProvider.ToggleMessageCompanion(balanceProvider$retrieveBalanceFromServer$1, obj);
                int i4 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return accountBalanceToggleMessageCompanion;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AccountBalanceResult.Success successIsEnabledMessageCompanion = BalanceProvider.IsEnabledMessageCompanion((AccountBalance) obj);
                int i5 = ColorUtils + 57;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return successIsEnabledMessageCompanion;
            }
        };
        Observable map2 = map.map(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 91;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return BalanceProvider.ToggleMessage(function12, obj);
                }
                BalanceProvider.ToggleMessage(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        Observable observableCast = map2.cast(AccountBalanceResult.class);
        Intrinsics.checkExpressionValueIsNotNull(observableCast, "");
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AccountBalanceResult accountBalanceResultIsEnabledMessageCompanion = BalanceProvider.IsEnabledMessageCompanion((Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 5;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return accountBalanceResultIsEnabledMessageCompanion;
            }
        };
        Observable observableOnErrorReturn = observableCast.onErrorReturn(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                AccountBalanceResult accountBalanceResultWakelockPlusApiCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    accountBalanceResultWakelockPlusApiCompanion = BalanceProvider.WakelockPlusApiCompanion(function12, obj);
                    int i4 = 88 / 0;
                } else {
                    accountBalanceResultWakelockPlusApiCompanion = BalanceProvider.WakelockPlusApiCompanion(function12, obj);
                }
                int i5 = IsEnabledMessageCompanion + 53;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return accountBalanceResultWakelockPlusApiCompanion;
            }
        });
        int i2 = ToggleMessage + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return observableOnErrorReturn;
        }
        throw null;
    }

    private static final AccountBalanceResult FlutterError(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        AccountBalanceResult.Failure failure = new AccountBalanceResult.Failure(th);
        int i2 = WakelockPlusApi + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return failure;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AccountBalanceResult accountBalanceResult = (AccountBalanceResult) function1.invoke(obj);
        int i3 = ToggleMessage + 113;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return accountBalanceResult;
    }

    private static final FutureEntriesBalanceResult.Success FlutterError(FutureEntriesBalanceResponse futureEntriesBalanceResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(futureEntriesBalanceResponse, "");
        Double amount = futureEntriesBalanceResponse.getAmount();
        Intrinsics.checkNotNull(amount);
        FutureEntriesBalanceResult.Success success = new FutureEntriesBalanceResult.Success(amount.doubleValue());
        int i2 = ToggleMessage + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return success;
    }

    private static final FutureEntriesBalanceResult.Success ICustomTabsCallback(Function1 function1, Object obj) {
        FutureEntriesBalanceResult.Success success;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            success = (FutureEntriesBalanceResult.Success) function1.invoke(obj);
            int i3 = 20 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            success = (FutureEntriesBalanceResult.Success) function1.invoke(obj);
        }
        int i4 = WakelockPlusApi + 91;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return success;
    }

    private static final FutureEntriesBalanceResult ColorUtils(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        FutureEntriesBalanceResult.Failure failure = new FutureEntriesBalanceResult.Failure(th);
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return failure;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        BalanceProvider balanceProvider = (BalanceProvider) objArr[0];
        int i = 2 % 2;
        Observable<FutureEntriesBalanceResponse> observable = balanceProvider.FlutterError.IsEnabledMessageCompanion().subscribeOn(balanceProvider.IsEnabledMessageCompanion.IsEnabledMessage()).toObservable();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                FutureEntriesBalanceResponse futureEntriesBalanceResponse = (FutureEntriesBalanceResponse) obj;
                Object[] objArr2 = new Object[1];
                if (i3 % 2 != 0) {
                    objArr2[0] = futureEntriesBalanceResponse;
                    throw null;
                }
                objArr2[0] = futureEntriesBalanceResponse;
                FutureEntriesBalanceResult.Success success = (FutureEntriesBalanceResult.Success) BalanceProvider.ColorUtils(-12306515, objArr2, R.FlutterError(), 12306521, R.FlutterError(), R.FlutterError(), R.FlutterError());
                int i4 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return success;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Observable<R> map = observable.map(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                FutureEntriesBalanceResult.Success successMessages_gKt;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    successMessages_gKt = BalanceProvider.Messages_gKt(function1, obj);
                    int i4 = 17 / 0;
                } else {
                    successMessages_gKt = BalanceProvider.Messages_gKt(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 5;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return successMessages_gKt;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        Observable observableCast = map.cast(FutureEntriesBalanceResult.class);
        Intrinsics.checkExpressionValueIsNotNull(observableCast, "");
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FutureEntriesBalanceResult futureEntriesBalanceResultIsEnabledMessage = BalanceProvider.IsEnabledMessage((Throwable) obj);
                int i5 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return futureEntriesBalanceResultIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable observableOnErrorReturn = observableCast.onErrorReturn(new Function() { // from class: br.com.xpinc.mobile.commons.session.balanceprovider.BalanceProvider$$ExternalSyntheticLambda16
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 17;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FutureEntriesBalanceResult futureEntriesBalanceResultColorUtils = BalanceProvider.ColorUtils(function12, obj);
                int i5 = FlutterError + 21;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return futureEntriesBalanceResultColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApi + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 46 / 0;
        }
        return observableOnErrorReturn;
    }

    private static final FutureEntriesBalanceResult _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FutureEntriesBalanceResult futureEntriesBalanceResult = (FutureEntriesBalanceResult) function1.invoke(obj);
        int i3 = WakelockPlusApi + 95;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return futureEntriesBalanceResult;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCodec(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        AccountBalance accountBalanceWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        int i3 = ToggleMessage + 47;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 22 / 0;
        }
        return accountBalanceWakelockPlusApiCodec;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        FutureEntriesBalanceResponse futureEntriesBalanceResponse = (FutureEntriesBalanceResponse) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FutureEntriesBalanceResult.Success successFlutterError = FlutterError(futureEntriesBalanceResponse);
        int i4 = WakelockPlusApi + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return successFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = WakelockPlusApi + 5;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return observableSourceWakelockPlusApi;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BalanceProvider balanceProvider = (BalanceProvider) objArr[0];
        BalanceIntent balanceIntent = (BalanceIntent) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceColorUtils = ColorUtils(balanceProvider, balanceIntent);
        if (i3 == 0) {
            int i4 = 69 / 0;
        }
        int i5 = ToggleMessage + 61;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return observableSourceColorUtils;
    }

    private final Observable<FutureEntriesBalanceResult> ToggleMessageCompanion() {
        return (Observable) ColorUtils(647609063, new Object[]{this}, R.FlutterError(), -647609059, R.FlutterError(), R.FlutterError(), R.FlutterError());
    }

    private static final AccountBalance _CREATION(Function1 function1, Object obj) {
        return (AccountBalance) ColorUtils(-1939529470, new Object[]{function1, obj}, R.FlutterError(), 1939529473, R.FlutterError(), R.FlutterError(), R.FlutterError());
    }

    private static final AccountBalanceResult WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        return (AccountBalanceResult) ColorUtils(-1147853731, new Object[]{function1, obj}, R.FlutterError(), 1147853732, R.FlutterError(), R.FlutterError(), R.FlutterError());
    }

    private final Observable<AccountBalanceResult> WakelockPlusApiCompanion() {
        return (Observable) ColorUtils(-767299863, new Object[]{this}, R.FlutterError(), 767299863, R.FlutterError(), R.FlutterError(), R.FlutterError());
    }

    public static /* synthetic */ AccountBalanceResult WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        AccountBalanceResult accountBalanceResult = (AccountBalanceResult) ColorUtils(-1147853731, new Object[]{function1, obj}, R.FlutterError(), 1147853732, R.FlutterError(), R.FlutterError(), R.FlutterError());
        int i3 = WakelockPlusApi + 125;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 35 / 0;
        }
        return accountBalanceResult;
    }

    public static /* synthetic */ AccountBalanceResult IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        AccountBalanceResult accountBalanceResultFlutterError = FlutterError(th);
        int i4 = ToggleMessage + 1;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return accountBalanceResultFlutterError;
    }

    public static /* synthetic */ FutureEntriesBalanceResult.Success Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FutureEntriesBalanceResult.Success successICustomTabsCallback = ICustomTabsCallback(function1, obj);
        int i4 = WakelockPlusApi + 37;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return successICustomTabsCallback;
    }

    public static /* synthetic */ Double ColorUtilsCompanion(FutureEntriesBalanceResponse futureEntriesBalanceResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(futureEntriesBalanceResponse);
        }
        IsEnabledMessageCompanion(futureEntriesBalanceResponse);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AccountBalance ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        AccountBalance accountBalance = (AccountBalance) ColorUtils(-1939529470, new Object[]{function1, obj}, R.FlutterError(), 1939529473, R.FlutterError(), R.FlutterError(), R.FlutterError());
        int i4 = ToggleMessage + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return accountBalance;
    }

    public static /* synthetic */ FutureEntriesBalanceResult IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FutureEntriesBalanceResult futureEntriesBalanceResultColorUtils = ColorUtils(th);
        int i3 = WakelockPlusApi + 113;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 98 / 0;
        }
        return futureEntriesBalanceResultColorUtils;
    }

    public static /* synthetic */ Unit ColorUtils(BalanceProvider balanceProvider) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(balanceProvider);
        int i4 = ToggleMessage + 109;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ AccountBalanceResult.Success ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AccountBalanceResult.Success successArtificialStackFrames = ArtificialStackFrames(function1, obj);
        int i4 = WakelockPlusApi + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return successArtificialStackFrames;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ ObservableSource FlutterError(Function1 function1, Object obj) {
        return (ObservableSource) ColorUtils(-301481584, new Object[]{function1, obj}, R.FlutterError(), 301481589, R.FlutterError(), R.FlutterError(), R.FlutterError());
    }

    public static /* synthetic */ FutureEntriesBalanceResult ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FutureEntriesBalanceResult futureEntriesBalanceResult_BOUNDARY = _BOUNDARY(function1, obj);
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return futureEntriesBalanceResult_BOUNDARY;
    }

    public static /* synthetic */ ObservableSource FlutterError(BalanceProvider balanceProvider, FutureEntriesBalanceIntent futureEntriesBalanceIntent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceColorUtilsCompanion = ColorUtilsCompanion(balanceProvider, futureEntriesBalanceIntent);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        return observableSourceColorUtilsCompanion;
    }

    public static /* synthetic */ AccountBalanceResult.Success IsEnabledMessageCompanion(AccountBalance accountBalance) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(accountBalance);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AccountBalanceResult.Success successFlutterError = FlutterError(accountBalance);
        int i3 = WakelockPlusApi + 13;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return successFlutterError;
    }

    public static /* synthetic */ Double ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
            throw null;
        }
        Double dWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i3 = WakelockPlusApi + 43;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 41 / 0;
        }
        return dWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ ObservableSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ObservableSource observableSourceWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = ToggleMessage + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return observableSourceWakelockPlusApiCompanioncodec2;
        }
        throw null;
    }

    public static /* synthetic */ FutureEntriesBalanceResult.Success ColorUtils(FutureEntriesBalanceResponse futureEntriesBalanceResponse) {
        return (FutureEntriesBalanceResult.Success) ColorUtils(-12306515, new Object[]{futureEntriesBalanceResponse}, R.FlutterError(), 12306521, R.FlutterError(), R.FlutterError(), R.FlutterError());
    }

    public static /* synthetic */ AccountBalance IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (AccountBalance) ColorUtils(-1942704639, new Object[]{function1, obj}, R.FlutterError(), 1942704646, R.FlutterError(), R.FlutterError(), R.FlutterError());
    }

    public static /* synthetic */ ObservableSource IsEnabledMessageCompanion(BalanceProvider balanceProvider, BalanceIntent balanceIntent) {
        return (ObservableSource) ColorUtils(-1058013955, new Object[]{balanceProvider, balanceIntent}, R.FlutterError(), 1058013957, R.FlutterError(), R.FlutterError(), R.FlutterError());
    }
}
