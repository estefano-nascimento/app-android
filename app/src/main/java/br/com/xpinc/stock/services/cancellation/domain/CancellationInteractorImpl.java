package br.com.xpinc.stock.services.cancellation.domain;

import br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractor;
import br.com.xpinc.stock.commons.antifraud.domain.AntifraudProduct;
import br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.cancellation.data.CancellationRepository;
import br.com.xpinc.stock.services.cancellation.data.model.CancellationReasonsResponse;
import br.com.xpinc.stock.services.cancellation.domain.model.CancellationReasons;
import br.com.xpinc.stock.services.cancellation.domain.model.CancellationReasonsKt;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u001b\u0010\u0014\u001a\u00020\u00118CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u000f\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/domain/CancellationInteractorImpl;", "Lbr/com/xpinc/stock/services/cancellation/domain/CancellationInteractor;", "Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepository;", "p0", "Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;", "p1", "Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractor;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "<init>", "(Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepository;Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractor;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;", "IsEnabledMessageCompanion", "(I)Lio/reactivex/Single;", "", "", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtilsCompanion", "(IZILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepository;", "ColorUtils", "Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;", "IsEnabledMessage", "Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractor;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "FlutterError", "Lkotlin/Lazy;", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CancellationInteractorImpl implements CancellationInteractor {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final OtpProviderInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CancellationRepository ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfigRepository FlutterError;
    private final AntifraudInteractor IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i2);
        int i9 = ~(i2 | i);
        int i10 = i7 | (~i2);
        int i11 = i9 | (~(i10 | i6));
        int i12 = (~i6) | i10;
        int i13 = i2 + i + i4 + (1134938392 * i5) + ((-1730424158) * i3);
        int i14 = i13 * i13;
        int i15 = (1345404558 * i2) + 1061748736 + ((-382549644) * i) + (1727954202 * i8) + ((-1283506547) * i11) + (1283506547 * i12) + ((-1666056192) * i4) + (1924136960 * i5) + (748945408 * i3) + (912850944 * i14);
        int i16 = (i2 * 1914917686) + 639827133 + (i * 1914918628) + (i8 * (-942)) + (i11 * (-471)) + (i12 * 471) + (i4 * 1914918157) + (i5 * (-1451741640)) + (i3 * (-1338016710)) + (i14 * (-1605042176));
        int i17 = i15 + (i16 * i16 * (-230752256));
        if (i17 == 1) {
            return ColorUtils(objArr);
        }
        if (i17 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i18 = 2 % 2;
        int i19 = ToggleMessage + 9;
        ToggleMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i21 = ToggleMessage + 83;
        ToggleMessageCompanion = i21 % 128;
        int i22 = i21 % 2;
        return singleSource;
    }

    @Inject
    public CancellationInteractorImpl(CancellationRepository cancellationRepository, OtpProviderInteractor otpProviderInteractor, AntifraudInteractor antifraudInteractor, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(cancellationRepository, "");
        Intrinsics.checkNotNullParameter(otpProviderInteractor, "");
        Intrinsics.checkNotNullParameter(antifraudInteractor, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.ColorUtils = cancellationRepository;
        this.IsEnabledMessage = otpProviderInteractor;
        this.IsEnabledMessageCompanion = antifraudInteractor;
        this.FlutterError = remoteConfigRepository;
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 85;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    Boolean.valueOf(CancellationInteractorImpl.ColorUtils(this.IsEnabledMessageCompanion));
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(CancellationInteractorImpl.ColorUtils(this.IsEnabledMessageCompanion));
                int i3 = IsEnabledMessage + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return boolValueOf;
            }
        });
    }

    private final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) this.ColorUtilsCompanion.getValue()).booleanValue();
        int i4 = ToggleMessage + 11;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean IsEnabledMessageCompanion(CancellationInteractorImpl cancellationInteractorImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(cancellationInteractorImpl, "");
            return cancellationInteractorImpl.FlutterError.IsEnabledMessage("stocks_financial_service_antifraud_SDK");
        }
        Intrinsics.checkNotNullParameter(cancellationInteractorImpl, "");
        cancellationInteractorImpl.FlutterError.IsEnabledMessage("stocks_financial_service_antifraud_SDK");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CancellationReasons ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CancellationReasons cancellationReasons = (CancellationReasons) function1.invoke(obj);
        int i4 = ToggleMessage + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return cancellationReasons;
        }
        throw null;
    }

    private static final CancellationReasons IsEnabledMessageCompanion(CancellationReasonsResponse cancellationReasonsResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cancellationReasonsResponse, "");
        CancellationReasons cancellationReasonsIsEnabledMessage = CancellationReasonsKt.IsEnabledMessage(cancellationReasonsResponse);
        int i4 = ToggleMessageCompanion + 69;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
        return cancellationReasonsIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.services.cancellation.domain.CancellationInteractor
    public final Single<CancellationReasons> IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        Single<CancellationReasonsResponse> singleFlutterError = this.ColorUtils.FlutterError(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CancellationReasons cancellationReasonsColorUtilsCompanion = CancellationInteractorImpl.ColorUtilsCompanion((CancellationReasonsResponse) obj);
                int i5 = ColorUtils + 67;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 44 / 0;
                }
                return cancellationReasonsColorUtilsCompanion;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 29;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CancellationReasons cancellationReasonsFlutterError = CancellationInteractorImpl.FlutterError(function1, obj);
                int i5 = ColorUtils + 81;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return cancellationReasonsFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessage + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final SingleSource FlutterError(CancellationInteractorImpl cancellationInteractorImpl, int i, int i2, String str, String str2, String str3) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 49;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        Intrinsics.checkNotNullParameter(cancellationInteractorImpl, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Single singleColorUtilsCompanion = CancellationRepository.DefaultImpls.ColorUtilsCompanion(cancellationInteractorImpl.ColorUtils, i, null, i2, str, str3, str2, 2);
        int i6 = ToggleMessageCompanion + 117;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return singleColorUtilsCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final CancellationInteractorImpl cancellationInteractorImpl = (CancellationInteractorImpl) objArr[0];
        final int iIntValue = ((Number) objArr[1]).intValue();
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        final int iIntValue2 = ((Number) objArr[3]).intValue();
        final String str = (String) objArr[4];
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (!zBooleanValue) {
            Single<Feedback> singleIsEnabledMessage = cancellationInteractorImpl.ColorUtils.IsEnabledMessage(iIntValue, null, iIntValue2, str, null, null);
            int i3 = ToggleMessage + 85;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return singleIsEnabledMessage;
            }
            throw null;
        }
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        if (cancellationInteractorImpl.IsEnabledMessageCompanion()) {
            Single<String> singleIsEnabledMessage2 = cancellationInteractorImpl.IsEnabledMessageCompanion.IsEnabledMessage(string, AntifraudProduct.IsEnabledMessageCompanion.FlutterError());
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationInteractorImpl$$ExternalSyntheticLambda3
                private static int ToggleMessageCompanion = 1;
                private static int WakelockPlusApi;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = WakelockPlusApi + 65;
                    ToggleMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        throw null;
                    }
                    CancellationInteractorImpl cancellationInteractorImpl2 = this.FlutterError;
                    int i6 = iIntValue;
                    int i7 = iIntValue2;
                    return (SingleSource) CancellationInteractorImpl.ColorUtilsCompanion(-182466784, 182466786, Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{cancellationInteractorImpl2, Integer.valueOf(i6), Integer.valueOf(i7), str, string, (String) obj}, Kangaroo.FlutterError(), Kangaroo.FlutterError());
                }
            };
            SingleSource singleSourceFlatMap = singleIsEnabledMessage2.flatMap(new Function() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationInteractorImpl$$ExternalSyntheticLambda4
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 9;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0) {
                        CancellationInteractorImpl.IsEnabledMessage(function1, obj);
                        throw null;
                    }
                    SingleSource singleSourceIsEnabledMessage = CancellationInteractorImpl.IsEnabledMessage(function1, obj);
                    int i6 = FlutterError + 1;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return singleSourceIsEnabledMessage;
                }
            });
            Intrinsics.checkNotNull(singleSourceFlatMap);
            return singleSourceFlatMap;
        }
        Single singleColorUtilsCompanion = OtpProviderInteractor.DefaultImpls.ColorUtilsCompanion(cancellationInteractorImpl.IsEnabledMessage);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ToggleMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ToggleMessage + 71;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    CancellationInteractorImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, iIntValue, iIntValue2, str, (String) obj);
                    throw null;
                }
                SingleSource singleSourceColorUtilsCompanion = CancellationInteractorImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, iIntValue, iIntValue2, str, (String) obj);
                int i6 = ColorUtils + 11;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
                return singleSourceColorUtilsCompanion;
            }
        };
        Single singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xpinc.stock.services.cancellation.domain.CancellationInteractorImpl$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 21;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Function1 function13 = function12;
                if (i6 != 0) {
                    return CancellationInteractorImpl.ColorUtils(function13, obj);
                }
                CancellationInteractorImpl.ColorUtils(function13, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNull(singleFlatMap);
        return singleFlatMap;
    }

    private static final SingleSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ToggleMessage + 105;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return singleSource;
    }

    private static final SingleSource FlutterError(CancellationInteractorImpl cancellationInteractorImpl, int i, int i2, String str, String str2) {
        Single singleColorUtilsCompanion;
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 91;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            Intrinsics.checkNotNullParameter(cancellationInteractorImpl, "");
            Intrinsics.checkNotNullParameter(str2, "");
            singleColorUtilsCompanion = CancellationRepository.DefaultImpls.ColorUtilsCompanion(cancellationInteractorImpl.ColorUtils, i, str2, i2, str, null, null, 39);
        } else {
            Intrinsics.checkNotNullParameter(cancellationInteractorImpl, "");
            Intrinsics.checkNotNullParameter(str2, "");
            singleColorUtilsCompanion = CancellationRepository.DefaultImpls.ColorUtilsCompanion(cancellationInteractorImpl.ColorUtils, i, str2, i2, str, null, null, 48);
        }
        return singleColorUtilsCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CancellationInteractorImpl cancellationInteractorImpl = (CancellationInteractorImpl) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        String str = (String) objArr[3];
        String str2 = (String) objArr[4];
        String str3 = (String) objArr[5];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(cancellationInteractorImpl, iIntValue, iIntValue2, str, str2, str3);
            throw null;
        }
        SingleSource singleSourceFlutterError = FlutterError(cancellationInteractorImpl, iIntValue, iIntValue2, str, str2, str3);
        int i3 = ToggleMessage + 15;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 5 / 0;
        }
        return singleSourceFlutterError;
    }

    @Override // br.com.xpinc.stock.services.cancellation.domain.CancellationInteractor
    public final Single<Feedback> ColorUtilsCompanion(int p0, boolean p1, int p2, String p3) {
        return (Single) ColorUtilsCompanion(665419385, -665419384, Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{this, Integer.valueOf(p0), Boolean.valueOf(p1), Integer.valueOf(p2), p3}, Kangaroo.FlutterError(), Kangaroo.FlutterError());
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (SingleSource) ColorUtilsCompanion(-92873628, 92873628, Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{function1, obj}, Kangaroo.FlutterError(), Kangaroo.FlutterError());
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(CancellationInteractorImpl cancellationInteractorImpl, int i, int i2, String str, String str2, String str3) {
        return (SingleSource) ColorUtilsCompanion(-182466784, 182466786, Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{cancellationInteractorImpl, Integer.valueOf(i), Integer.valueOf(i2), str, str2, str3}, Kangaroo.FlutterError(), Kangaroo.FlutterError());
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = ToggleMessage + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApiCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = Kangaroo.FlutterError();
        SingleSource singleSource = (SingleSource) ColorUtilsCompanion(-92873628, 92873628, Kangaroo.FlutterError(), Kangaroo.FlutterError(), new Object[]{function1, obj}, Kangaroo.FlutterError(), iFlutterError);
        int i4 = ToggleMessage + 75;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ CancellationReasons ColorUtilsCompanion(CancellationReasonsResponse cancellationReasonsResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CancellationReasons cancellationReasonsIsEnabledMessageCompanion = IsEnabledMessageCompanion(cancellationReasonsResponse);
        int i4 = ToggleMessage + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cancellationReasonsIsEnabledMessageCompanion;
    }

    public static /* synthetic */ CancellationReasons FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CancellationReasons cancellationReasonsColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 47;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return cancellationReasonsColorUtilsCompanion;
    }

    public static /* synthetic */ boolean ColorUtils(CancellationInteractorImpl cancellationInteractorImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(cancellationInteractorImpl);
        }
        IsEnabledMessageCompanion(cancellationInteractorImpl);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(CancellationInteractorImpl cancellationInteractorImpl, int i, int i2, String str, String str2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        SingleSource singleSourceFlutterError = FlutterError(cancellationInteractorImpl, i, i2, str, str2);
        int i6 = ToggleMessage + 59;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return singleSourceFlutterError;
    }
}
