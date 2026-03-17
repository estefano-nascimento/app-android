package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountActivationAntiFraudRepository;
import br.com.xpinc.finance.activation.service.model.ActivationResponse;
import br.com.xpinc.finance.activation.service.model.BankAccountStatusResponse;
import br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountActivationRepository;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.DigitalAccountActivationAuthType;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.signers.Ed25519ctxSigner;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/ActivateDigitalAccountV2UseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV2UseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;", "p0", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;", "p1", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "p2", "<init>", "(Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;)V", "", "Lio/reactivex/Completable;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType;", "IsEnabledMessage", "()Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActivateDigitalAccountV2UseCase implements IActivateDigitalAccountV2UseCase {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IDigitalAccountActivationRepository IsEnabledMessageCompanion;
    private final IDigitalAccountActivationAntiFraudRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IDigitalAccountFeatureToggle FlutterError;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~((~i5) | i7 | i2);
        int i9 = (~i2) | i7;
        int i10 = i8 | (~(i9 | i5)) | (~(i | i5 | i2));
        int i11 = ~i9;
        int i12 = (~(i2 | i)) | i5 | i11;
        int i13 = (~(i7 | i5)) | i11;
        int i14 = i + i5 + i3 + (933655473 * i6) + ((-1037598838) * i4);
        int i15 = i14 * i14;
        int i16 = (((-1556109539) * i) - 925892608) + (470833381 * i5) + (i10 * (-1134012188)) + (1134012188 * i12) + ((-1134012188) * i13) + (1604845568 * i3) + ((-1691877376) * i6) + ((-393216000) * i4) + ((-1633878016) * i15);
        int i17 = ((i * (-727610197)) - 1081761860) + (i5 * (-727608285)) + (i10 * 956) + (i12 * (-956)) + (i13 * 956) + (i3 * (-727609241)) + (i6 * 1532828727) + (i4 * (-747900794)) + (i15 * 556466176);
        int i18 = i16 + (i17 * i17 * (-1911357440));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? IsEnabledMessage(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public ActivateDigitalAccountV2UseCase(IDigitalAccountActivationRepository iDigitalAccountActivationRepository, IDigitalAccountActivationAntiFraudRepository iDigitalAccountActivationAntiFraudRepository, IDigitalAccountFeatureToggle iDigitalAccountFeatureToggle) {
        Intrinsics.checkNotNullParameter(iDigitalAccountActivationRepository, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountActivationAntiFraudRepository, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountFeatureToggle, "");
        this.IsEnabledMessageCompanion = iDigitalAccountActivationRepository;
        this.IsEnabledMessage = iDigitalAccountActivationAntiFraudRepository;
        this.FlutterError = iDigitalAccountFeatureToggle;
    }

    private static final Boolean ColorUtilsCompanion(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            return Boolean.valueOf(((ActivationResponse) xPDigitalAccountBody.getResult()).getActivated());
        }
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Boolean.valueOf(((ActivationResponse) xPDigitalAccountBody.getResult()).getActivated());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(ActivateDigitalAccountV2UseCase activateDigitalAccountV2UseCase, String str, Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activateDigitalAccountV2UseCase, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Single<XPDigitalAccountBody<ActivationResponse>> singleIsEnabledMessage = activateDigitalAccountV2UseCase.IsEnabledMessageCompanion.IsEnabledMessage(str, bool.booleanValue());
        int i4 = FlutterError + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
        return singleIsEnabledMessage;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtils + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Boolean boolValueOf;
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            boolValueOf = Boolean.valueOf(((ActivationResponse) xPDigitalAccountBody.getResult()).getActivated());
            int i3 = 9 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            boolValueOf = Boolean.valueOf(((ActivationResponse) xPDigitalAccountBody.getResult()).getActivated());
        }
        int i4 = FlutterError + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return boolValueOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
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
        int i3 = ColorUtils + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return bool;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IActivateDigitalAccountV2UseCase
    public final Completable ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Completable completableColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0, p1);
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
        return completableColorUtilsCompanion;
    }

    private static final DigitalAccountActivationAuthType ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountActivationAuthType digitalAccountActivationAuthType = (DigitalAccountActivationAuthType) function1.invoke(obj);
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountActivationAuthType;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IActivateDigitalAccountV2UseCase
    public final Single<DigitalAccountActivationAuthType> IsEnabledMessage() {
        int i = 2 % 2;
        Single<Boolean> singleColorUtils = this.IsEnabledMessage.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV2UseCase$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                ColorUtilsCompanion = i3 % 128;
                Boolean bool = (Boolean) obj;
                if (i3 % 2 != 0) {
                    return ActivateDigitalAccountV2UseCase.ColorUtils(bool);
                }
                ActivateDigitalAccountV2UseCase.ColorUtils(bool);
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.usecase.ActivateDigitalAccountV2UseCase$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountActivationAuthType digitalAccountActivationAuthTypeIsEnabledMessageCompanion = ActivateDigitalAccountV2UseCase.IsEnabledMessageCompanion(function1, obj);
                int i5 = FlutterError + 91;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return digitalAccountActivationAuthTypeIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 45 / 0;
        }
        return map;
    }

    private static final DigitalAccountActivationAuthType IsEnabledMessage(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        if (!bool.booleanValue()) {
            return DigitalAccountActivationAuthType.Otp.INSTANCE;
        }
        int i4 = ColorUtils + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return DigitalAccountActivationAuthType.AntiFraud.INSTANCE;
        }
        int i5 = 65 / 0;
        return DigitalAccountActivationAuthType.AntiFraud.INSTANCE;
    }

    private static final Boolean ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    private static final Boolean WakelockPlusApi(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Boolean boolValueOf = Boolean.valueOf(((BankAccountStatusResponse) xPDigitalAccountBody.getResult()).getHasBankAccount());
        int i4 = ColorUtils + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) FlutterError(-1439578335, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1439578335, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{function1, obj});
        int i4 = ColorUtils + 77;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Boolean WakelockPlusApiCompanion(Function1 function1, Object obj) {
        return (Boolean) FlutterError(-1439578335, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1439578335, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{function1, obj});
    }

    private static final Boolean IsEnabledMessageCompanion(XPDigitalAccountBody xPDigitalAccountBody) {
        return (Boolean) FlutterError(1669685843, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1669685840, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{xPDigitalAccountBody});
    }

    private static final Boolean Messages_gKt(Function1 function1, Object obj) {
        return (Boolean) FlutterError(1945451011, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1945451010, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{function1, obj});
    }

    public static /* synthetic */ DigitalAccountActivationAuthType ColorUtils(Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationAuthType digitalAccountActivationAuthTypeIsEnabledMessage = IsEnabledMessage(bool);
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        int i5 = ColorUtils + 49;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return digitalAccountActivationAuthTypeIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(xPDigitalAccountBody);
        }
        ColorUtilsCompanion(xPDigitalAccountBody);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountActivationAuthType IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationAuthType digitalAccountActivationAuthTypeToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = FlutterError + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountActivationAuthTypeToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtils(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Boolean bool = (Boolean) FlutterError(1669685843, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1669685840, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{xPDigitalAccountBody});
        int i3 = ColorUtils + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 63 / 0;
        }
        return bool;
    }

    public static /* synthetic */ Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessage(function1, obj);
            throw null;
        }
        Boolean boolToggleMessage = ToggleMessage(function1, obj);
        int i3 = ColorUtils + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return boolToggleMessage;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApi;
    }

    public static /* synthetic */ Boolean FlutterError(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolWakelockPlusApi = WakelockPlusApi(xPDigitalAccountBody);
        int i4 = ColorUtils + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return boolWakelockPlusApi;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(ActivateDigitalAccountV2UseCase activateDigitalAccountV2UseCase, String str, Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(activateDigitalAccountV2UseCase, str, bool);
        }
        ColorUtilsCompanion(activateDigitalAccountV2UseCase, str, bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) FlutterError(1945451011, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1945451010, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{function1, obj});
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        return (Boolean) FlutterError(-1435052336, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1435052338, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{function1, obj});
    }
}
