package br.com.xpinc.antifraud.controller;

import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.antifraud.OtpProvider;
import br.com.xpinc.antifraud.controller.OTPControllerImpl;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/antifraud/controller/OTPControllerImpl;", "Lbr/com/xpinc/antifraud/controller/OTPController;", "Lbr/com/xpinc/antifraud/OtpProvider;", "p0", "<init>", "(Lbr/com/xpinc/antifraud/OtpProvider;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/Otp;", "FlutterError", "()Lio/reactivex/Single;", "Lkotlin/Function1;", "", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/OtpProvider;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lbr/com/xpinc/antifraud/Otp;", "OtpState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OTPControllerImpl implements OTPController {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final OtpProvider IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Otp FlutterError;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = (~((~i2) | i8)) | i7;
        int i10 = i4 | i8;
        int i11 = (~(i2 | i7 | i8)) | (~(i5 | i4));
        int i12 = i5 + i4 + i3 + (2049387148 * i) + ((-609071723) * i6);
        int i13 = i12 * i12;
        int i14 = ((1483459036 * i5) - 1284505600) + (2005429323 * i4) + (i9 * 1605645861) + (1083675574 * i10) + (1605645861 * i11) + ((-1205862400) * i3) + ((-243269632) * i) + ((-895483904) * i6) + ((-1334837248) * i13);
        int i15 = ((i5 * 335895516) - 1139737737) + (i4 * 335898315) + (i9 * 933) + (i10 * (-1866)) + (i11 * 933) + (i3 * 335896449) + (i * (-616405876)) + (i6 * 126640917) + (i13 * 2020605952);
        int i16 = i14 + (i15 * i15 * (-544210944));
        if (i16 == 1) {
            return FlutterError(objArr);
        }
        if (i16 == 2) {
            return ColorUtils(objArr);
        }
        if (i16 == 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i16 == 4) {
            return ColorUtilsCompanion(objArr);
        }
        if (i16 == 5) {
            return IsEnabledMessage(objArr);
        }
        OTPControllerImpl oTPControllerImpl = (OTPControllerImpl) objArr[0];
        OtpState.ExpiredOtp expiredOtp = (OtpState.ExpiredOtp) objArr[1];
        int i17 = 2 % 2;
        Intrinsics.checkNotNullParameter(oTPControllerImpl, "");
        Intrinsics.checkNotNullParameter(expiredOtp, "");
        Flowable<Otp> flowable = oTPControllerImpl.IsEnabledMessageCompanion.takeOtp().toFlowable();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i18 = 2 % 2;
                int i19 = ColorUtilsCompanion + 77;
                FlutterError = i19 % 128;
                int i20 = i19 % 2;
                OTPControllerImpl.OtpState.ValidOtp validOtp = (OTPControllerImpl.OtpState.ValidOtp) OTPControllerImpl.FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{(Otp) obj}, 202648799, -202648794, x.b.ColorUtilsCompanion());
                int i21 = ColorUtilsCompanion + 59;
                FlutterError = i21 % 128;
                if (i21 % 2 == 0) {
                    return validOtp;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Publisher map = flowable.map(new Function() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i18 = 2 % 2;
                int i19 = FlutterError + 123;
                ColorUtilsCompanion = i19 % 128;
                int i20 = i19 % 2;
                OTPControllerImpl.OtpState.ValidOtp validOtpFlutterError = OTPControllerImpl.FlutterError(function1, obj);
                if (i20 != 0) {
                    int i21 = 70 / 0;
                }
                return validOtpFlutterError;
            }
        });
        int i18 = IsEnabledMessageCompanion + 109;
        ColorUtils = i18 % 128;
        int i19 = i18 % 2;
        return map;
    }

    public OTPControllerImpl(OtpProvider otpProvider) {
        Intrinsics.checkNotNullParameter(otpProvider, "");
        this.IsEnabledMessageCompanion = otpProvider;
    }

    @Override // br.com.xpinc.antifraud.controller.OTPController
    public final Single<Otp> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Single<Otp> singleTakeOtp = this.IsEnabledMessageCompanion.takeOtp();
        int i4 = ColorUtils + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleTakeOtp;
        }
        throw null;
    }

    private static final OtpState ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        OtpState otpState = (OtpState) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return otpState;
    }

    private static final OtpState IsEnabledMessage(OTPControllerImpl oTPControllerImpl, Otp otp) {
        String strColorUtils;
        OtpState.ValidOtp validOtp;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(oTPControllerImpl, "");
        Intrinsics.checkNotNullParameter(otp, "");
        String strColorUtils2 = otp.ColorUtils();
        Otp otp2 = oTPControllerImpl.FlutterError;
        if (otp2 != null) {
            strColorUtils = otp2.ColorUtils();
            int i5 = ColorUtils + 95;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            strColorUtils = null;
        }
        if (Intrinsics.areEqual(strColorUtils2, strColorUtils)) {
            validOtp = new OtpState.ExpiredOtp(otp);
            i = ColorUtils + 85;
            IsEnabledMessageCompanion = i % 128;
        } else {
            validOtp = new OtpState.ValidOtp(otp);
            i = IsEnabledMessageCompanion + 53;
            ColorUtils = i % 128;
        }
        int i7 = i % 2;
        return validOtp;
    }

    private static final Unit ColorUtils(Function1 function1, OtpState.ExpiredOtp expiredOtp) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(expiredOtp.ColorUtils());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(expiredOtp.ColorUtils());
        int i3 = 9 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 92 / 0;
        return null;
    }

    private static final Publisher ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Publisher) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Publisher IsEnabledMessageCompanion(OtpState.ExpiredOtp expiredOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(expiredOtp, "");
            return Flowable.timer(expiredOtp.ColorUtils().ColorUtilsCompanion(), TimeUnit.SECONDS);
        }
        Intrinsics.checkNotNullParameter(expiredOtp, "");
        Flowable.timer(expiredOtp.ColorUtils().ColorUtilsCompanion(), TimeUnit.SECONDS);
        throw null;
    }

    private static final Publisher WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i3 = ColorUtils + 59;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 55 / 0;
        }
        return publisher;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        OtpState.ValidOtp validOtp = (OtpState.ValidOtp) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return validOtp;
    }

    private static final OtpState.ValidOtp IsEnabledMessageCompanion(Otp otp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otp, "");
        OtpState.ValidOtp validOtp = new OtpState.ValidOtp(otp);
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return validOtp;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(OTPControllerImpl oTPControllerImpl, OtpState.ValidOtp validOtp) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(oTPControllerImpl, "");
            oTPControllerImpl.FlutterError = validOtp.IsEnabledMessageCompanion();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(oTPControllerImpl, "");
        oTPControllerImpl.FlutterError = validOtp.IsEnabledMessageCompanion();
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 47;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 43 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final OTPControllerImpl oTPControllerImpl = (OTPControllerImpl) objArr[0];
        final Function1 function1 = (Function1) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Single<Otp> singleTakeOtp = oTPControllerImpl.IsEnabledMessageCompanion.takeOtp();
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                OTPControllerImpl.OtpState otpStateFlutterError = OTPControllerImpl.FlutterError(this.IsEnabledMessageCompanion, (Otp) obj);
                int i5 = ColorUtils + 27;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return otpStateFlutterError;
            }
        };
        Flowable flowable = singleTakeOtp.map(new Function() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                OTPControllerImpl.OtpState otpStateIsEnabledMessageCompanion = OTPControllerImpl.IsEnabledMessageCompanion(function12, obj);
                if (i4 != 0) {
                    int i5 = 71 / 0;
                }
                return otpStateIsEnabledMessageCompanion;
            }
        }).toFlowable();
        Flowable flowableOfType = flowable.ofType(OtpState.ExpiredOtp.class);
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    OTPControllerImpl.IsEnabledMessageCompanion(function1, (OTPControllerImpl.OtpState.ExpiredOtp) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = OTPControllerImpl.IsEnabledMessageCompanion(function1, (OTPControllerImpl.OtpState.ExpiredOtp) obj);
                int i4 = ColorUtils + 123;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Flowable flowableDoOnNext = flowableOfType.doOnNext(new Consumer() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                OTPControllerImpl.ColorUtilsCompanion(function13, obj);
                int i5 = ColorUtils + 107;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherFlutterError = OTPControllerImpl.FlutterError((OTPControllerImpl.OtpState.ExpiredOtp) obj);
                int i5 = IsEnabledMessage + 79;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return publisherFlutterError;
            }
        };
        Flowable flowableDelay = flowableDoOnNext.delay(new Function() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function15 = function14;
                if (i4 != 0) {
                    return OTPControllerImpl.WakelockPlusApiCompanion(function15, obj);
                }
                OTPControllerImpl.WakelockPlusApiCompanion(function15, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableDelay, "");
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda12
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                OTPControllerImpl oTPControllerImpl2 = this.FlutterError;
                OTPControllerImpl.OtpState.ExpiredOtp expiredOtp = (OTPControllerImpl.OtpState.ExpiredOtp) obj;
                if (i4 == 0) {
                    return OTPControllerImpl.FlutterError(oTPControllerImpl2, expiredOtp);
                }
                OTPControllerImpl.FlutterError(oTPControllerImpl2, expiredOtp);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowableOfType2 = Flowable.merge(flowable, flowableDelay.flatMap(new Function() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function16 = function15;
                if (i4 == 0) {
                    return OTPControllerImpl.ColorUtils(function16, obj);
                }
                OTPControllerImpl.ColorUtils(function16, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        })).ofType(OtpState.ValidOtp.class);
        final Function1 function16 = new Function1() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = OTPControllerImpl.IsEnabledMessage(this.FlutterError, (OTPControllerImpl.OtpState.ValidOtp) obj);
                int i5 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single singleFirstOrError = flowableOfType2.doOnNext(new Consumer() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                OTPControllerImpl.FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{function16, obj}, -1912808041, 1912808043, x.b.ColorUtilsCompanion());
                int i5 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).firstOrError();
        final Function1 function17 = new Function1() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Otp otpIsEnabledMessage = OTPControllerImpl.IsEnabledMessage((OTPControllerImpl.OtpState.ValidOtp) obj);
                int i5 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 45 / 0;
                }
                return otpIsEnabledMessage;
            }
        };
        Single map = singleFirstOrError.map(new Function() { // from class: br.com.xpinc.antifraud.controller.OTPControllerImpl$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Otp otpWakelockPlusApi = OTPControllerImpl.WakelockPlusApi(function17, obj);
                int i5 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return otpWakelockPlusApi;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Otp FlutterError(OtpState.ValidOtp validOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(validOtp, "");
        Otp otpIsEnabledMessageCompanion = validOtp.IsEnabledMessageCompanion();
        int i4 = ColorUtils + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return otpIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Otp Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Otp otp = (Otp) function1.invoke(obj);
        int i4 = ColorUtils + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return otp;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/controller/OTPControllerImpl$OtpState;", "", "<init>", "()V", "ExpiredOtp", "ValidOtp", "Lbr/com/xpinc/antifraud/controller/OTPControllerImpl$OtpState$ExpiredOtp;", "Lbr/com/xpinc/antifraud/controller/OTPControllerImpl$OtpState$ValidOtp;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static abstract class OtpState {

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/antifraud/controller/OTPControllerImpl$OtpState$ExpiredOtp;", "Lbr/com/xpinc/antifraud/controller/OTPControllerImpl$OtpState;", "Lbr/com/xpinc/antifraud/Otp;", "p0", "<init>", "(Lbr/com/xpinc/antifraud/Otp;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/antifraud/Otp;", "ColorUtils", "()Lbr/com/xpinc/antifraud/Otp;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ExpiredOtp extends OtpState {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;
            private final Otp IsEnabledMessageCompanion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExpiredOtp(Otp otp) {
                super(null);
                Intrinsics.checkNotNullParameter(otp, "");
                this.IsEnabledMessageCompanion = otp;
            }

            public final String toString() {
                int i = 2 % 2;
                Otp otp = this.IsEnabledMessageCompanion;
                StringBuilder sb = new StringBuilder("ExpiredOtp(IsEnabledMessageCompanion=");
                sb.append(otp);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 1 / 0;
                }
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 61;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    this.IsEnabledMessageCompanion.hashCode();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int iHashCode = this.IsEnabledMessageCompanion.hashCode();
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return iHashCode;
            }

            public final Otp ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Otp otp = this.IsEnabledMessageCompanion;
                int i5 = i2 + 71;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return otp;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof ExpiredOtp)) {
                    int i2 = IsEnabledMessage + 117;
                    ColorUtilsCompanion = i2 % 128;
                    return i2 % 2 != 0;
                }
                if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((ExpiredOtp) p0).IsEnabledMessageCompanion)) {
                    return true;
                }
                int i3 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i3 % 128;
                return i3 % 2 == 0;
            }
        }

        private OtpState() {
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/antifraud/controller/OTPControllerImpl$OtpState$ValidOtp;", "Lbr/com/xpinc/antifraud/controller/OTPControllerImpl$OtpState;", "Lbr/com/xpinc/antifraud/Otp;", "p0", "<init>", "(Lbr/com/xpinc/antifraud/Otp;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/antifraud/Otp;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/antifraud/Otp;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ValidOtp extends OtpState {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final Otp ColorUtils;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ValidOtp(Otp otp) {
                super(null);
                Intrinsics.checkNotNullParameter(otp, "");
                this.ColorUtils = otp;
            }

            public final String toString() {
                int i = 2 % 2;
                Otp otp = this.ColorUtils;
                StringBuilder sb = new StringBuilder("ValidOtp(ColorUtils=");
                sb.append(otp);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 58 / 0;
                }
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = this.ColorUtils.hashCode();
                int i4 = IsEnabledMessageCompanion + 91;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return iHashCode;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final Otp IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return this.ColorUtils;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    int i2 = IsEnabledMessageCompanion + 61;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return true;
                }
                if (!(p0 instanceof ValidOtp)) {
                    int i4 = IsEnabledMessageCompanion + 121;
                    ColorUtilsCompanion = i4 % 128;
                    return i4 % 2 == 0;
                }
                if (!Intrinsics.areEqual(this.ColorUtils, ((ValidOtp) p0).ColorUtils)) {
                    int i5 = IsEnabledMessageCompanion + 35;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 33 / 0;
                    }
                    return false;
                }
                int i7 = ColorUtilsCompanion + 41;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return true;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public /* synthetic */ OtpState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Otp otp = (Otp) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OtpState.ValidOtp validOtpIsEnabledMessageCompanion = IsEnabledMessageCompanion(otp);
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return validOtpIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return null;
    }

    @Override // br.com.xpinc.antifraud.controller.OTPController
    public final Single<Otp> ColorUtilsCompanion(Function1<? super Otp, Unit> p0) {
        return (Single) FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{this, p0}, -1930079497, 1930079501, x.b.ColorUtilsCompanion());
    }

    private static final OtpState.ValidOtp WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        return (OtpState.ValidOtp) FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{function1, obj}, -1504709770, 1504709771, x.b.ColorUtilsCompanion());
    }

    private static final Publisher ColorUtilsCompanion(OTPControllerImpl oTPControllerImpl, OtpState.ExpiredOtp expiredOtp) {
        return (Publisher) FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{oTPControllerImpl, expiredOtp}, -1324416199, 1324416199, x.b.ColorUtilsCompanion());
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{function1, obj}, -533328711, 533328714, x.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ Publisher FlutterError(OtpState.ExpiredOtp expiredOtp) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIsEnabledMessageCompanion = IsEnabledMessageCompanion(expiredOtp);
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publisherIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Publisher WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherArtificialStackFrames = ArtificialStackFrames(function1, obj);
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return publisherArtificialStackFrames;
        }
        throw null;
    }

    public static /* synthetic */ Publisher FlutterError(OTPControllerImpl oTPControllerImpl, OtpState.ExpiredOtp expiredOtp) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisher = (Publisher) FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{oTPControllerImpl, expiredOtp}, -1324416199, 1324416199, x.b.ColorUtilsCompanion());
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    public static /* synthetic */ Otp WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt(function1, obj);
            throw null;
        }
        Otp otpMessages_gKt = Messages_gKt(function1, obj);
        int i3 = ColorUtils + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return otpMessages_gKt;
    }

    public static /* synthetic */ OtpState.ValidOtp ColorUtils(Otp otp) {
        return (OtpState.ValidOtp) FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{otp}, 202648799, -202648794, x.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(OTPControllerImpl oTPControllerImpl, OtpState.ValidOtp validOtp) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(oTPControllerImpl, validOtp);
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Function1 function1, OtpState.ExpiredOtp expiredOtp) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(function1, expiredOtp);
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        int i5 = ColorUtils + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ OtpState.ValidOtp FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (OtpState.ValidOtp) FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{function1, obj}, -1504709770, 1504709771, x.b.ColorUtilsCompanion());
        }
        Object[] objArr = {function1, obj};
        int i3 = 88 / 0;
        return (OtpState.ValidOtp) FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), objArr, -1504709770, 1504709771, x.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ OtpState FlutterError(OTPControllerImpl oTPControllerImpl, Otp otp) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(oTPControllerImpl, otp);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OtpState otpStateIsEnabledMessage = IsEnabledMessage(oTPControllerImpl, otp);
        int i3 = IsEnabledMessageCompanion + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return otpStateIsEnabledMessage;
    }

    public static /* synthetic */ Otp IsEnabledMessage(OtpState.ValidOtp validOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Otp otpFlutterError = FlutterError(validOtp);
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 15 / 0;
        }
        return otpFlutterError;
    }

    public static /* synthetic */ Publisher ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return publisherWakelockPlusApiCodec;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ OtpState IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OtpState otpStateToggleMessage = ToggleMessage(function1, obj);
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return otpStateToggleMessage;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{function1, obj}, -533328711, 533328714, x.b.ColorUtilsCompanion());
            throw null;
        }
        FlutterError(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{function1, obj}, -533328711, 533328714, x.b.ColorUtilsCompanion());
        int i3 = ColorUtils + 13;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
