package br.com.xp.notificationcenter.domain;

import br.com.xp.notificationcenter.domain.mapper.NotificationCenterMapperKt;
import br.com.xp.notificationcenter.domain.model.BadgeCount;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.notificationcenter.domain.model.ToggleNotification;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import br.com.xp.notificationcenter.repository.INotificationCenterRepository;
import br.com.xp.notificationcenter.repository.IUserRepository;
import io.grpc.internal.DelayedStream;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.reactivestreams.Publisher;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\r\u001a\f\u0012\b\u0012\u0006*\u00020\f0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\f\u0012\b\u0012\u0006*\u00020\f0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\r\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0013*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00130\u00120\u00120\u000b2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0011J)\u0010\r\u001a\f\u0012\b\u0012\u0006*\u00020\f0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0015J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xp/notificationcenter/domain/NotificationCenterInteractor;", "Lbr/com/xp/notificationcenter/domain/INotificationCenterInteractor;", "Lbr/com/xp/notificationcenter/repository/IUserRepository;", "p0", "Lbr/com/xp/notificationcenter/repository/INotificationCenterRepository;", "p1", "<init>", "(Lbr/com/xp/notificationcenter/repository/IUserRepository;Lbr/com/xp/notificationcenter/repository/INotificationCenterRepository;)V", "", "Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "p2", "Lio/reactivex/Flowable;", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "", "IsEnabledMessage", "(Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lkotlin/Pair;", "Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "(Lbr/com/xp/notificationcenter/domain/model/XPAnswers;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "ColorUtilsCompanion", "(Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/CentralVersion;)Lio/reactivex/Flowable;", "Lbr/com/xp/notificationcenter/repository/IUserRepository;", "FlutterError", "Lbr/com/xp/notificationcenter/repository/INotificationCenterRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationCenterInteractor implements INotificationCenterInteractor {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final IUserRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final INotificationCenterRepository IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i5)) | i9;
        int i11 = (~((~i5) | i7 | i3)) | (~(i8 | i));
        int i12 = i + i3 + i2 + (531708263 * i4) + ((-608630064) * i6);
        int i13 = i12 * i12;
        int i14 = (i * (-228234701)) + 730857472 + ((-228234701) * i3) + (i9 * (-1010133554)) + (i10 * (-1010133554)) + ((-1010133554) * i11) + ((-1238368256) * i2) + ((-45088768) * i4) + ((-419430400) * i6) + ((-1471938560) * i13);
        int i15 = ((i * (-1679524527)) - 150938974) + (i3 * (-1679524527)) + (i9 * 282) + (i10 * 282) + (i11 * 282) + (i2 * (-1679524245)) + (i4 * (-166744051)) + (i6 * 2062148848) + (i13 * (-865337344));
        int i16 = i14 + (i15 * i15 * (-1617166336));
        if (i16 == 1) {
            return ColorUtils(objArr);
        }
        if (i16 != 2) {
            Response response = (Response) objArr[0];
            int i17 = 2 % 2;
            int i18 = IsEnabledMessageCompanion + 53;
            ColorUtils = i18 % 128;
            int i19 = i18 % 2;
            Intrinsics.checkNotNullParameter(response, "");
            Integer numValueOf = Integer.valueOf(response.rawResponse.code());
            int i20 = IsEnabledMessageCompanion + 107;
            ColorUtils = i20 % 128;
            int i21 = i20 % 2;
            return numValueOf;
        }
        NotificationCenterInteractor notificationCenterInteractor = (NotificationCenterInteractor) objArr[0];
        CentralVersion centralVersion = (CentralVersion) objArr[1];
        int i22 = 2 % 2;
        Intrinsics.checkNotNullParameter(centralVersion, "");
        Flowable<Response<BadgeCount>> flowableFlutterError = notificationCenterInteractor.IsEnabledMessage.FlutterError(centralVersion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i23 = 2 % 2;
                int i24 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i24 % 128;
                Response response2 = (Response) obj;
                if (i24 % 2 != 0) {
                    return NotificationCenterInteractor.$r8$lambda$FKS4NSfKVxwKBXED9vugTz5qVFE(response2);
                }
                NotificationCenterInteractor.$r8$lambda$FKS4NSfKVxwKBXED9vugTz5qVFE(response2);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Publisher map = flowableFlutterError.map(new Function() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i23 = 2 % 2;
                int i24 = ColorUtilsCompanion + 11;
                ColorUtils = i24 % 128;
                int i25 = i24 % 2;
                Pair pairM229$r8$lambda$KCD_uz9rKs35b9NPNnirAZmu4 = NotificationCenterInteractor.m229$r8$lambda$KCD_uz9rKs35b9NPNnirAZmu4(function1, obj);
                if (i25 == 0) {
                    int i26 = 10 / 0;
                }
                return pairM229$r8$lambda$KCD_uz9rKs35b9NPNnirAZmu4;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i23 = ColorUtils + 59;
        IsEnabledMessageCompanion = i23 % 128;
        int i24 = i23 % 2;
        return map;
    }

    public NotificationCenterInteractor(IUserRepository iUserRepository, INotificationCenterRepository iNotificationCenterRepository) {
        Intrinsics.checkNotNullParameter(iUserRepository, "");
        Intrinsics.checkNotNullParameter(iNotificationCenterRepository, "");
        this.ColorUtilsCompanion = iUserRepository;
        this.IsEnabledMessage = iNotificationCenterRepository;
    }

    private static final Integer IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Integer num = (Integer) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.notificationcenter.domain.INotificationCenterInteractor
    public final Flowable<Integer> ColorUtils(String p0, String p1, CentralVersion p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Flowable<Response<ResponseBody>> flowableColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                ColorUtils = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    NotificationCenterInteractor.m230$r8$lambda$MXbzp5gVcisFtBMKeNlrs2hB2Q(response);
                    throw null;
                }
                Integer numM230$r8$lambda$MXbzp5gVcisFtBMKeNlrs2hB2Q = NotificationCenterInteractor.m230$r8$lambda$MXbzp5gVcisFtBMKeNlrs2hB2Q(response);
                int i4 = ColorUtils + 71;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return numM230$r8$lambda$MXbzp5gVcisFtBMKeNlrs2hB2Q;
            }
        };
        Flowable map = flowableColorUtilsCompanion.map(new Function() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Integer num$r8$lambda$_1LFtTVTyAKDQwFNSyCTtNfkqyo = NotificationCenterInteractor.$r8$lambda$_1LFtTVTyAKDQwFNSyCTtNfkqyo(function1, obj);
                int i5 = ColorUtilsCompanion + 19;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return num$r8$lambda$_1LFtTVTyAKDQwFNSyCTtNfkqyo;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Integer num = (Integer) function1.invoke(obj);
        int i4 = ColorUtils + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    @Override // br.com.xp.notificationcenter.domain.INotificationCenterInteractor
    public final Flowable<Integer> IsEnabledMessage(CentralVersion centralVersion) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(centralVersion, "");
        Flowable<Response<ResponseBody>> flowableIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(new ToggleNotification(true), centralVersion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Integer numM231$r8$lambda$S3P6Mc6sLLvcSPH8gJydpL4jX0 = NotificationCenterInteractor.m231$r8$lambda$S3P6Mc6sLLvcSPH8gJydpL4jX0((Response) obj);
                if (i4 != 0) {
                    int i5 = 63 / 0;
                }
                return numM231$r8$lambda$S3P6Mc6sLLvcSPH8gJydpL4jX0;
            }
        };
        Flowable map = flowableIsEnabledMessage.map(new Function() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Integer num$r8$lambda$vTY_NhbstVN6PNAmtB4gUPY4poM = NotificationCenterInteractor.$r8$lambda$vTY_NhbstVN6PNAmtB4gUPY4poM(function1, obj);
                int i5 = FlutterError + 93;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return num$r8$lambda$vTY_NhbstVN6PNAmtB4gUPY4poM;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Integer IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            Integer.valueOf(response.rawResponse.code());
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        Integer numValueOf = Integer.valueOf(response.rawResponse.code());
        int i3 = IsEnabledMessageCompanion + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return numValueOf;
        }
        obj.hashCode();
        throw null;
    }

    private static final Pair ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i3 = 11 / 0;
        return pair;
    }

    private static final Pair ColorUtils(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            NotificationCenterMapperKt.ColorUtilsCompanion(response);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, BadgeCount> pairColorUtilsCompanion = NotificationCenterMapperKt.ColorUtilsCompanion(response);
        int i3 = ColorUtils + 89;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return pairColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static final Integer IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Integer) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Integer num = (Integer) function1.invoke(obj);
        int i3 = 46 / 0;
        return num;
    }

    @Override // br.com.xp.notificationcenter.domain.INotificationCenterInteractor
    public final Flowable<Integer> ColorUtils(XPAnswers p0, CentralVersion p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<Response<ResponseBody>> flowableFlutterError = this.IsEnabledMessage.FlutterError(p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Integer numM227$r8$lambda$vjn2ZQeckSV3W2NXmpFprslo4 = NotificationCenterInteractor.m227$r8$lambda$vjn2ZQeckSV3W2NXmpFprslo4((Response) obj);
                if (i4 == 0) {
                    int i5 = 4 / 0;
                }
                return numM227$r8$lambda$vjn2ZQeckSV3W2NXmpFprslo4;
            }
        };
        Flowable map = flowableFlutterError.map(new Function() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    NotificationCenterInteractor.m228$r8$lambda$1PNMSsn9aX7mV42zJi2g8TU_Gk(function1, obj);
                    throw null;
                }
                Integer numM228$r8$lambda$1PNMSsn9aX7mV42zJi2g8TU_Gk = NotificationCenterInteractor.m228$r8$lambda$1PNMSsn9aX7mV42zJi2g8TU_Gk(function1, obj);
                int i4 = IsEnabledMessageCompanion + 99;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return numM228$r8$lambda$1PNMSsn9aX7mV42zJi2g8TU_Gk;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Integer IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Integer numValueOf = Integer.valueOf(response.rawResponse.code());
        int i4 = ColorUtils + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    private static final Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    @Override // br.com.xp.notificationcenter.domain.INotificationCenterInteractor
    public final Flowable<Boolean> ColorUtilsCompanion(String p0, CentralVersion p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<Response<Boolean>> flowableColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean bool$r8$lambda$3TengcIuUgySdcm6NYcWNZeiiNI = NotificationCenterInteractor.$r8$lambda$3TengcIuUgySdcm6NYcWNZeiiNI((Response) obj);
                if (i4 == 0) {
                    int i5 = 78 / 0;
                }
                return bool$r8$lambda$3TengcIuUgySdcm6NYcWNZeiiNI;
            }
        };
        Flowable map = flowableColorUtilsCompanion.map(new Function() { // from class: br.com.xp.notificationcenter.domain.NotificationCenterInteractor$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return NotificationCenterInteractor.m232$r8$lambda$p1cvNU2DJiK9uwdmvnRvLMRuk(function12, obj);
                }
                NotificationCenterInteractor.m232$r8$lambda$p1cvNU2DJiK9uwdmvnRvLMRuk(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Boolean FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Boolean bool = (Boolean) response.body;
        boolean z = false;
        if (bool != null) {
            int i4 = ColorUtils + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            boolean zBooleanValue = bool.booleanValue();
            if (i5 == 0) {
                int i6 = 59 / 0;
            }
            z = zBooleanValue;
        }
        return Boolean.valueOf(z);
    }

    @Override // br.com.xp.notificationcenter.domain.INotificationCenterInteractor
    public final Flowable<Pair<Integer, BadgeCount>> ColorUtils(CentralVersion p0) {
        return (Flowable) IsEnabledMessage(-88551359, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 88551361, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{this, p0});
    }

    private static final Integer FlutterError(Function1 function1, Object obj) {
        return (Integer) IsEnabledMessage(2048612127, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -2048612126, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{function1, obj});
    }

    private static final Integer ColorUtilsCompanion(Response response) {
        return (Integer) IsEnabledMessage(1644471453, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1644471453, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{response});
    }

    public static /* synthetic */ Integer $r8$lambda$vTY_NhbstVN6PNAmtB4gUPY4poM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer num = (Integer) IsEnabledMessage(2048612127, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -2048612126, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{function1, obj});
        int i4 = ColorUtils + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    /* JADX INFO: renamed from: $r8$lambda$p1cvNU-2DJi-K9uwdmvnRvLMRuk, reason: not valid java name */
    public static /* synthetic */ Boolean m232$r8$lambda$p1cvNU2DJiK9uwdmvnRvLMRuk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        throw null;
    }

    public static /* synthetic */ Integer $r8$lambda$_1LFtTVTyAKDQwFNSyCTtNfkqyo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtils + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return numIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$S3P6Mc-6sLLvcSPH8gJydpL4jX0, reason: not valid java name */
    public static /* synthetic */ Integer m231$r8$lambda$S3P6Mc6sLLvcSPH8gJydpL4jX0(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return numIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$MXbzp5gVcisFt-BMKeNlrs2hB2Q, reason: not valid java name */
    public static /* synthetic */ Integer m230$r8$lambda$MXbzp5gVcisFtBMKeNlrs2hB2Q(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = (Integer) IsEnabledMessage(1644471453, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1644471453, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{response});
        int i4 = ColorUtils + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    /* JADX INFO: renamed from: $r8$lambda$KC-D_uz9rKs-35b9NPNnirAZmu4, reason: not valid java name */
    public static /* synthetic */ Pair m229$r8$lambda$KCD_uz9rKs35b9NPNnirAZmu4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtils = ColorUtils(function1, obj);
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pairColorUtils;
    }

    public static /* synthetic */ Pair $r8$lambda$FKS4NSfKVxwKBXED9vugTz5qVFE(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtils = ColorUtils(response);
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        int i5 = ColorUtils + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pairColorUtils;
    }

    public static /* synthetic */ Boolean $r8$lambda$3TengcIuUgySdcm6NYcWNZeiiNI(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(response);
            throw null;
        }
        Boolean boolFlutterError = FlutterError(response);
        int i3 = IsEnabledMessageCompanion + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return boolFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$1PNMSsn9aX7mV42zJi2g8TU_-Gk, reason: not valid java name */
    public static /* synthetic */ Integer m228$r8$lambda$1PNMSsn9aX7mV42zJi2g8TU_Gk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(function1, obj);
        }
        IsEnabledMessage(function1, obj);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$-vjn2ZQeckSV-3W2NXmpFprslo4, reason: not valid java name */
    public static /* synthetic */ Integer m227$r8$lambda$vjn2ZQeckSV3W2NXmpFprslo4(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Integer numIsEnabledMessage = IsEnabledMessage(response);
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return numIsEnabledMessage;
    }
}
