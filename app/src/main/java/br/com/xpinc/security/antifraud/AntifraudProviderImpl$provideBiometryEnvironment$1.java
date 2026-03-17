package br.com.xpinc.security.antifraud;

import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.OtpProvider;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"br/com/xpinc/security/antifraud/AntifraudProviderImpl$provideBiometryEnvironment$1", "Lbr/com/xpinc/antifraud/OtpProvider;", "takeOtp", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "retrieveOtp", "", "expirationTime", "", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudProviderImpl$provideBiometryEnvironment$1 implements OtpProvider {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ AntifraudProviderImpl ColorUtils;
    final /* synthetic */ String FlutterError;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = i7 | i2;
        int i9 = ~i8;
        int i10 = ~i3;
        int i11 = i9 | (~(i10 | i2));
        int i12 = i8 | i10;
        int i13 = (~(i3 | i2)) | (~(i7 | (~i2)));
        int i14 = i2 + i6 + i + ((-1311665080) * i5) + (1761575915 * i4);
        int i15 = i14 * i14;
        int i16 = ((-2073022045) * i2) + 412680192 + (1917570655 * i6) + (i11 * (-1995296350)) + (1995296350 * i12) + ((-1995296350) * i13) + ((-77725696) * i) + (175112192 * i5) + ((-649461760) * i4) + (1783169024 * i15);
        int i17 = ((i2 * 1226044109) - 1701849991) + (i6 * 1226043089) + (i11 * 510) + (i12 * AppToAppConstants.ERROR_AUTHENTICATION_CLOSED) + (i13 * 510) + (i * 1226043599) + (i5 * (-858626504)) + (i4 * 1069087493) + (i15 * 1627848704);
        if (i16 + (i17 * i17 * 739704832) != 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        AntifraudProviderImpl$provideBiometryEnvironment$1 antifraudProviderImpl$provideBiometryEnvironment$1 = (AntifraudProviderImpl$provideBiometryEnvironment$1) objArr[0];
        int i18 = 2 % 2;
        int i19 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i19 % 128;
        return antifraudProviderImpl$provideBiometryEnvironment$1.FlutterError(i19 % 2 != 0 ? 1L : 0L);
    }

    AntifraudProviderImpl$provideBiometryEnvironment$1(AntifraudProviderImpl antifraudProviderImpl, String str) {
        this.ColorUtils = antifraudProviderImpl;
        this.FlutterError = str;
    }

    private static final Otp IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Otp) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Otp otp = new Otp(0L, str);
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return otp;
    }

    @Override // br.com.xpinc.antifraud.OtpProvider
    public final Single<Otp> takeOtp() {
        int i = 2 % 2;
        Single single = (Single) FlutterError(new Object[]{this}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2036273822, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -2036273821);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$provideBiometryEnvironment$1$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Otp otpFlutterError = AntifraudProviderImpl$provideBiometryEnvironment$1.FlutterError((String) obj);
                int i5 = IsEnabledMessage + 13;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return otpFlutterError;
                }
                throw null;
            }
        };
        Single<Otp> map = single.map(new Function() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$provideBiometryEnvironment$1$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otpColorUtils = AntifraudProviderImpl$provideBiometryEnvironment$1.ColorUtils(function1, obj);
                int i5 = FlutterError + 99;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return otpColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        SingleSource singleSource;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 50 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private Single<String> FlutterError(long j) {
        int i = 2 % 2;
        Single singleDelay = OtpGenerator.DefaultImpls.ColorUtils(AntifraudProviderImpl.ColorUtils(this.ColorUtils), this.FlutterError).onErrorReturnItem(new CustomerOtp("", 30L)).delay(j, TimeUnit.SECONDS);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$provideBiometryEnvironment$1$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = AntifraudProviderImpl$provideBiometryEnvironment$1.IsEnabledMessageCompanion(this.FlutterError, (CustomerOtp) obj);
                int i5 = IsEnabledMessage + 11;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        };
        Single<String> singleFlatMap = singleDelay.flatMap(new Function() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$provideBiometryEnvironment$1$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = AntifraudProviderImpl$provideBiometryEnvironment$1.IsEnabledMessageCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 71;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 68 / 0;
        }
        return singleFlatMap;
    }

    private static final SingleSource ColorUtilsCompanion(AntifraudProviderImpl$provideBiometryEnvironment$1 antifraudProviderImpl$provideBiometryEnvironment$1, CustomerOtp customerOtp) {
        Single<String> singleFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudProviderImpl$provideBiometryEnvironment$1, "");
        Intrinsics.checkNotNullParameter(customerOtp, "");
        if (customerOtp.getExpirationTime() == 30) {
            singleFlutterError = Single.just(customerOtp.getOtp());
            Intrinsics.checkNotNull(singleFlutterError);
            int i4 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            singleFlutterError = antifraudProviderImpl$provideBiometryEnvironment$1.FlutterError(customerOtp.getExpirationTime());
        }
        return singleFlutterError;
    }

    private static final Otp IsEnabledMessageCompanion(String str) {
        return (Otp) FlutterError(new Object[]{str}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 279070787, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -279070787);
    }

    private static /* synthetic */ Single IsEnabledMessageCompanion(AntifraudProviderImpl$provideBiometryEnvironment$1 antifraudProviderImpl$provideBiometryEnvironment$1) {
        return (Single) FlutterError(new Object[]{antifraudProviderImpl$provideBiometryEnvironment$1}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2036273822, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -2036273821);
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(AntifraudProviderImpl$provideBiometryEnvironment$1 antifraudProviderImpl$provideBiometryEnvironment$1, CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(antifraudProviderImpl$provideBiometryEnvironment$1, customerOtp);
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ Otp ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Otp otpIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return otpIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Otp FlutterError(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = str;
            int iColorUtils = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
            obj.hashCode();
            throw null;
        }
        objArr[0] = str;
        int iColorUtils2 = NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils();
        Otp otp = (Otp) FlutterError(objArr, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 279070787, iColorUtils2, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -279070787);
        int i3 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return otp;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        throw null;
    }
}
