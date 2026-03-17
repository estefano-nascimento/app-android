package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IIsFlutterHomeEnabledFeatureToggle;
import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.model.IsFlutterHomeAvailableResponse;
import br.com.xpinc.finance.navigations.deeplinks.home.InvestmentAccountWithDigitalAccountDeeplink;
import br.com.xpinc.mobile.commons.navigation.finance.account.investments.IInvestmentAccountDeeplinkMediator;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\f\u0012\b\u0012\u0006*\u00020\u000e0\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/InvestmentAccountDeeplinkMediator;", "Lbr/com/xpinc/mobile/commons/navigation/finance/account/investments/IInvestmentAccountDeeplinkMediator;", "", "p0", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "p1", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IIsFlutterHomeEnabledFeatureToggle;", "p2", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IIsFlutterHomeEnabledFeatureToggle;)V", "", "FlutterError", "(Z)Ljava/lang/String;", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/IsFlutterHomeAvailableResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "IsEnabledMessage", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IIsFlutterHomeEnabledFeatureToggle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountDeeplinkMediator implements IInvestmentAccountDeeplinkMediator {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IIsFlutterHomeEnabledFeatureToggle ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IDigitalAccountRequestHandler IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i5);
        int i9 = (~(i7 | i3)) | i8 | (~(i5 | i3));
        int i10 = (~((~i5) | i6)) | (~(i6 | i3));
        int i11 = (~((~i3) | i7)) | i8;
        int i12 = i6 + i5 + i2 + (1821889583 * i) + ((-349070011) * i4);
        int i13 = i12 * i12;
        int i14 = (575745661 * i6) + 325058560 + (1920428227 * i5) + (i9 * 448227522) + ((-448227522) * i10) + (448227522 * i11) + (1472200704 * i2) + (473956352 * i) + (1723858944 * i4) + ((-1436549120) * i13);
        int i15 = (i6 * 921699331) + 387174459 + (i5 * 921699517) + (i9 * 62) + (i10 * (-62)) + (i11 * 62) + (i2 * 921699455) + (i * 347275089) + (i4 * 1925323067) + (i13 * 94371840);
        int i16 = i14 + (i15 * i15 * (-174063616));
        return i16 != 1 ? i16 != 2 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public InvestmentAccountDeeplinkMediator(String str, IDigitalAccountRequestHandler iDigitalAccountRequestHandler, IIsFlutterHomeEnabledFeatureToggle iIsFlutterHomeEnabledFeatureToggle) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountRequestHandler, "");
        Intrinsics.checkNotNullParameter(iIsFlutterHomeEnabledFeatureToggle, "");
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = iDigitalAccountRequestHandler;
        this.ColorUtils = iIsFlutterHomeEnabledFeatureToggle;
    }

    private static final String IsEnabledMessage(InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediator) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountDeeplinkMediator, "");
            Intrinsics.checkNotNull(investmentAccountDeeplinkMediator.IsEnabledMessageCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountDeeplinkMediator, "");
        String str = investmentAccountDeeplinkMediator.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(str);
        int i3 = IsEnabledMessage + 121;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    private static final Boolean IsEnabledMessage(IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(isFlutterHomeAvailableResponse, "");
            Boolean.valueOf(isFlutterHomeAvailableResponse.getResult());
            throw null;
        }
        Intrinsics.checkNotNullParameter(isFlutterHomeAvailableResponse, "");
        Boolean boolValueOf = Boolean.valueOf(isFlutterHomeAvailableResponse.getResult());
        int i3 = ToggleMessage + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return boolValueOf;
        }
        obj.hashCode();
        throw null;
    }

    private static final Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = ToggleMessage + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return bool;
    }

    private static final SingleSource FlutterError(final InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediator) {
        Single map;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountDeeplinkMediator, "");
        if (investmentAccountDeeplinkMediator.IsEnabledMessageCompanion != null) {
            map = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.InvestmentAccountDeeplinkMediator$$ExternalSyntheticLambda3
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 125;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        Object[] objArr = {this.ColorUtils};
                        return (String) InvestmentAccountDeeplinkMediator.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -958084575, objArr, 958084575);
                    }
                    Object[] objArr2 = {this.ColorUtils};
                    int i6 = 93 / 0;
                    return (String) InvestmentAccountDeeplinkMediator.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -958084575, objArr2, 958084575);
                }
            });
            Intrinsics.checkNotNull(map);
        } else {
            Single<IsFlutterHomeAvailableResponse> singleColorUtilsCompanion = investmentAccountDeeplinkMediator.ColorUtilsCompanion();
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.InvestmentAccountDeeplinkMediator$$ExternalSyntheticLambda4
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 79;
                    ColorUtils = i5 % 128;
                    IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse = (IsFlutterHomeAvailableResponse) obj;
                    if (i5 % 2 != 0) {
                        return InvestmentAccountDeeplinkMediator.FlutterError(isFlutterHomeAvailableResponse);
                    }
                    InvestmentAccountDeeplinkMediator.FlutterError(isFlutterHomeAvailableResponse);
                    throw null;
                }
            };
            Single<R> map2 = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.InvestmentAccountDeeplinkMediator$$ExternalSyntheticLambda5
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 25;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        Object[] objArr = {function1, obj};
                        return (Boolean) InvestmentAccountDeeplinkMediator.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 87653585, objArr, -87653583);
                    }
                    Object[] objArr2 = {function1, obj};
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.InvestmentAccountDeeplinkMediator$$ExternalSyntheticLambda6
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 93;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    String strColorUtils = InvestmentAccountDeeplinkMediator.ColorUtils(this.IsEnabledMessage, (Boolean) obj);
                    int i7 = IsEnabledMessageCompanion + 33;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return strColorUtils;
                }
            };
            map = map2.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.InvestmentAccountDeeplinkMediator$$ExternalSyntheticLambda7
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 61;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Function1 function13 = function12;
                    if (i6 == 0) {
                        return InvestmentAccountDeeplinkMediator.ColorUtils(function13, obj);
                    }
                    InvestmentAccountDeeplinkMediator.ColorUtils(function13, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            Intrinsics.checkNotNull(map);
            int i4 = ToggleMessage + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return map;
    }

    private static final String FlutterError(Function1 function1, Object obj) {
        String str;
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            str = (String) function1.invoke(obj);
            int i3 = 47 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            str = (String) function1.invoke(obj);
        }
        int i4 = ToggleMessage + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return str;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediator = (InvestmentAccountDeeplinkMediator) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountDeeplinkMediator, "");
        Intrinsics.checkNotNullParameter(bool, "");
        String strFlutterError = investmentAccountDeeplinkMediator.FlutterError(bool.booleanValue());
        investmentAccountDeeplinkMediator.IsEnabledMessageCompanion = strFlutterError;
        int i4 = IsEnabledMessage + 107;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final String FlutterError(boolean p0) {
        int i = 2 % 2;
        String strColorUtils = new InvestmentAccountWithDigitalAccountDeeplink(this.ColorUtilsCompanion, false, p0).ColorUtils();
        int i2 = ToggleMessage + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return strColorUtils;
    }

    private final Single<IsFlutterHomeAvailableResponse> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<IsFlutterHomeAvailableResponse> singleOnErrorReturn = this.ColorUtils.ColorUtils() ? this.IsEnabledMessage.Messages_gKt().onErrorReturn(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.InvestmentAccountDeeplinkMediator$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 91;
                IsEnabledMessageCompanion = i5 % 128;
                Throwable th = (Throwable) obj;
                if (i5 % 2 != 0) {
                    return InvestmentAccountDeeplinkMediator.ColorUtilsCompanion(th);
                }
                InvestmentAccountDeeplinkMediator.ColorUtilsCompanion(th);
                throw null;
            }
        }) : Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.InvestmentAccountDeeplinkMediator$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 105;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return InvestmentAccountDeeplinkMediator.IsEnabledMessageCompanion();
                }
                InvestmentAccountDeeplinkMediator.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNull(singleOnErrorReturn);
        int i4 = IsEnabledMessage + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
        return singleOnErrorReturn;
    }

    private static final IsFlutterHomeAvailableResponse IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse = new IsFlutterHomeAvailableResponse(false);
        int i2 = ToggleMessage + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return isFlutterHomeAvailableResponse;
        }
        throw null;
    }

    private static final IsFlutterHomeAvailableResponse FlutterError() {
        int i = 2 % 2;
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse = new IsFlutterHomeAvailableResponse(false);
        int i2 = ToggleMessage + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return isFlutterHomeAvailableResponse;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(function1, obj);
            throw null;
        }
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i3 = IsEnabledMessage + 75;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return boolIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediator = (InvestmentAccountDeeplinkMediator) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(investmentAccountDeeplinkMediator);
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        return strIsEnabledMessage;
    }

    private static final String IsEnabledMessageCompanion(InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediator, Boolean bool) {
        Object[] objArr = {investmentAccountDeeplinkMediator, bool};
        return (String) FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1063550524, objArr, -1063550523);
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediator) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(investmentAccountDeeplinkMediator);
        int i4 = ToggleMessage + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean FlutterError(IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(isFlutterHomeAvailableResponse);
        int i4 = IsEnabledMessage + 101;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return boolIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ String ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(function1, obj);
        int i4 = ToggleMessage + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ String ColorUtils(InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediator) {
        Object[] objArr = {investmentAccountDeeplinkMediator};
        return (String) FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -958084575, objArr, 958084575);
    }

    public static /* synthetic */ String ColorUtils(InvestmentAccountDeeplinkMediator investmentAccountDeeplinkMediator, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {investmentAccountDeeplinkMediator, bool};
            return (String) FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1063550524, objArr, -1063550523);
        }
        Object[] objArr2 = {investmentAccountDeeplinkMediator, bool};
        int i3 = 28 / 0;
        return (String) FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1063550524, objArr2, -1063550523);
    }

    public static /* synthetic */ IsFlutterHomeAvailableResponse ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponseIsEnabledMessageCompanion = IsEnabledMessageCompanion(th);
        int i4 = IsEnabledMessage + 27;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return isFlutterHomeAvailableResponseIsEnabledMessageCompanion;
    }

    public static /* synthetic */ IsFlutterHomeAvailableResponse IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponseFlutterError = FlutterError();
        int i3 = ToggleMessage + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return isFlutterHomeAvailableResponseFlutterError;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (Boolean) FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 87653585, objArr, -87653583);
    }
}
