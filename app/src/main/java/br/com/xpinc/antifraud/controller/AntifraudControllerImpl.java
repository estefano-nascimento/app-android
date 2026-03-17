package br.com.xpinc.antifraud.controller;

import br.com.xp.repository.BuildConfig;
import br.com.xpinc.antifraud.AntifraudProductActionResult;
import br.com.xpinc.antifraud.AntifraudResult;
import br.com.xpinc.antifraud.AntifraudStatusResult;
import br.com.xpinc.antifraud.CanEnrollMfaFailStatus;
import br.com.xpinc.antifraud.CanEnrollMfaResult;
import br.com.xpinc.antifraud.CanEnrollMfaResultStatus;
import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.antifraud.PreTransactionAntifraudResult;
import br.com.xpinc.antifraud.PreTransactionStatus;
import br.com.xpinc.antifraud.UserMfaStatus;
import br.com.xpinc.antifraud.controller.model.AntifraudAnalysisInputData;
import br.com.xpinc.antifraud.controller.model.AntifraudCanEnrollMfaInputData;
import br.com.xpinc.antifraud.controller.model.AntifraudCanEnrollMfaInputDataKt;
import br.com.xpinc.antifraud.controller.model.AntifraudMFAEnrollmentInputData;
import br.com.xpinc.antifraud.controller.model.GetMfaEnrollmentStatusInputData;
import br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse;
import br.com.xpinc.antifraud.domain.models.AntifraudMFAEnrollmentResponse;
import br.com.xpinc.antifraud.domain.models.AntifraudPreTransactionAnalysisResponse;
import br.com.xpinc.antifraud.domain.models.AntifraudProductAction;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0011J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\b\u0012\u0004\u0012\u00020\u00120\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007*\b\u0012\u0004\u0012\u00020\u00150\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0014J\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007*\b\u0012\u0004\u0012\u00020\u00160\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0014R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/controller/AntifraudControllerImpl;", "Lbr/com/xpinc/antifraud/controller/AntifraudController;", "Lbr/com/xpinc/antifraud/controller/AntifraudUseCaseFactory;", "p0", "<init>", "(Lbr/com/xpinc/antifraud/controller/AntifraudUseCaseFactory;)V", "Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/AntifraudResult;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;)Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudMFAEnrollmentInputData;", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "FlutterError", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudMFAEnrollmentInputData;)Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudCanEnrollMfaInputData;", "Lbr/com/xpinc/antifraud/CanEnrollMfaResult;", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudCanEnrollMfaInputData;)Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudAnalysisResponse;", "ColorUtils", "(Lio/reactivex/Single;)Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudMFAEnrollmentResponse;", "Lbr/com/xpinc/antifraud/UserMfaStatus;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/antifraud/controller/AntifraudUseCaseFactory;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudControllerImpl implements AntifraudController {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AntifraudUseCaseFactory IsEnabledMessageCompanion;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~(i3 | i);
        int i11 = i9 | i10;
        int i12 = i9 | (~(i2 | i)) | i10;
        int i13 = (~(i | i2 | i3)) | (~(i8 | (~i3)));
        int i14 = i2 + i3 + i5 + ((-2005657349) * i6) + (1476006321 * i4);
        int i15 = i14 * i14;
        int i16 = ((583353605 * i2) - 1319501824) + (407026429 * i3) + ((-176327176) * i11) + (i12 * (-2059320060)) + ((-2059320060) * i13) + ((-1652293632) * i5) + ((-798228480) * i6) + ((-1404829696) * i4) + ((-1043726336) * i15);
        int i17 = (i2 * 961754349) + 784684277 + (i3 * 961754277) + (i11 * (-72)) + (i12 * 36) + (i13 * 36) + (i5 * 961754313) + (i6 * (-1264871149)) + (i4 * 72538105) + (i15 * 798621696);
        int i18 = i16 + (i17 * i17 * (-1437204480));
        if (i18 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i18 != 2) {
            return i18 != 3 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
        }
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse = (AntifraudPreTransactionAnalysisResponse) objArr[0];
        int i19 = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudPreTransactionAnalysisResponse, "");
        PreTransactionStatus.Companion companion = PreTransactionStatus.INSTANCE;
        PreTransactionAntifraudResult preTransactionAntifraudResult = new PreTransactionAntifraudResult(PreTransactionStatus.Companion.ColorUtils(antifraudPreTransactionAnalysisResponse.getStatus()));
        int i20 = FlutterError + 41;
        IsEnabledMessage = i20 % 128;
        int i21 = i20 % 2;
        return preTransactionAntifraudResult;
    }

    public AntifraudControllerImpl(AntifraudUseCaseFactory antifraudUseCaseFactory) {
        Intrinsics.checkNotNullParameter(antifraudUseCaseFactory, "");
        this.IsEnabledMessageCompanion = antifraudUseCaseFactory;
    }

    @Override // br.com.xpinc.antifraud.controller.AntifraudController
    public final Single<AntifraudResult> IsEnabledMessageCompanion(AntifraudAnalysisInputData p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AntifraudResult> singleColorUtils = ColorUtils((Single) this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0).IsEnabledMessageCompanion(p0));
        int i4 = IsEnabledMessage + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return singleColorUtils;
    }

    @Override // br.com.xpinc.antifraud.controller.AntifraudController
    public final Single<MFAEnrollmentResult> FlutterError(AntifraudMFAEnrollmentInputData p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<MFAEnrollmentResult> singleFlutterError = FlutterError((Single<AntifraudMFAEnrollmentResponse>) this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0).IsEnabledMessageCompanion(p0));
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return singleFlutterError;
    }

    @Override // br.com.xpinc.antifraud.controller.AntifraudController
    public final Single<CanEnrollMfaResult> FlutterError(AntifraudCanEnrollMfaInputData p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputDataIsEnabledMessage = AntifraudCanEnrollMfaInputDataKt.IsEnabledMessage(p0);
        Single<CanEnrollMfaResult> singleIsEnabledMessage = IsEnabledMessage((Single<UserMfaStatus>) this.IsEnabledMessageCompanion.ColorUtilsCompanion(getMfaEnrollmentStatusInputDataIsEnabledMessage).IsEnabledMessageCompanion(getMfaEnrollmentStatusInputDataIsEnabledMessage));
        int i4 = IsEnabledMessage + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static Single<AntifraudResult> ColorUtils(Single<AntifraudAnalysisResponse> single) {
        int i = 2 % 2;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.controller.AntifraudControllerImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AntifraudResult antifraudResultColorUtilsCompanion = AntifraudControllerImpl.ColorUtilsCompanion((AntifraudAnalysisResponse) obj);
                int i5 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return antifraudResultColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = single.map(new Function() { // from class: br.com.xpinc.antifraud.controller.AntifraudControllerImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 31;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AntifraudResult antifraudResultColorUtils = AntifraudControllerImpl.ColorUtils(function1, obj);
                int i5 = ColorUtils + 97;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 23 / 0;
                }
                return antifraudResultColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AntifraudResult antifraudResult = (AntifraudResult) function1.invoke(obj);
        int i4 = IsEnabledMessage + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return antifraudResult;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AntifraudAnalysisResponse antifraudAnalysisResponse = (AntifraudAnalysisResponse) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisResponse, "");
        String antifraudId = antifraudAnalysisResponse.getAntifraudId();
        AntifraudStatusResult antifraudStatusResultValueOf = AntifraudStatusResult.valueOf(antifraudAnalysisResponse.getStatus().name());
        String customerMessage = antifraudAnalysisResponse.getCustomerMessage();
        AntifraudProductActionResult.Companion companion = AntifraudProductActionResult.INSTANCE;
        AntifraudProductAction productAction = antifraudAnalysisResponse.getProductAction();
        Integer numValueOf = null;
        if (productAction != null) {
            int i4 = IsEnabledMessage + 101;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                Integer.valueOf(productAction.getValue());
                throw null;
            }
            numValueOf = Integer.valueOf(productAction.getValue());
        }
        return new AntifraudResult(antifraudId, antifraudStatusResultValueOf, null, customerMessage, AntifraudProductActionResult.Companion.FlutterError(numValueOf), antifraudAnalysisResponse.getStamp(), antifraudAnalysisResponse.getAction(), 4, null);
    }

    private static final PreTransactionAntifraudResult WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        PreTransactionAntifraudResult preTransactionAntifraudResult = (PreTransactionAntifraudResult) function1.invoke(obj);
        int i4 = FlutterError + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return preTransactionAntifraudResult;
    }

    private static Single<MFAEnrollmentResult> FlutterError(Single<AntifraudMFAEnrollmentResponse> single) {
        int i = 2 % 2;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.controller.AntifraudControllerImpl$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                FlutterError = i3 % 128;
                AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponse = (AntifraudMFAEnrollmentResponse) obj;
                if (i3 % 2 != 0) {
                    AntifraudControllerImpl.IsEnabledMessage(antifraudMFAEnrollmentResponse);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                MFAEnrollmentResult mFAEnrollmentResultIsEnabledMessage = AntifraudControllerImpl.IsEnabledMessage(antifraudMFAEnrollmentResponse);
                int i4 = IsEnabledMessage + 33;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 24 / 0;
                }
                return mFAEnrollmentResultIsEnabledMessage;
            }
        };
        Single map = single.map(new Function() { // from class: br.com.xpinc.antifraud.controller.AntifraudControllerImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return AntifraudControllerImpl.ColorUtilsCompanion(function12, obj);
                }
                AntifraudControllerImpl.ColorUtilsCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MFAEnrollmentResult ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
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
        MFAEnrollmentResult mFAEnrollmentResult = (MFAEnrollmentResult) function1.invoke(obj);
        int i3 = IsEnabledMessage + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return mFAEnrollmentResult;
    }

    private static final MFAEnrollmentResult FlutterError(AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudMFAEnrollmentResponse, "");
        MFAEnrollmentResult mFAEnrollmentResult = new MFAEnrollmentResult(antifraudMFAEnrollmentResponse.getMfaEnrollmentResponse());
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return mFAEnrollmentResult;
    }

    private static Single<CanEnrollMfaResult> IsEnabledMessage(Single<UserMfaStatus> single) {
        int i = 2 % 2;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.controller.AntifraudControllerImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CanEnrollMfaResult canEnrollMfaResultIsEnabledMessage = AntifraudControllerImpl.IsEnabledMessage((UserMfaStatus) obj);
                if (i4 == 0) {
                    int i5 = 60 / 0;
                }
                return canEnrollMfaResultIsEnabledMessage;
            }
        };
        Single map = single.map(new Function() { // from class: br.com.xpinc.antifraud.controller.AntifraudControllerImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return AntifraudControllerImpl.IsEnabledMessage(function12, obj);
                }
                AntifraudControllerImpl.IsEnabledMessage(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final CanEnrollMfaResult Messages_gKt(Function1 function1, Object obj) {
        CanEnrollMfaResult canEnrollMfaResult;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            canEnrollMfaResult = (CanEnrollMfaResult) function1.invoke(obj);
            int i3 = 10 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            canEnrollMfaResult = (CanEnrollMfaResult) function1.invoke(obj);
        }
        int i4 = FlutterError + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return canEnrollMfaResult;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        UserMfaStatus userMfaStatus = (UserMfaStatus) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(userMfaStatus, "");
        if (Intrinsics.areEqual(userMfaStatus, UserMfaStatus.ACTIVE.INSTANCE)) {
            return new CanEnrollMfaResult(new CanEnrollMfaResultStatus.FAILED(CanEnrollMfaFailStatus.FlutterError));
        }
        if (Intrinsics.areEqual(userMfaStatus, UserMfaStatus.GENERIC_ERROR.INSTANCE)) {
            return new CanEnrollMfaResult(new CanEnrollMfaResultStatus.FAILED(CanEnrollMfaFailStatus.ColorUtilsCompanion));
        }
        if (Intrinsics.areEqual(userMfaStatus, UserMfaStatus.INACTIVE.INSTANCE)) {
            return new CanEnrollMfaResult(CanEnrollMfaResultStatus.SUCCESS.INSTANCE);
        }
        if (Intrinsics.areEqual(userMfaStatus, UserMfaStatus.NOT_ELIGIBLE.INSTANCE)) {
            return new CanEnrollMfaResult(new CanEnrollMfaResultStatus.FAILED(CanEnrollMfaFailStatus.ColorUtils));
        }
        if (Intrinsics.areEqual(userMfaStatus, UserMfaStatus.PENDING.INSTANCE)) {
            return new CanEnrollMfaResult(new CanEnrollMfaResultStatus.FAILED(CanEnrollMfaFailStatus.IsEnabledMessage));
        }
        if (Intrinsics.areEqual(userMfaStatus, UserMfaStatus.DENIED.INSTANCE)) {
            return new CanEnrollMfaResult(new CanEnrollMfaResultStatus.FAILED(CanEnrollMfaFailStatus.ColorUtils));
        }
        if (!Intrinsics.areEqual(userMfaStatus, UserMfaStatus.DISAPPROVED.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        CanEnrollMfaResult canEnrollMfaResult = new CanEnrollMfaResult(new CanEnrollMfaResultStatus.FAILED(CanEnrollMfaFailStatus.IsEnabledMessageCompanion));
        int i4 = FlutterError + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return canEnrollMfaResult;
    }

    private static final PreTransactionAntifraudResult FlutterError(AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse) {
        return (PreTransactionAntifraudResult) FlutterError(BuildConfig.ColorUtilsCompanion(), new Object[]{antifraudPreTransactionAnalysisResponse}, 515005254, -515005252, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private static final CanEnrollMfaResult ColorUtilsCompanion(UserMfaStatus userMfaStatus) {
        return (CanEnrollMfaResult) FlutterError(BuildConfig.ColorUtilsCompanion(), new Object[]{userMfaStatus}, -337148577, 337148578, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private static final AntifraudResult IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (AntifraudResult) FlutterError(BuildConfig.ColorUtilsCompanion(), new Object[]{function1, obj}, -1132041624, 1132041624, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private static final AntifraudResult IsEnabledMessageCompanion(AntifraudAnalysisResponse antifraudAnalysisResponse) {
        return (AntifraudResult) FlutterError(BuildConfig.ColorUtilsCompanion(), new Object[]{antifraudAnalysisResponse}, -2085117022, 2085117025, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ CanEnrollMfaResult IsEnabledMessage(UserMfaStatus userMfaStatus) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CanEnrollMfaResult canEnrollMfaResult = (CanEnrollMfaResult) FlutterError(BuildConfig.ColorUtilsCompanion(), new Object[]{userMfaStatus}, -337148577, 337148578, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        int i4 = IsEnabledMessage + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return canEnrollMfaResult;
        }
        throw null;
    }

    public static /* synthetic */ MFAEnrollmentResult IsEnabledMessage(AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MFAEnrollmentResult mFAEnrollmentResultFlutterError = FlutterError(antifraudMFAEnrollmentResponse);
        int i4 = IsEnabledMessage + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return mFAEnrollmentResultFlutterError;
    }

    public static /* synthetic */ MFAEnrollmentResult ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MFAEnrollmentResult mFAEnrollmentResultToggleMessage = ToggleMessage(function1, obj);
        int i4 = FlutterError + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return mFAEnrollmentResultToggleMessage;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ AntifraudResult ColorUtilsCompanion(AntifraudAnalysisResponse antifraudAnalysisResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (AntifraudResult) FlutterError(BuildConfig.ColorUtilsCompanion(), new Object[]{antifraudAnalysisResponse}, -2085117022, 2085117025, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        }
        throw null;
    }

    public static /* synthetic */ CanEnrollMfaResult IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CanEnrollMfaResult canEnrollMfaResultMessages_gKt = Messages_gKt(function1, obj);
        int i4 = FlutterError + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return canEnrollMfaResultMessages_gKt;
    }

    public static /* synthetic */ PreTransactionAntifraudResult IsEnabledMessageCompanion(AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (PreTransactionAntifraudResult) FlutterError(BuildConfig.ColorUtilsCompanion(), new Object[]{antifraudPreTransactionAnalysisResponse}, 515005254, -515005252, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PreTransactionAntifraudResult FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            WakelockPlusApi(function1, obj);
            obj2.hashCode();
            throw null;
        }
        PreTransactionAntifraudResult preTransactionAntifraudResultWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i3 = FlutterError + 89;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return preTransactionAntifraudResultWakelockPlusApi;
        }
        throw null;
    }

    public static /* synthetic */ AntifraudResult ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AntifraudResult antifraudResult = (AntifraudResult) FlutterError(BuildConfig.ColorUtilsCompanion(), new Object[]{function1, obj}, -1132041624, 1132041624, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudResult;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
