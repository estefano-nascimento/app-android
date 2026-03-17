package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.activation.service.model.ActivationResponse;
import br.com.xpinc.finance.activation.service.model.BankAccountStatusResponse;
import br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountActivationRepository;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import br.com.xpinc.mobile.soma.toggle.BuildConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\f\u0012\b\u0012\u0006*\u00020\b0\b0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eH\u0002¢\u0006\u0004\b\n\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/ActivateDigitalAccountV1UseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV1UseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;", "p0", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "p1", "<init>", "(Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;Lbr/com/xpinc/financecomponenents/otp/OtpProvider;)V", "", "Lio/reactivex/Single;", "FlutterError", "(Ljava/lang/Boolean;)Lio/reactivex/Single;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lio/reactivex/SingleTransformer;", "Lkotlin/Pair;", "", "()Lio/reactivex/SingleTransformer;", "ColorUtils", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActivateDigitalAccountV1UseCase implements IActivateDigitalAccountV1UseCase {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IDigitalAccountActivationRepository IsEnabledMessage;
    private final OtpProvider FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | (~(i7 | i5)) | (~(i8 | i5));
        int i10 = ~i5;
        int i11 = (~(i10 | i2)) | (~(i8 | i2));
        int i12 = ~(i8 | i7 | i10);
        int i13 = i5 + i2 + i3 + ((-2109949842) * i6) + (2078889904 * i4);
        int i14 = i13 * i13;
        int i15 = ((-1963971821) * i5) + 932184064 + (61854959 * i2) + (1134570258 * i9) + (i11 * (-1134570258)) + ((-1134570258) * i12) + (1196425216 * i3) + (610271232 * i6) + (922746880 * i4) + (671350784 * i14);
        int i16 = (i5 * (-573803825)) + 196542130 + (i2 * (-573802789)) + (i9 * AppToAppConstants.ERROR_AUTH_CODE_EXPIRED) + (i11 * 518) + (i12 * 518) + (i3 * (-573803307)) + (i6 * (-843101306)) + (i4 * (-1524517520)) + (i14 * 458489856);
        int i17 = i15 + (i16 * i16 * 64749568);
        if (i17 != 1) {
            return i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr);
        }
        ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase = (ActivateDigitalAccountV1UseCase) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i18 = 2 % 2;
        int i19 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i19 % 128;
        int i20 = i19 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(activateDigitalAccountV1UseCase, bool);
        int i21 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i21 % 128;
        int i22 = i21 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    @Inject
    public ActivateDigitalAccountV1UseCase(IDigitalAccountActivationRepository iDigitalAccountActivationRepository, OtpProvider otpProvider) {
        Intrinsics.checkNotNullParameter(iDigitalAccountActivationRepository, "");
        Intrinsics.checkNotNullParameter(otpProvider, "");
        this.IsEnabledMessage = iDigitalAccountActivationRepository;
        this.FlutterError = otpProvider;
    }

    private static final SingleSource IsEnabledMessage(ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase, boolean z, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activateDigitalAccountV1UseCase, "");
        Intrinsics.checkNotNullParameter(str, "");
        Single<XPDigitalAccountBody<ActivationResponse>> singleColorUtils = activateDigitalAccountV1UseCase.IsEnabledMessage.ColorUtils("", str, z);
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleColorUtils;
        }
        throw null;
    }

    private static final SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    private static final Boolean ColorUtilsCompanion(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            Boolean.valueOf(((ActivationResponse) xPDigitalAccountBody.getResult()).getActivated());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Boolean boolValueOf = Boolean.valueOf(((ActivationResponse) xPDigitalAccountBody.getResult()).getActivated());
        int i3 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return boolValueOf;
    }

    private static final Boolean Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IActivateDigitalAccountV1UseCase
    public final Single<Boolean> FlutterError(Boolean p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            final boolean zBooleanValue = p0.booleanValue();
            Single<String> singleColorUtils = this.FlutterError.ColorUtils();
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda8
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 69;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    SingleSource singleSourceColorUtils = ActivateDigitalAccountV1UseCase.ColorUtils(this.IsEnabledMessageCompanion, zBooleanValue, (String) obj);
                    int i7 = FlutterError + 125;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return singleSourceColorUtils;
                }
            };
            Single<R> singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda9
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 15;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    SingleSource singleSource = (SingleSource) ActivateDigitalAccountV1UseCase.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{function1, obj}, 239753900, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -239753900, BuildConfig.ColorUtilsCompanion());
                    int i7 = ColorUtilsCompanion + 99;
                    FlutterError = i7 % 128;
                    if (i7 % 2 != 0) {
                        return singleSource;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda10
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 29;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Boolean bool = (Boolean) ActivateDigitalAccountV1UseCase.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{(XPDigitalAccountBody) obj}, 1236809318, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1236809316, BuildConfig.ColorUtilsCompanion());
                    int i7 = FlutterError + 65;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return bool;
                }
            };
            Single<Boolean> map = singleFlatMap.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda11
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 41;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        ActivateDigitalAccountV1UseCase.ColorUtils(function12, obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    Boolean boolColorUtils = ActivateDigitalAccountV1UseCase.ColorUtils(function12, obj);
                    int i6 = IsEnabledMessageCompanion + 95;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return boolColorUtils;
                }
            });
            if (map != null) {
                return map;
            }
        }
        Single singleCompose = ((Single) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{this}, 145933111, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -145933106, BuildConfig.ColorUtilsCompanion())).compose(FlutterError());
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 5;
                IsEnabledMessageCompanion = i5 % 128;
                Object obj2 = null;
                if (i5 % 2 == 0) {
                    ActivateDigitalAccountV1UseCase.ColorUtils(this.ColorUtilsCompanion, (Pair) obj);
                    throw null;
                }
                SingleSource singleSourceColorUtils = ActivateDigitalAccountV1UseCase.ColorUtils(this.ColorUtilsCompanion, (Pair) obj);
                int i6 = ColorUtils + 103;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return singleSourceColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap2 = singleCompose.flatMap(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda13
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 33;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = ActivateDigitalAccountV1UseCase.IsEnabledMessageCompanion(function13, obj);
                int i7 = FlutterError + 117;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return singleSourceIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 61;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Boolean boolIsEnabledMessageCompanion = ActivateDigitalAccountV1UseCase.IsEnabledMessageCompanion((XPDigitalAccountBody) obj);
                int i7 = ColorUtilsCompanion + 35;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    return boolIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<Boolean> map2 = singleFlatMap2.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 37;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Boolean bool = (Boolean) ActivateDigitalAccountV1UseCase.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{function14, obj}, 251681914, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -251681910, BuildConfig.ColorUtilsCompanion());
                int i7 = ColorUtils + 63;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return bool;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return map2;
    }

    private static final SingleSource ColorUtilsCompanion(ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(activateDigitalAccountV1UseCase, "");
            Intrinsics.checkNotNullParameter(pair, "");
            return activateDigitalAccountV1UseCase.IsEnabledMessage.ColorUtils("", (String) pair.getSecond(), ((Boolean) pair.getFirst()).booleanValue());
        }
        Intrinsics.checkNotNullParameter(activateDigitalAccountV1UseCase, "");
        Intrinsics.checkNotNullParameter(pair, "");
        activateDigitalAccountV1UseCase.IsEnabledMessage.ColorUtils("", (String) pair.getSecond(), ((Boolean) pair.getFirst()).booleanValue());
        throw null;
    }

    private static final SingleSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 43 / 0;
        return singleSource;
    }

    private static final Boolean IsEnabledMessage(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Boolean boolValueOf = Boolean.valueOf(((ActivationResponse) xPDigitalAccountBody.getResult()).getActivated());
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static final Boolean WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Boolean boolValueOf = Boolean.valueOf(((BankAccountStatusResponse) xPDigitalAccountBody.getResult()).getHasBankAccount());
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        Single<XPDigitalAccountBody<BankAccountStatusResponse>> singleColorUtilsCompanion = ((ActivateDigitalAccountV1UseCase) objArr[0]).IsEnabledMessage.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolFlutterError = ActivateDigitalAccountV1UseCase.FlutterError((XPDigitalAccountBody) obj);
                int i5 = ColorUtils + 97;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        SingleSource map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    ActivateDigitalAccountV1UseCase.ColorUtilsCompanion(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolColorUtilsCompanion = ActivateDigitalAccountV1UseCase.ColorUtilsCompanion(function1, obj);
                int i4 = IsEnabledMessageCompanion + 3;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 67 / 0;
                }
                return boolColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Boolean WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    private final SingleTransformer<Boolean, Pair<Boolean, String>> FlutterError() {
        int i = 2 % 2;
        SingleTransformer<Boolean, Pair<Boolean, String>> singleTransformer = new SingleTransformer() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.SingleTransformer
            public final SingleSource apply(Single single) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = ActivateDigitalAccountV1UseCase.ColorUtils(this.ColorUtilsCompanion, single);
                int i5 = ColorUtils + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceColorUtils;
                }
                throw null;
            }
        };
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleTransformer;
    }

    private static final SingleSource IsEnabledMessageCompanion(final ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase, Single single) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activateDigitalAccountV1UseCase, "");
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource = (SingleSource) ActivateDigitalAccountV1UseCase.IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{this.FlutterError, (Boolean) obj}, -1436020787, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1436020788, BuildConfig.ColorUtilsCompanion());
                int i5 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSource;
            }
        };
        Single singleFlatMap = single.flatMap(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceWakelockPlusApi = ActivateDigitalAccountV1UseCase.WakelockPlusApi(function1, obj);
                if (i4 == 0) {
                    int i5 = 3 / 0;
                }
                return singleSourceWakelockPlusApi;
            }
        });
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return singleSource;
    }

    private static final SingleSource IsEnabledMessageCompanion(ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase, final Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activateDigitalAccountV1UseCase, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Single<String> singleColorUtils = activateDigitalAccountV1UseCase.FlutterError.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 77;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean bool2 = bool;
                String str = (String) obj;
                if (i4 == 0) {
                    return ActivateDigitalAccountV1UseCase.ColorUtils(bool2, str);
                }
                ActivateDigitalAccountV1UseCase.ColorUtils(bool2, str);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        SingleSource map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV1UseCase$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Pair pairToggleMessage = ActivateDigitalAccountV1UseCase.ToggleMessage(function1, obj);
                int i5 = ColorUtils + 9;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return pairToggleMessage;
            }
        });
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }

    private static final Pair IsEnabledMessage(Boolean bool, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        Intrinsics.checkNotNullParameter(str, "");
        Pair pair = new Pair(bool, str);
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pair;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(xPDigitalAccountBody);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return boolColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceToggleMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Boolean ToggleMessage(XPDigitalAccountBody xPDigitalAccountBody) {
        return (Boolean) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{xPDigitalAccountBody}, 865634158, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -865634155, BuildConfig.ColorUtilsCompanion());
    }

    private final Single<Boolean> ColorUtilsCompanion() {
        return (Single) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{this}, 145933111, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -145933106, BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ Pair ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return pairWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        if (i3 != 0) {
            int i4 = 54 / 0;
        }
        return singleSourceWakelockPlusApiCodec;
    }

    public static /* synthetic */ Boolean FlutterError(XPDigitalAccountBody xPDigitalAccountBody) {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            bool = (Boolean) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{xPDigitalAccountBody}, 865634158, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -865634155, BuildConfig.ColorUtilsCompanion());
            int i3 = 66 / 0;
        } else {
            bool = (Boolean) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{xPDigitalAccountBody}, 865634158, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -865634155, BuildConfig.ColorUtilsCompanion());
        }
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public static /* synthetic */ Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolMessages_gKt = Messages_gKt(function1, obj);
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return boolMessages_gKt;
        }
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(xPDigitalAccountBody);
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return boolIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase, Boolean bool) {
        return (SingleSource) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{activateDigitalAccountV1UseCase, bool}, -1436020787, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1436020788, BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ Pair ColorUtils(Boolean bool, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(bool, str);
        }
        IsEnabledMessage(bool, str);
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase, boolean z, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(activateDigitalAccountV1UseCase, z, str);
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource ColorUtils(ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(activateDigitalAccountV1UseCase, pair);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtils(ActivateDigitalAccountV1UseCase activateDigitalAccountV1UseCase, Single single) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(activateDigitalAccountV1UseCase, single);
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceWakelockPlusApiCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        return boolWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Boolean FlutterError(Function1 function1, Object obj) {
        return (Boolean) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{function1, obj}, 251681914, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -251681910, BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ Boolean ColorUtils(XPDigitalAccountBody xPDigitalAccountBody) {
        return (Boolean) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{xPDigitalAccountBody}, 1236809318, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1236809316, BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        return (SingleSource) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), new Object[]{function1, obj}, 239753900, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -239753900, BuildConfig.ColorUtilsCompanion());
    }
}
