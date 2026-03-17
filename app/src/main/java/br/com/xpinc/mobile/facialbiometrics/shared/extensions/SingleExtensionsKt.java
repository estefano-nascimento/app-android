package br.com.xpinc.mobile.facialbiometrics.shared.extensions;

import br.com.xpinc.mobile.facialbiometrics.configuration.OtpTokenProvider;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "Lio/reactivex/Scheduler;", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;Lio/reactivex/Scheduler;)Lio/reactivex/Single;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SingleExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static final Single<OtpToken> FlutterError(final OtpTokenProvider otpTokenProvider, final Scheduler scheduler) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otpTokenProvider, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Single<OtpToken> singleFlutterError = otpTokenProvider.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.shared.extensions.SingleExtensionsKt$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Scheduler scheduler2 = scheduler;
                if (i4 == 0) {
                    return SingleExtensionsKt.ColorUtilsCompanion(scheduler2, otpTokenProvider, (OtpToken) obj);
                }
                SingleExtensionsKt.ColorUtilsCompanion(scheduler2, otpTokenProvider, (OtpToken) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<OtpToken> singleOnErrorReturnItem = singleFlutterError.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.shared.extensions.SingleExtensionsKt$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = SingleExtensionsKt.ColorUtils(function1, obj);
                int i5 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceColorUtils;
                }
                throw null;
            }
        }).onErrorReturnItem(OtpToken.INSTANCE.getEMPTY());
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturnItem, "");
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
        return singleOnErrorReturnItem;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource ColorUtils(Scheduler scheduler, final OtpTokenProvider otpTokenProvider, OtpToken otpToken) {
        SingleSource singleSourceFlatMap;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(scheduler, "");
            Intrinsics.checkNotNullParameter(otpTokenProvider, "");
            Intrinsics.checkNotNullParameter(otpToken, "");
            otpToken.getExpirationTimeInSeconds();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(otpTokenProvider, "");
        Intrinsics.checkNotNullParameter(otpToken, "");
        if (otpToken.getExpirationTimeInSeconds() > 10) {
            singleSourceFlatMap = Single.just(otpToken);
        } else {
            Single<Long> singleTimer = Single.timer(otpToken.getExpirationTimeInSeconds() + 1, TimeUnit.SECONDS, scheduler);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.shared.extensions.SingleExtensionsKt$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 35;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    SingleSource singleSourceColorUtils = SingleExtensionsKt.ColorUtils(otpTokenProvider, (Long) obj2);
                    int i6 = IsEnabledMessage + 13;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return singleSourceColorUtils;
                }
            };
            singleSourceFlatMap = singleTimer.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.shared.extensions.SingleExtensionsKt$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 111;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    Function1 function12 = function1;
                    if (i5 == 0) {
                        return SingleExtensionsKt.ColorUtilsCompanion(function12, obj2);
                    }
                    SingleExtensionsKt.ColorUtilsCompanion(function12, obj2);
                    throw null;
                }
            });
            int i3 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return singleSourceFlatMap;
    }

    private static final SingleSource ColorUtilsCompanion(OtpTokenProvider otpTokenProvider, Long l) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(otpTokenProvider, "");
        Intrinsics.checkNotNullParameter(l, "");
        Single<OtpToken> singleFlutterError = otpTokenProvider.FlutterError();
        int i4 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSource;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i3 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtils(OtpTokenProvider otpTokenProvider, Long l) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(otpTokenProvider, l);
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(otpTokenProvider, l);
        int i3 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Scheduler scheduler, OtpTokenProvider otpTokenProvider, OtpToken otpToken) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(scheduler, otpTokenProvider, otpToken);
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        return singleSourceColorUtils;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }
}
