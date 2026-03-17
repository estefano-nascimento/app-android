package br.com.xpinc.finance.loading.domain.usecase;

import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountNavigation;
import br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse;
import br.com.xpinc.finance.digitalaccount.service.model.IsFlutterHomeAvailableResponse;
import br.com.xpinc.finance.loading.data.repository.ILoadingHomeRepository;
import br.com.xpinc.finance.loading.domain.model.FinanceNavigationEnum;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.InfoDigitalAccountProvider;
import br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.model.InfoDigitalAccountCache;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0013\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0015\u001a\f\u0012\b\u0012\u0006*\u00020\u00140\u00140\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0019\u0010\u0017\u001a\f\u0012\b\u0012\u0006*\u00020\u00160\u00160\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u0019\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0019\u0010\u001cJ\u001b\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%"}, d2 = {"Lbr/com/xpinc/finance/loading/domain/usecase/NavigationUseCase;", "Lbr/com/xpinc/finance/loading/domain/usecase/INavigationUseCase;", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/InfoDigitalAccountProvider;", "p0", "Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p2", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "p3", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p4", "<init>", "(Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/InfoDigitalAccountProvider;Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/loading/domain/model/FinanceNavigationEnum;", "IsEnabledMessage", "()Lio/reactivex/Single;", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "WakelockPlusApi", "", "FlutterError", "(Z)Lbr/com/xpinc/finance/loading/domain/model/FinanceNavigationEnum;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;", "(Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;)Lio/reactivex/Single;", "Lio/reactivex/SingleTransformer;", "WakelockPlusApiCompanion", "()Lio/reactivex/SingleTransformer;", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/InfoDigitalAccountProvider;", "Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationUseCase implements INavigationUseCase {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ILoadingHomeRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CustomerCache FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IDigitalAccountFeatureToggle IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final InfoDigitalAccountProvider ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = i2 | i9;
        int i11 = (~(i7 | i2)) | i9 | (~(i8 | i2));
        int i12 = ~((~i2) | i5 | i);
        int i13 = i5 + i + i3 + ((-2027816600) * i6) + ((-1234684791) * i4);
        int i14 = i13 * i13;
        int i15 = (i5 * (-132237830)) + 1711013888 + ((-132237830) * i) + (i10 * 228444679) + (228444679 * i11) + ((-228444679) * i12) + (96206848 * i3) + (811597824 * i6) + (1100742656 * i4) + (1751056384 * i14);
        int i16 = ((i5 * 572746074) - 905264446) + (i * 572746074) + (i10 * (-489)) + (i11 * (-489)) + (i12 * 489) + (i3 * 572745585) + (i6 * 982511336) + (i4 * (-774025351)) + (i14 * 1257177088);
        switch (i15 + (i16 * i16 * 1874919424)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                DigitalAccountDataResponse digitalAccountDataResponse = (DigitalAccountDataResponse) objArr[0];
                int i17 = 2 % 2;
                int i18 = ToggleMessage + 1;
                ToggleMessageCompanion = i18 % 128;
                int i19 = i18 % 2;
                Boolean boolIsEnabledMessage = IsEnabledMessage(digitalAccountDataResponse);
                int i20 = ToggleMessage + 73;
                ToggleMessageCompanion = i20 % 128;
                int i21 = i20 % 2;
                return boolIsEnabledMessage;
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                NavigationUseCase navigationUseCase = (NavigationUseCase) objArr[0];
                Throwable th = (Throwable) objArr[1];
                int i22 = 2 % 2;
                Intrinsics.checkNotNullParameter(navigationUseCase, "");
                Intrinsics.checkNotNullParameter(th, "");
                Single<DigitalAccountDataResponse> singleToggleMessageCompanion = navigationUseCase.ToggleMessageCompanion();
                final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda7
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessage;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i23 = 2 % 2;
                        int i24 = ColorUtilsCompanion + 65;
                        IsEnabledMessage = i24 % 128;
                        int i25 = i24 % 2;
                        Boolean bool = (Boolean) NavigationUseCase.IsEnabledMessageCompanion(-2071203675, new Object[]{(DigitalAccountDataResponse) obj}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 2071203677, DigestSignatureSpi.SHA512_256.ColorUtils());
                        int i26 = IsEnabledMessage + 35;
                        ColorUtilsCompanion = i26 % 128;
                        if (i26 % 2 == 0) {
                            int i27 = 60 / 0;
                        }
                        return bool;
                    }
                };
                Single singleCompose = singleToggleMessageCompanion.map(new Function() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda8
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        int i23 = 2 % 2;
                        int i24 = ColorUtilsCompanion + 71;
                        FlutterError = i24 % 128;
                        int i25 = i24 % 2;
                        Function1 function12 = function1;
                        if (i25 == 0) {
                            return NavigationUseCase.FlutterError(function12, obj);
                        }
                        NavigationUseCase.FlutterError(function12, obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                }).compose(navigationUseCase.WakelockPlusApiCompanion());
                int i23 = ToggleMessageCompanion + 97;
                ToggleMessage = i23 % 128;
                int i24 = i23 % 2;
                return singleCompose;
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return ToggleMessage(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    @Inject
    public NavigationUseCase(InfoDigitalAccountProvider infoDigitalAccountProvider, ILoadingHomeRepository iLoadingHomeRepository, SchedulerFacade schedulerFacade, IDigitalAccountFeatureToggle iDigitalAccountFeatureToggle, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(infoDigitalAccountProvider, "");
        Intrinsics.checkNotNullParameter(iLoadingHomeRepository, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountFeatureToggle, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.ColorUtils = infoDigitalAccountProvider;
        this.IsEnabledMessageCompanion = iLoadingHomeRepository;
        this.ColorUtilsCompanion = schedulerFacade;
        this.IsEnabledMessage = iDigitalAccountFeatureToggle;
        this.FlutterError = customerCache;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 56 / 0;
        return singleSource;
    }

    @Override // br.com.xpinc.finance.loading.domain.usecase.INavigationUseCase
    public final Single<FinanceNavigationEnum> IsEnabledMessage() {
        int i = 2 % 2;
        Single<IsFlutterHomeAvailableResponse> singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = NavigationUseCase.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (IsFlutterHomeAvailableResponse) obj);
                int i5 = ColorUtils + 5;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtilsCompanion;
            }
        };
        Single singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return NavigationUseCase.ColorUtilsCompanion(function12, obj);
                }
                NavigationUseCase.ColorUtilsCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ToggleMessageCompanion + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static final FinanceNavigationEnum FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FinanceNavigationEnum financeNavigationEnum = FinanceNavigationEnum.FLUTTER;
        if (i3 == 0) {
            return financeNavigationEnum;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Single<FinanceNavigationEnum> singleIsEnabledMessageCompanion;
        NavigationUseCase navigationUseCase = (NavigationUseCase) objArr[0];
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse = (IsFlutterHomeAvailableResponse) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(navigationUseCase, "");
            Intrinsics.checkNotNullParameter(isFlutterHomeAvailableResponse, "");
            isFlutterHomeAvailableResponse.getResult();
            throw null;
        }
        Intrinsics.checkNotNullParameter(navigationUseCase, "");
        Intrinsics.checkNotNullParameter(isFlutterHomeAvailableResponse, "");
        if (isFlutterHomeAvailableResponse.getResult()) {
            singleIsEnabledMessageCompanion = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda4
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 53;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    Object[] objArr2 = new Object[0];
                    int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
                    if (i5 == 0) {
                        throw null;
                    }
                    FinanceNavigationEnum financeNavigationEnum = (FinanceNavigationEnum) NavigationUseCase.IsEnabledMessageCompanion(-483890119, objArr2, iColorUtils, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 483890120, DigestSignatureSpi.SHA512_256.ColorUtils());
                    int i6 = IsEnabledMessageCompanion + 67;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return financeNavigationEnum;
                }
            });
            Intrinsics.checkNotNull(singleIsEnabledMessageCompanion);
        } else {
            boolean zColorUtils = navigationUseCase.IsEnabledMessage.ColorUtils();
            if (zColorUtils) {
                int i3 = ToggleMessage + 93;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                singleIsEnabledMessageCompanion = navigationUseCase.ColorUtils();
            } else {
                if (zColorUtils) {
                    throw new NoWhenBranchMatchedException();
                }
                int i5 = ToggleMessageCompanion + 71;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                singleIsEnabledMessageCompanion = navigationUseCase.IsEnabledMessageCompanion();
            }
        }
        return singleIsEnabledMessageCompanion;
    }

    private static final SingleSource ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private final Single<FinanceNavigationEnum> ColorUtils() {
        int i = 2 % 2;
        Single<FinanceNavigationResponse> singleWakelockPlusApi = WakelockPlusApi();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 19;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                SingleSource singleSource = (SingleSource) NavigationUseCase.IsEnabledMessageCompanion(1367882297, new Object[]{this.ColorUtilsCompanion, (FinanceNavigationResponse) obj}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -1367882292, DigestSignatureSpi.SHA512_256.ColorUtils());
                int i4 = IsEnabledMessageCompanion + 95;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSource;
                }
                throw null;
            }
        };
        Single singleFlatMap = singleWakelockPlusApi.flatMap(new Function() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 25;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (SingleSource) NavigationUseCase.IsEnabledMessageCompanion(488603686, new Object[]{function1, obj}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -488603678, DigestSignatureSpi.SHA512_256.ColorUtils());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource FlutterError(NavigationUseCase navigationUseCase, FinanceNavigationResponse financeNavigationResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigationUseCase, "");
        Intrinsics.checkNotNullParameter(financeNavigationResponse, "");
        Single<FinanceNavigationEnum> singleFlutterError = navigationUseCase.FlutterError(financeNavigationResponse.getDigitalAccountNavigation());
        int i4 = ToggleMessageCompanion + 83;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Boolean IsEnabledMessageCompanion(InfoDigitalAccountCache infoDigitalAccountCache) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(infoDigitalAccountCache, "");
            Boolean.valueOf(infoDigitalAccountCache.getInfoDigitalAccount().getHasDigitalAccount());
            throw null;
        }
        Intrinsics.checkNotNullParameter(infoDigitalAccountCache, "");
        Boolean boolValueOf = Boolean.valueOf(infoDigitalAccountCache.getInfoDigitalAccount().getHasDigitalAccount());
        int i3 = ToggleMessageCompanion + 29;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return boolValueOf;
    }

    private static final Boolean WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    private static final SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        SingleSource singleSource;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 23 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = ToggleMessageCompanion + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Boolean IsEnabledMessage(DigitalAccountDataResponse digitalAccountDataResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountDataResponse, "");
            return Boolean.valueOf(digitalAccountDataResponse.getHasDigitalAccount());
        }
        Intrinsics.checkNotNullParameter(digitalAccountDataResponse, "");
        Boolean.valueOf(digitalAccountDataResponse.getHasDigitalAccount());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Boolean WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = 52 / 0;
        return bool;
    }

    private static final FinanceNavigationEnum IsEnabledMessageCompanion(NavigationUseCase navigationUseCase, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigationUseCase, "");
        Intrinsics.checkNotNullParameter(bool, "");
        FinanceNavigationEnum financeNavigationEnumFlutterError = navigationUseCase.FlutterError(bool.booleanValue());
        int i4 = ToggleMessage + 83;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
        return financeNavigationEnumFlutterError;
    }

    private final Single<FinanceNavigationEnum> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Flowable<InfoDigitalAccountCache> flowableSubscribeOn = this.ColorUtils.IsEnabledMessageCompanion().subscribeOn(this.ColorUtilsCompanion.ColorUtils());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 3;
                ColorUtilsCompanion = i3 % 128;
                InfoDigitalAccountCache infoDigitalAccountCache = (InfoDigitalAccountCache) obj;
                if (i3 % 2 == 0) {
                    return NavigationUseCase.ColorUtilsCompanion(infoDigitalAccountCache);
                }
                NavigationUseCase.ColorUtilsCompanion(infoDigitalAccountCache);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFirstOrError = flowableSubscribeOn.map(new Function() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    NavigationUseCase.WakelockPlusApiCompanion(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolWakelockPlusApiCompanion = NavigationUseCase.WakelockPlusApiCompanion(function1, obj);
                int i4 = IsEnabledMessageCompanion + 57;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return boolWakelockPlusApiCompanion;
            }
        }).firstOrError();
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda17
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                NavigationUseCase navigationUseCase = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return NavigationUseCase.IsEnabledMessageCompanion(navigationUseCase, th);
                }
                NavigationUseCase.IsEnabledMessageCompanion(navigationUseCase, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleOnErrorResumeNext = singleFirstOrError.onErrorResumeNext(new Function() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    NavigationUseCase.IsEnabledMessage(function12, obj);
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = NavigationUseCase.IsEnabledMessage(function12, obj);
                int i4 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSourceIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda19
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FinanceNavigationEnum financeNavigationEnum = (FinanceNavigationEnum) NavigationUseCase.IsEnabledMessageCompanion(1748362062, new Object[]{this.ColorUtils, (Boolean) obj}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -1748362062, DigestSignatureSpi.SHA512_256.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return financeNavigationEnum;
            }
        };
        Single<FinanceNavigationEnum> map = singleOnErrorResumeNext.map(new Function() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (FinanceNavigationEnum) NavigationUseCase.IsEnabledMessageCompanion(903651198, new Object[]{function13, obj}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -903651194, DigestSignatureSpi.SHA512_256.ColorUtils());
                }
                int i4 = 5 / 0;
                return (FinanceNavigationEnum) NavigationUseCase.IsEnabledMessageCompanion(903651198, new Object[]{function13, obj}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -903651194, DigestSignatureSpi.SHA512_256.ColorUtils());
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final FinanceNavigationEnum WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FinanceNavigationEnum financeNavigationEnum = (FinanceNavigationEnum) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 7;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return financeNavigationEnum;
    }

    private static final DigitalAccountDataResponse IsEnabledMessage(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            return (DigitalAccountDataResponse) xPDigitalAccountBody.getResult();
        }
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        throw null;
    }

    private final Single<DigitalAccountDataResponse> ToggleMessageCompanion() {
        int i = 2 % 2;
        Single map = this.IsEnabledMessageCompanion.ColorUtilsCompanion().subscribeOn(this.ColorUtilsCompanion.ColorUtils()).map(new NavigationUseCase$$ExternalSyntheticLambda6(new Function1() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                IsEnabledMessage = i3 % 128;
                XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) obj;
                if (i3 % 2 != 0) {
                    return NavigationUseCase.ColorUtilsCompanion(xPDigitalAccountBody);
                }
                NavigationUseCase.ColorUtilsCompanion(xPDigitalAccountBody);
                throw null;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessage + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final DigitalAccountDataResponse WakelockPlusApiCodec(Function1 function1, Object obj) {
        DigitalAccountDataResponse digitalAccountDataResponse;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            digitalAccountDataResponse = (DigitalAccountDataResponse) function1.invoke(obj);
            int i3 = 89 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            digitalAccountDataResponse = (DigitalAccountDataResponse) function1.invoke(obj);
        }
        int i4 = ToggleMessageCompanion + 33;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountDataResponse;
    }

    private final Single<FinanceNavigationResponse> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<FinanceNavigationResponse> singleSubscribeOn = this.IsEnabledMessageCompanion.IsEnabledMessage().subscribeOn(this.ColorUtilsCompanion.ColorUtils());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        int i4 = ToggleMessage + 111;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSubscribeOn;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final FinanceNavigationEnum FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 5;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (!(!p0)) {
            int i5 = i2 + 111;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                this.FlutterError.ColorUtils();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Customer customerColorUtils = this.FlutterError.ColorUtils();
            if (customerColorUtils != null && !customerColorUtils.isCoOwner()) {
                int i6 = ToggleMessageCompanion + 71;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
                return FinanceNavigationEnum.DIGITAL_ACCOUNT_HOME;
            }
        }
        return FinanceNavigationEnum.INVESTMENT_ACCOUNT_WITHOUT_ACTIVATION_HOME;
    }

    private final Single<FinanceNavigationEnum> FlutterError(final DigitalAccountNavigation p0) {
        int i = 2 % 2;
        Single<FinanceNavigationEnum> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FinanceNavigationEnum financeNavigationEnumIsEnabledMessageCompanion = NavigationUseCase.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, p0);
                int i5 = IsEnabledMessage + 29;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return financeNavigationEnumIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ToggleMessageCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final FinanceNavigationEnum FlutterError(NavigationUseCase navigationUseCase, DigitalAccountNavigation digitalAccountNavigation) {
        int i;
        FinanceNavigationEnum financeNavigationEnum;
        int i2;
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationUseCase, "");
        Intrinsics.checkNotNullParameter(digitalAccountNavigation, "");
        Customer customerColorUtils = navigationUseCase.FlutterError.ColorUtils();
        if ((customerColorUtils != null && customerColorUtils.isCoOwner()) || (i = WhenMappings.$EnumSwitchMapping$0[digitalAccountNavigation.ordinal()]) == 1) {
            return FinanceNavigationEnum.INVESTMENT_ACCOUNT_WITHOUT_ACTIVATION_HOME;
        }
        if (i != 2) {
            int i4 = ToggleMessageCompanion + 67;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0 ? i == 3 : i == 5) {
                return FinanceNavigationEnum.BIOMETRY_INCENTIVE;
            }
            if (i != 4) {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                financeNavigationEnum = FinanceNavigationEnum.BIOMETRY_INELIGIBLE;
                i2 = ToggleMessage + 85;
                ToggleMessageCompanion = i2 % 128;
                int i5 = i2 % 2;
                return financeNavigationEnum;
            }
            financeNavigationEnum = FinanceNavigationEnum.BIOMETRY_PENDING;
            i2 = ToggleMessageCompanion + 99;
        } else {
            financeNavigationEnum = FinanceNavigationEnum.DIGITAL_ACCOUNT_HOME;
            i2 = ToggleMessageCompanion + 69;
        }
        ToggleMessage = i2 % 128;
        int i52 = i2 % 2;
        return financeNavigationEnum;
    }

    private final SingleTransformer<Boolean, Boolean> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        SingleTransformer<Boolean, Boolean> singleTransformer = new SingleTransformer() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.SingleTransformer
            public final SingleSource apply(Single single) {
                SingleSource singleSourceIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 119;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    singleSourceIsEnabledMessage = NavigationUseCase.IsEnabledMessage(this.IsEnabledMessage, single);
                    int i4 = 60 / 0;
                } else {
                    singleSourceIsEnabledMessage = NavigationUseCase.IsEnabledMessage(this.IsEnabledMessage, single);
                }
                int i5 = ColorUtils + 83;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessage;
            }
        };
        int i2 = ToggleMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return singleTransformer;
        }
        throw null;
    }

    private static final SingleSource CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = ToggleMessage + 123;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 16 / 0;
        }
        return singleSource;
    }

    private static final SingleSource FlutterError(final NavigationUseCase navigationUseCase, Single single) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationUseCase, "");
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = NavigationUseCase.ColorUtils(this.IsEnabledMessageCompanion, (Boolean) obj);
                int i5 = FlutterError + 109;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 37 / 0;
                }
                return singleSourceColorUtils;
            }
        };
        Single singleFlatMap = single.flatMap(new Function() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceMessages_gKt = NavigationUseCase.Messages_gKt(function1, obj);
                int i5 = ColorUtilsCompanion + 43;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceMessages_gKt;
            }
        });
        int i2 = ToggleMessageCompanion + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 66 / 0;
        }
        return singleFlatMap;
    }

    private static final SingleSource ColorUtilsCompanion(NavigationUseCase navigationUseCase, final Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationUseCase, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Single singleAndThen = navigationUseCase.ColorUtils.ColorUtils(bool.booleanValue()).subscribeOn(navigationUseCase.ColorUtilsCompanion.IsEnabledMessage()).observeOn(navigationUseCase.ColorUtilsCompanion.IsEnabledMessage()).andThen(Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessageCompanion = NavigationUseCase.IsEnabledMessageCompanion(bool);
                int i5 = IsEnabledMessage + 65;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return singleAndThen;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ArtificialStackFrames(function1, obj);
        }
        ArtificialStackFrames(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        NavigationUseCase navigationUseCase = (NavigationUseCase) objArr[0];
        FinanceNavigationResponse financeNavigationResponse = (FinanceNavigationResponse) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(navigationUseCase, financeNavigationResponse);
            throw null;
        }
        SingleSource singleSourceFlutterError = FlutterError(navigationUseCase, financeNavigationResponse);
        int i3 = ToggleMessage + 31;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 15 / 0;
        }
        return singleSourceFlutterError;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FinanceNavigationEnum financeNavigationEnumWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = ToggleMessageCompanion + 13;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
        return financeNavigationEnumWakelockPlusApiCompanioncodec2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Boolean bool = (Boolean) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        if (i3 != 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FinanceNavigationEnum financeNavigationEnumFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 49;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return financeNavigationEnumFlutterError;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        NavigationUseCase navigationUseCase = (NavigationUseCase) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(navigationUseCase, bool);
        }
        IsEnabledMessageCompanion(navigationUseCase, bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Boolean FlutterError(Boolean bool) {
        return (Boolean) IsEnabledMessageCompanion(1530502807, new Object[]{bool}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -1530502804, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    private static final SingleSource FlutterError(NavigationUseCase navigationUseCase, Throwable th) {
        return (SingleSource) IsEnabledMessageCompanion(-2104551898, new Object[]{navigationUseCase, th}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 2104551904, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    private static final SingleSource FlutterError(NavigationUseCase navigationUseCase, IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse) {
        return (SingleSource) IsEnabledMessageCompanion(-1053112776, new Object[]{navigationUseCase, isFlutterHomeAvailableResponse}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 1053112783, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(DigitalAccountDataResponse digitalAccountDataResponse) {
        return (Boolean) IsEnabledMessageCompanion(-2071203675, new Object[]{digitalAccountDataResponse}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 2071203677, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    public static /* synthetic */ Boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i4 = ToggleMessage + 85;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return boolWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceCoroutineDebuggingKt = CoroutineDebuggingKt(function1, obj);
        int i4 = ToggleMessage + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceCoroutineDebuggingKt;
    }

    public static /* synthetic */ FinanceNavigationEnum ColorUtilsCompanion() {
        return (FinanceNavigationEnum) IsEnabledMessageCompanion(-483890119, new Object[0], DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 483890120, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(NavigationUseCase navigationUseCase, IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) IsEnabledMessageCompanion(-1053112776, new Object[]{navigationUseCase, isFlutterHomeAvailableResponse}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 1053112783, DigestSignatureSpi.SHA512_256.ColorUtils());
        int i4 = ToggleMessage + 93;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(InfoDigitalAccountCache infoDigitalAccountCache) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(infoDigitalAccountCache);
        }
        IsEnabledMessageCompanion(infoDigitalAccountCache);
        throw null;
    }

    public static /* synthetic */ FinanceNavigationEnum ToggleMessage(Function1 function1, Object obj) {
        return (FinanceNavigationEnum) IsEnabledMessageCompanion(903651198, new Object[]{function1, obj}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -903651194, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    public static /* synthetic */ FinanceNavigationEnum FlutterError(NavigationUseCase navigationUseCase, Boolean bool) {
        return (FinanceNavigationEnum) IsEnabledMessageCompanion(1748362062, new Object[]{navigationUseCase, bool}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -1748362062, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool2 = (Boolean) IsEnabledMessageCompanion(1530502807, new Object[]{bool}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -1530502804, DigestSignatureSpi.SHA512_256.ColorUtils());
        int i4 = ToggleMessage + 85;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return bool2;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(NavigationUseCase navigationUseCase, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(navigationUseCase, bool);
        }
        ColorUtilsCompanion(navigationUseCase, bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountDataResponse ColorUtilsCompanion(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountDataResponse digitalAccountDataResponseIsEnabledMessage = IsEnabledMessage(xPDigitalAccountBody);
        int i4 = ToggleMessage + 89;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountDataResponseIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(NavigationUseCase navigationUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSource = (SingleSource) IsEnabledMessageCompanion(-2104551898, new Object[]{navigationUseCase, th}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 2104551904, DigestSignatureSpi.SHA512_256.ColorUtils());
        int i3 = ToggleMessageCompanion + 31;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(NavigationUseCase navigationUseCase, Single single) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(navigationUseCase, single);
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        int i5 = ToggleMessage + 53;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(NavigationUseCase navigationUseCase, FinanceNavigationResponse financeNavigationResponse) {
        return (SingleSource) IsEnabledMessageCompanion(1367882297, new Object[]{navigationUseCase, financeNavigationResponse}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -1367882292, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    public static /* synthetic */ DigitalAccountDataResponse ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountDataResponse digitalAccountDataResponseWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        int i4 = ToggleMessage + 15;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountDataResponseWakelockPlusApiCodec;
    }

    public static /* synthetic */ FinanceNavigationEnum IsEnabledMessageCompanion(NavigationUseCase navigationUseCase, DigitalAccountNavigation digitalAccountNavigation) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FinanceNavigationEnum financeNavigationEnumFlutterError = FlutterError(navigationUseCase, digitalAccountNavigation);
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return financeNavigationEnumFlutterError;
    }

    public static /* synthetic */ Boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = ToggleMessageCompanion + 79;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return boolWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        return singleSourceWakelockPlusApi;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[DigitalAccountNavigation.values().length];
            try {
                iArr[DigitalAccountNavigation.InvestmentAccountHome.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DigitalAccountNavigation.DigitalAccountHome.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DigitalAccountNavigation.BiometricsIncentive.ordinal()] = 3;
                int i3 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DigitalAccountNavigation.BiometricsPending.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DigitalAccountNavigation.BiometricsIneligible.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = ToggleMessage + 3;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceToggleMessageCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (SingleSource) IsEnabledMessageCompanion(488603686, new Object[]{function1, obj}, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -488603678, DigestSignatureSpi.SHA512_256.ColorUtils());
    }
}
