package br.com.xpinc.security.antifraud;

import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.OtpProvider;
import br.com.xpinc.credit.servicecore.R;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"br/com/xpinc/security/antifraud/AntifraudProviderImpl$providesAntifraudEnvironment$1", "Lbr/com/xpinc/antifraud/OtpProvider;", "takeOtp", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "retrieveCurrentOtp", "", "retrieveOtp", "expirationTime", "", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudProviderImpl$providesAntifraudEnvironment$1 implements OtpProvider {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ String ColorUtils;
    final /* synthetic */ AntifraudProviderImpl ColorUtilsCompanion;
    final /* synthetic */ AntiFraudOtpLoadType FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~(i6 | i5);
        int i8 = i3 | i7;
        int i9 = (~(i5 | (~i3))) | i6;
        int i10 = i6 + i3 + i + ((-1932811043) * i4) + (1521317780 * i2);
        int i11 = i10 * i10;
        int i12 = ((i6 * (-919556932)) - 154402816) + ((-919556932) * i3) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i) + ((-2098724864) * i4) + ((-1398800384) * i2) + ((-1444151296) * i11);
        int i13 = (i6 * 1794637580) + 2133191799 + (i3 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i * 1794637741) + (i4 * (-1844343719)) + (i2 * (-1188939004)) + (i11 * (-394526720));
        int i14 = i12 + (i13 * i13 * 821297152);
        if (i14 == 1) {
            return FlutterError(objArr);
        }
        if (i14 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i14 == 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        AntifraudProviderImpl$providesAntifraudEnvironment$1 antifraudProviderImpl$providesAntifraudEnvironment$1 = (AntifraudProviderImpl$providesAntifraudEnvironment$1) objArr[0];
        int i15 = 2 % 2;
        Single singleOnErrorReturnItem = OtpGenerator.DefaultImpls.ColorUtils(AntifraudProviderImpl.ColorUtils(antifraudProviderImpl$providesAntifraudEnvironment$1.ColorUtilsCompanion), antifraudProviderImpl$providesAntifraudEnvironment$1.ColorUtils).onErrorReturnItem(new CustomerOtp("", 0L));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$providesAntifraudEnvironment$1$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i16 = 2 % 2;
                int i17 = ColorUtilsCompanion + 25;
                FlutterError = i17 % 128;
                int i18 = i17 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = AntifraudProviderImpl$providesAntifraudEnvironment$1.IsEnabledMessageCompanion((CustomerOtp) obj);
                int i19 = ColorUtilsCompanion + 69;
                FlutterError = i19 % 128;
                if (i19 % 2 == 0) {
                    return singleSourceIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap = singleOnErrorReturnItem.flatMap(new Function() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$providesAntifraudEnvironment$1$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i16 = 2 % 2;
                int i17 = ColorUtils + 75;
                FlutterError = i17 % 128;
                int i18 = i17 % 2;
                Function1 function12 = function1;
                if (i18 == 0) {
                    return AntifraudProviderImpl$providesAntifraudEnvironment$1.IsEnabledMessageCompanion(function12, obj);
                }
                AntifraudProviderImpl$providesAntifraudEnvironment$1.IsEnabledMessageCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i16 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i16 % 128;
        int i17 = i16 % 2;
        return singleFlatMap;
    }

    AntifraudProviderImpl$providesAntifraudEnvironment$1(AntiFraudOtpLoadType antiFraudOtpLoadType, AntifraudProviderImpl antifraudProviderImpl, String str) {
        this.FlutterError = antiFraudOtpLoadType;
        this.ColorUtilsCompanion = antifraudProviderImpl;
        this.ColorUtils = str;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Otp otp = (Otp) function1.invoke(obj);
        int i4 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return otp;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i;
        AntifraudProviderImpl$providesAntifraudEnvironment$1 antifraudProviderImpl$providesAntifraudEnvironment$1 = (AntifraudProviderImpl$providesAntifraudEnvironment$1) objArr[0];
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0 ? (i = WhenMappings.$EnumSwitchMapping$0[antifraudProviderImpl$providesAntifraudEnvironment$1.FlutterError.ordinal()]) == 1 : (i = WhenMappings.$EnumSwitchMapping$0[antifraudProviderImpl$providesAntifraudEnvironment$1.FlutterError.ordinal()]) == 1) {
            Single singleFlutterError = FlutterError(antifraudProviderImpl$providesAntifraudEnvironment$1);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$providesAntifraudEnvironment$1$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 117;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Otp otpIsEnabledMessage = AntifraudProviderImpl$providesAntifraudEnvironment$1.IsEnabledMessage((String) obj);
                    int i7 = ColorUtils + 117;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return otpIsEnabledMessage;
                }
            };
            Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$providesAntifraudEnvironment$1$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 99;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    Function1 function12 = function1;
                    if (i6 == 0) {
                        return AntifraudProviderImpl$providesAntifraudEnvironment$1.ColorUtilsCompanion(function12, obj);
                    }
                    AntifraudProviderImpl$providesAntifraudEnvironment$1.ColorUtilsCompanion(function12, obj);
                    throw null;
                }
            });
            Intrinsics.checkNotNullExpressionValue(map, "");
            int i4 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return map;
        }
        int i6 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0 ? i != 2 : i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Single single = (Single) ColorUtilsCompanion(R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1678300702, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), new Object[]{antifraudProviderImpl$providesAntifraudEnvironment$1}, -1678300702);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$providesAntifraudEnvironment$1$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                int iIsEnabledMessage = R.raw.IsEnabledMessage();
                Otp otp = (Otp) AntifraudProviderImpl$providesAntifraudEnvironment$1.ColorUtilsCompanion(R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1144908227, R.raw.IsEnabledMessage(), iIsEnabledMessage, new Object[]{(String) obj}, -1144908224);
                int i10 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                return otp;
            }
        };
        Single map2 = single.map(new Function() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$providesAntifraudEnvironment$1$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                Otp otpColorUtils = AntifraudProviderImpl$providesAntifraudEnvironment$1.ColorUtils(function12, obj);
                if (i9 == 0) {
                    int i10 = 30 / 0;
                }
                return otpColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        return map2;
    }

    private static final Otp FlutterError(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Otp otp = new Otp(0L, str);
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return otp;
    }

    private static final Otp Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Otp) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Otp otp = (Otp) function1.invoke(obj);
        int i3 = 25 / 0;
        return otp;
    }

    private static final Otp ColorUtils(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Otp otp = new Otp(0L, str);
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return otp;
    }

    private static final SingleSource FlutterError(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customerOtp, "");
        Single singleJust = Single.just(customerOtp.getOtp());
        int i4 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleJust;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static /* synthetic */ Single FlutterError(AntifraudProviderImpl$providesAntifraudEnvironment$1 antifraudProviderImpl$providesAntifraudEnvironment$1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antifraudProviderImpl$providesAntifraudEnvironment$1.ColorUtilsCompanion(0L);
    }

    private Single<String> ColorUtilsCompanion(long j) {
        int i = 2 % 2;
        Single singleDelay = OtpGenerator.DefaultImpls.ColorUtils(AntifraudProviderImpl.ColorUtils(this.ColorUtilsCompanion), this.ColorUtils).onErrorReturnItem(new CustomerOtp("", 30L)).delay(j, TimeUnit.SECONDS);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$providesAntifraudEnvironment$1$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SingleSource singleSourceIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    singleSourceIsEnabledMessage = AntifraudProviderImpl$providesAntifraudEnvironment$1.IsEnabledMessage(this.ColorUtils, (CustomerOtp) obj);
                    int i4 = 2 / 0;
                } else {
                    singleSourceIsEnabledMessage = AntifraudProviderImpl$providesAntifraudEnvironment$1.IsEnabledMessage(this.ColorUtils, (CustomerOtp) obj);
                }
                int i5 = FlutterError + 77;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessage;
            }
        };
        Single<String> singleFlatMap = singleDelay.flatMap(new Function() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$providesAntifraudEnvironment$1$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = AntifraudProviderImpl$providesAntifraudEnvironment$1.FlutterError(function1, obj);
                int i5 = FlutterError + 41;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(AntifraudProviderImpl$providesAntifraudEnvironment$1 antifraudProviderImpl$providesAntifraudEnvironment$1, CustomerOtp customerOtp) {
        Single<String> singleColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(antifraudProviderImpl$providesAntifraudEnvironment$1, "");
            Intrinsics.checkNotNullParameter(customerOtp, "");
            customerOtp.getExpirationTime();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(antifraudProviderImpl$providesAntifraudEnvironment$1, "");
        Intrinsics.checkNotNullParameter(customerOtp, "");
        if (customerOtp.getExpirationTime() == 30) {
            singleColorUtilsCompanion = Single.just(customerOtp.getOtp());
            Intrinsics.checkNotNull(singleColorUtilsCompanion);
            int i3 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            singleColorUtilsCompanion = antifraudProviderImpl$providesAntifraudEnvironment$1.ColorUtilsCompanion(customerOtp.getExpirationTime());
        }
        Single<String> single = singleColorUtilsCompanion;
        int i5 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return single;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Otp otpColorUtils = ColorUtils(str);
        int i4 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return otpColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.antifraud.OtpProvider
    public final Single<Otp> takeOtp() {
        Object[] objArr = {this};
        return (Single) ColorUtilsCompanion(R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1435505881, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), objArr, 1435505883);
    }

    private Single<String> ColorUtils() {
        Object[] objArr = {this};
        return (Single) ColorUtilsCompanion(R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1678300702, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), objArr, -1678300702);
    }

    private static final Otp ToggleMessage(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (Otp) ColorUtilsCompanion(R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1321912481, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), objArr, 1321912482);
    }

    public static /* synthetic */ Otp ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(function1, obj);
        }
        Messages_gKt(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Otp IsEnabledMessageCompanion(String str) {
        Object[] objArr = {str};
        return (Otp) ColorUtilsCompanion(R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1144908227, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), objArr, -1144908224);
    }

    public static /* synthetic */ Otp IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Otp otpFlutterError = FlutterError(str);
        int i4 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return otpFlutterError;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(AntifraudProviderImpl$providesAntifraudEnvironment$1 antifraudProviderImpl$providesAntifraudEnvironment$1, CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(antifraudProviderImpl$providesAntifraudEnvironment$1, customerOtp);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(antifraudProviderImpl$providesAntifraudEnvironment$1, customerOtp);
        int i3 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(customerOtp);
        int i4 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[AntiFraudOtpLoadType.values().length];
            try {
                iArr[AntiFraudOtpLoadType.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AntiFraudOtpLoadType.IsEnabledMessageCompanion.ordinal()] = 2;
                int i = ColorUtilsCompanion + 9;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceWakelockPlusApi;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Otp ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = R.raw.IsEnabledMessage();
            throw null;
        }
        int iIsEnabledMessage2 = R.raw.IsEnabledMessage();
        Otp otp = (Otp) ColorUtilsCompanion(R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1321912481, R.raw.IsEnabledMessage(), iIsEnabledMessage2, new Object[]{function1, obj}, 1321912482);
        int i3 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return otp;
        }
        throw null;
    }
}
