package br.com.xpinc.mobile.facialbiometrics.configuration.mapper;

import android.content.Intent;
import android.os.Bundle;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UserStatusRequestException;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.UserStatusResponse;
import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\n\u001a\f\u0012\b\u0012\u0006*\u00020\t0\t0\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroid/content/Intent;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "IsEnabledMessage", "(Landroid/content/Intent;)Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserStatusResponse;", "ColorUtilsCompanion", "(Lio/reactivex/Single;)Lio/reactivex/Single;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsResultMapperKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static final FacialBiometricsResult IsEnabledMessage(Intent intent) {
        Object obj;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        Bundle extras = intent.getExtras();
        Object obj2 = null;
        if (extras != null) {
            int i2 = ColorUtilsCompanion + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            obj = extras.get("BUNDLE_FACIAL_BIOMETRICS_RESULT");
        } else {
            obj = null;
        }
        if (!(obj instanceof FacialBiometricsResult)) {
            return null;
        }
        int i4 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return (FacialBiometricsResult) obj;
        }
        obj2.hashCode();
        throw null;
    }

    public static final FacialBiometricsResult FlutterError(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum) {
        FacialBiometricsResult.UserStatus.Active active;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsUserStatusEnum, "");
        switch (WhenMappings.$EnumSwitchMapping$0[facialBiometricsUserStatusEnum.ordinal()]) {
            case 1:
                active = FacialBiometricsResult.UserStatus.Active.INSTANCE;
                break;
            case 2:
                active = FacialBiometricsResult.UserStatus.Pending.INSTANCE;
                break;
            case 3:
                active = FacialBiometricsResult.UserStatus.Disapproved.INSTANCE;
                break;
            case 4:
                active = FacialBiometricsResult.UserStatus.Inactive.INSTANCE;
                break;
            case 5:
                active = FacialBiometricsResult.UserStatus.NotEligible.INSTANCE;
                break;
            case 6:
                active = FacialBiometricsResult.UserStatus.Error.INSTANCE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int i4 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return active;
    }

    public static final Single<UserStatusResponse> ColorUtilsCompanion(Single<Response<UserStatusResponse>> single) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.mapper.FacialBiometricsResultMapperKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws UserStatusRequestException {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                UserStatusResponse userStatusResponseFlutterError = FacialBiometricsResultMapperKt.FlutterError((Response) obj);
                if (i4 == 0) {
                    int i5 = 82 / 0;
                }
                return userStatusResponseFlutterError;
            }
        };
        Single map = single.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.configuration.mapper.FacialBiometricsResultMapperKt$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                UserStatusResponse userStatusResponseIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    userStatusResponseIsEnabledMessage = FacialBiometricsResultMapperKt.IsEnabledMessage(function1, obj);
                    int i4 = 19 / 0;
                } else {
                    userStatusResponseIsEnabledMessage = FacialBiometricsResultMapperKt.IsEnabledMessage(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 43;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return userStatusResponseIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final UserStatusResponse IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        UserStatusResponse userStatusResponse = (UserStatusResponse) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return userStatusResponse;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final UserStatusResponse ColorUtilsCompanion(Response response) throws UserStatusRequestException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (ResponseExtensionsKt.FlutterError(response)) {
            int i2 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            T t = response.body;
            Intrinsics.checkNotNull(t, "");
            return (UserStatusResponse) t;
        }
        int iCode = response.rawResponse.code();
        if (iCode == 403) {
            return new UserStatusResponse(FacialBiometricsUserStatusEnum.NOT_ELIGIBLE);
        }
        if (iCode != 404) {
            throw new UserStatusRequestException(Integer.valueOf(response.rawResponse.code()), String.valueOf(response.errorBody));
        }
        UserStatusResponse userStatusResponse = new UserStatusResponse(FacialBiometricsUserStatusEnum.INACTIVE);
        int i4 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return userStatusResponse;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[FacialBiometricsUserStatusEnum.values().length];
            try {
                iArr[FacialBiometricsUserStatusEnum.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.PENDING.ordinal()] = 2;
                int i = IsEnabledMessage + 33;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 / 2;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.DISAPPROVED.ordinal()] = 3;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.INACTIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.NOT_ELIGIBLE.ordinal()] = 5;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FacialBiometricsUserStatusEnum.ERROR.ordinal()] = 6;
                int i6 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 2 % 3;
                } else {
                    int i8 = 2 % 2;
                }
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i9 = IsEnabledMessage + 73;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ UserStatusResponse IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        UserStatusResponse userStatusResponseIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return userStatusResponseIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ UserStatusResponse FlutterError(Response response) throws UserStatusRequestException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        UserStatusResponse userStatusResponseColorUtilsCompanion = ColorUtilsCompanion(response);
        int i4 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return userStatusResponseColorUtilsCompanion;
    }
}
