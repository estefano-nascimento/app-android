package br.com.xpinc.login.tokenlegacy.visualization.domain;

import br.com.xpinc.credit.servicecore.R;
import br.com.xpinc.login.tokenlegacy.core.library.reactivex.ApplySchedulersKt;
import br.com.xpinc.login.tokenlegacy.core.library.reactivex.SchedulerProvider;
import br.com.xpinc.login.tokenlegacy.visualization.data.model.XpOtpRequestKt;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGeneratorImpl;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpRepository;", "p0", "Lio/reactivex/disposables/CompositeDisposable;", "p1", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "p2", "Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;", "p3", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpRepository;Lio/reactivex/disposables/CompositeDisposable;Lio/reactivex/subjects/PublishSubject;Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;)V", "", "Ljava/util/Date;", "Lio/reactivex/Single;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)Lio/reactivex/Single;", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpRepository;", "ColorUtilsCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/subjects/PublishSubject;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpGeneratorImpl implements OtpGenerator {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private final CompositeDisposable ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PublishSubject<CustomerOtp> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final OtpRepository ColorUtilsCompanion;
    private final SchedulerProvider IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i | i3 | (~i4);
        int i8 = (~((~i) | i3)) | (~(i | i4));
        int i9 = (~(i4 | (~i3))) | i;
        int i10 = i + i3 + i2 + ((-1069702238) * i5) + (1645725337 * i6);
        int i11 = i10 * i10;
        int i12 = ((i * 2084108943) - 1824784384) + (2084108943 * i3) + (i7 * (-929364622)) + (929364622 * i8) + ((-929364622) * i9) + (1154744320 * i2) + ((-1977090048) * i5) + (448004096 * i6) + (1807155200 * i11);
        int i13 = (i * (-999696423)) + 1136243370 + (i3 * (-999696423)) + (i7 * 830) + (i8 * (-830)) + (i9 * 830) + (i2 * (-999695593)) + (i5 * 636963214) + (i6 * (-1077364033)) + (i11 * 980484096);
        int i14 = i12 + (i13 * i13 * 1287192576);
        return i14 != 1 ? i14 != 2 ? FlutterError(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public OtpGeneratorImpl(OtpRepository otpRepository, CompositeDisposable compositeDisposable, PublishSubject<CustomerOtp> publishSubject, SchedulerProvider schedulerProvider) {
        Intrinsics.checkNotNullParameter(otpRepository, "");
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(schedulerProvider, "");
        this.ColorUtilsCompanion = otpRepository;
        this.ColorUtils = compositeDisposable;
        this.IsEnabledMessage = publishSubject;
        this.IsEnabledMessageCompanion = schedulerProvider;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        OtpGeneratorImpl otpGeneratorImpl = (OtpGeneratorImpl) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            otpGeneratorImpl.ColorUtilsCompanion.FlutterError(XpOtpRequestKt.FlutterError(str, str2, null));
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Single<CustomerOtp> singleFlutterError = otpGeneratorImpl.ColorUtilsCompanion.FlutterError(XpOtpRequestKt.FlutterError(str, str2, null));
        int i3 = FlutterError + 77;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return singleFlutterError;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = FlutterError + 47;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(OtpGeneratorImpl otpGeneratorImpl, String str, String str2, Date date) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(otpGeneratorImpl, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            otpGeneratorImpl.IsEnabledMessage(str, str2, date);
            return;
        }
        Intrinsics.checkNotNullParameter(otpGeneratorImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        otpGeneratorImpl.IsEnabledMessage(str, str2, date);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtils(OtpGeneratorImpl otpGeneratorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(otpGeneratorImpl, "");
        otpGeneratorImpl.IsEnabledMessage.onError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(final OtpGeneratorImpl otpGeneratorImpl, final String str, final String str2, final Date date, CustomerOtp customerOtp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otpGeneratorImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        otpGeneratorImpl.IsEnabledMessage.onNext(customerOtp);
        Completable completableCompose = Completable.timer(customerOtp.getExpirationTime(), TimeUnit.SECONDS).compose(ApplySchedulersKt.IsEnabledMessage(otpGeneratorImpl.IsEnabledMessageCompanion));
        Action action = new Action() { // from class: br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGeneratorImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int WakelockPlusApi = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = WakelockPlusApi + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                OtpGeneratorImpl otpGeneratorImpl2 = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    OtpGeneratorImpl.ColorUtils(otpGeneratorImpl2, str, str2, date);
                } else {
                    OtpGeneratorImpl.ColorUtils(otpGeneratorImpl2, str, str2, date);
                    int i5 = 76 / 0;
                }
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGeneratorImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = OtpGeneratorImpl.FlutterError(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = FlutterError + 15;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        };
        otpGeneratorImpl.ColorUtils.ColorUtilsCompanion(completableCompose.subscribe(action, new Consumer() { // from class: br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGeneratorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                OtpGeneratorImpl.ColorUtils(function1, obj);
                int i5 = ColorUtils + 5;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 65;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final Unit IsEnabledMessage(OtpGeneratorImpl otpGeneratorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(otpGeneratorImpl, "");
        otpGeneratorImpl.IsEnabledMessage.onError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 123;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessage(final String p0, final String p1, final Date p2) {
        int i = 2 % 2;
        Single<R> singleCompose = this.ColorUtilsCompanion.FlutterError(XpOtpRequestKt.FlutterError(p0, p1, p2)).compose(ApplySchedulersKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGeneratorImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 31;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = OtpGeneratorImpl.ColorUtils(this.ColorUtilsCompanion, p0, p1, p2, (CustomerOtp) obj);
                int i5 = ColorUtils + 49;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 50 / 0;
                }
                return unitColorUtils;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGeneratorImpl$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    OtpGeneratorImpl.IsEnabledMessageCompanion(new Object[]{function1, obj}, 405647174, R.raw.IsEnabledMessage(), -405647173, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                OtpGeneratorImpl.IsEnabledMessageCompanion(new Object[]{function1, obj}, 405647174, R.raw.IsEnabledMessage(), -405647173, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
                int i4 = FlutterError + 81;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGeneratorImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    OtpGeneratorImpl.IsEnabledMessageCompanion(this.FlutterError, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = OtpGeneratorImpl.IsEnabledMessageCompanion(this.FlutterError, (Throwable) obj);
                int i4 = ColorUtils + 17;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 4 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        this.ColorUtils.ColorUtilsCompanion(singleCompose.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGeneratorImpl$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                OtpGeneratorImpl.FlutterError(function12, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = ToggleMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator
    public final Single<CustomerOtp> ColorUtils(String p0, String p1, Date p2) {
        return (Single) IsEnabledMessageCompanion(new Object[]{this, p0, p1, p2}, -574545392, R.raw.IsEnabledMessage(), 574545394, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(new Object[]{function1, obj}, -228740757, R.raw.IsEnabledMessage(), 228740757, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(OtpGeneratorImpl otpGeneratorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(otpGeneratorImpl, th);
        int i4 = ToggleMessageCompanion + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(new Object[]{function1, obj}, -228740757, R.raw.IsEnabledMessage(), 228740757, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
        } else {
            IsEnabledMessageCompanion(new Object[]{function1, obj}, -228740757, R.raw.IsEnabledMessage(), 228740757, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(OtpGeneratorImpl otpGeneratorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(otpGeneratorImpl, th);
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        int i5 = FlutterError + 35;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 61 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtils(OtpGeneratorImpl otpGeneratorImpl, String str, String str2, Date date, CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(otpGeneratorImpl, str, str2, date, customerOtp);
        int i4 = ToggleMessageCompanion + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtils(OtpGeneratorImpl otpGeneratorImpl, String str, String str2, Date date) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(otpGeneratorImpl, str, str2, date);
        int i4 = ToggleMessageCompanion + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
