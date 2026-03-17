package br.com.xpinc.mobile.facialbiometrics.network.datasource;

import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.network.service.UserActivityService;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSourceImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;", "Lbr/com/xpinc/mobile/facialbiometrics/network/service/UserActivityService;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/network/service/UserActivityService;)V", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Completable;", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/network/service/UserActivityService;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostUserActivityRemoteDataSourceImpl implements PostUserActivityRemoteDataSource {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final UserActivityService ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~(i4 | i5);
        int i11 = i9 | i10;
        int i12 = ~i4;
        int i13 = i9 | (~(i12 | i3)) | i10;
        int i14 = (~(i5 | i4 | i3)) | (~(i7 | i12 | i8));
        int i15 = i4 + i3 + i6 + (1322235619 * i2) + (440487356 * i);
        int i16 = i15 * i15;
        int i17 = (((-1102165783) * i4) - 2100690944) + ((-281430247) * i3) + ((-820735536) * i11) + (i13 * 410367768) + (410367768 * i14) + ((-691798016) * i6) + ((-942931968) * i2) + ((-1410334720) * i) + (1251606528 * i16);
        int i18 = (i4 * 157034417) + 1376579869 + (i3 * 157036385) + (i11 * (-1968)) + (i13 * 984) + (i14 * 984) + (i6 * 157035401) + (i2 * (-982187909)) + (i * (-1869533796)) + (i16 * (-899022848));
        return i17 + ((i18 * i18) * (-511311872)) != 1 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public PostUserActivityRemoteDataSourceImpl(UserActivityService userActivityService) {
        Intrinsics.checkNotNullParameter(userActivityService, "");
        this.ColorUtils = userActivityService;
    }

    private static final CompletableSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return completableSource;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PostUserActivityRemoteDataSourceImpl postUserActivityRemoteDataSourceImpl = (PostUserActivityRemoteDataSourceImpl) objArr[0];
        final UserActivity userActivity = (UserActivity) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(userActivity, "");
        Single<Response<Void>> singleColorUtilsCompanion = postUserActivityRemoteDataSourceImpl.ColorUtils.ColorUtilsCompanion(userActivity);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSourceImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceFlutterError = PostUserActivityRemoteDataSourceImpl.FlutterError(userActivity, (Response) obj);
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return completableSourceFlutterError;
                }
                throw null;
            }
        };
        Completable completableFlatMapCompletable = singleColorUtilsCompanion.flatMapCompletable(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSourceImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceIsEnabledMessageCompanion = PostUserActivityRemoteDataSourceImpl.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 19;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return completableFlatMapCompletable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CompletableSource ColorUtils(UserActivity userActivity, Response response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(userActivity, "");
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        if (iCode == 200) {
            int i2 = ColorUtilsCompanion + 91;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return Completable.complete();
            }
            Completable.complete();
            throw null;
        }
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String userStatusReason = userActivity.getUserStatusReason();
        StringBuilder sb = new StringBuilder("Erro em registrar atividade do usuário userStatus: ");
        sb.append(userStatusReason);
        sb.append(" code: ");
        sb.append(iCode);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        Completable completableComplete = Completable.complete();
        int i3 = ColorUtilsCompanion + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return completableComplete;
    }

    private static final CompletableSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = ColorUtils + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSource;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSource
    public final Completable FlutterError(final UserActivity p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<Void>> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSourceImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    PostUserActivityRemoteDataSourceImpl.ColorUtilsCompanion(p0, (Response) obj);
                    throw null;
                }
                CompletableSource completableSourceColorUtilsCompanion = PostUserActivityRemoteDataSourceImpl.ColorUtilsCompanion(p0, (Response) obj);
                int i4 = IsEnabledMessage + 97;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 1 / 0;
                }
                return completableSourceColorUtilsCompanion;
            }
        };
        Completable completableFlatMapCompletable = singleIsEnabledMessage.flatMapCompletable(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSourceImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceColorUtilsCompanion = PostUserActivityRemoteDataSourceImpl.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 3;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return completableFlatMapCompletable;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        UserActivity userActivity = (UserActivity) objArr[0];
        Response response = (Response) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(userActivity, "");
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        if (iCode == 200) {
            int i4 = ColorUtils + 19;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return Completable.complete();
        }
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String userStatusReason = userActivity.getUserStatusReason();
        StringBuilder sb = new StringBuilder("Erro em registrar atividade do usuário userStatus: ");
        sb.append(userStatusReason);
        sb.append(" code: ");
        sb.append(iCode);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        return Completable.complete();
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSource
    public final Completable IsEnabledMessage(UserActivity p0) {
        return (Completable) FlutterError(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this, p0}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1978217042, 1978217042, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    private static final CompletableSource IsEnabledMessageCompanion(UserActivity userActivity, Response response) {
        return (CompletableSource) FlutterError(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{userActivity, response}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 779871659, -779871658, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(function1, obj);
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceColorUtils;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        int i5 = ColorUtilsCompanion + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return completableSourceIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(UserActivity userActivity, Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (CompletableSource) FlutterError(SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{userActivity, response}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 779871659, -779871658, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CompletableSource FlutterError(UserActivity userActivity, Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(userActivity, response);
        int i4 = ColorUtils + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return completableSourceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
