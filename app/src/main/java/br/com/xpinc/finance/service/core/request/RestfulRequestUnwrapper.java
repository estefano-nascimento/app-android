package br.com.xpinc.finance.service.core.request;

import br.com.xpinc.finance.service.core.request.RequestException;
import com.google.android.gms.measurement.internal.zzga;
import com.squareup.moshi.JsonDataException;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.functions.Function;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JP\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0000\u0010\t2\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000b\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u0010JJ\u0010\u0012\u001a\u00020\u0013\"\u0004\b\u0000\u0010\t2\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000b\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u0010J&\u0010\u0014\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000b0\u0015\"\u0004\b\u0000\u0010\tH\u0002JV\u0010\u0016\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000b0\u0015\"\u0004\b\u0000\u0010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0011\u0018\u00010\u0010H\u0002J.\u0010\u0017\u001a\u0004\u0018\u00010\u0011\"\u0004\b\u0000\u0010\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\t0\u000b2\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010H\u0002J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b2\u0006\u0010\u001c\u001a\u00020\rH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lbr/com/xpinc/finance/service/core/request/RestfulRequestUnwrapper;", "", "<init>", "()V", "defaultSuccessCodes", "", "", "makeRequestExpectingBody", "Lio/reactivex/Single;", "T", "request", "Lretrofit2/Response;", "successCodes", "", "errorCodes", "errorBodyExpected", "Lkotlin/reflect/KClass;", "", "makeRequestExpectingEmptyBody", "Lio/reactivex/Completable;", "verifyRequestException", "Lio/reactivex/SingleTransformer;", "verifyResponseException", "resolveExceptionError", "response", "clazz", "reduceSet", "", "values", "financeservice-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RestfulRequestUnwrapper {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Set<Integer> IsEnabledMessageCompanion = SetsKt.setOf((Object[]) new Integer[]{200, 201});

    /* JADX WARN: Removed duplicated region for block: B:18:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object FlutterError(int r5, int r6, int r7, int r8, java.lang.Object[] r9, int r10, int r11) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.FlutterError(int, int, int, int, java.lang.Object[], int, int):java.lang.Object");
    }

    public static /* synthetic */ Single IsEnabledMessage(RestfulRequestUnwrapper restfulRequestUnwrapper, Single single, int[] iArr, int[] iArr2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Single singleIsEnabledMessageCompanion = restfulRequestUnwrapper.IsEnabledMessageCompanion(single, iArr, iArr2, null);
        int i4 = FlutterError + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static final Object ColorUtils(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            return response.body;
        }
        Intrinsics.checkNotNullParameter(response, "");
        T t = response.body;
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        function1.invoke(obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T> io.reactivex.Single<T> IsEnabledMessageCompanion(io.reactivex.Single<retrofit2.Response<T>> r5, int[] r6, int[] r7, kotlin.reflect.KClass<? extends java.lang.Throwable> r8) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.FlutterError
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L67
            if (r5 == 0) goto L4a
            io.reactivex.SingleTransformer r1 = IsEnabledMessageCompanion()
            io.reactivex.Single r5 = r5.compose(r1)
            if (r6 == 0) goto L2a
            int r1 = br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.FlutterError
            int r1 = r1 + 67
            int r3 = r1 % 128
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessage = r3
            int r1 = r1 % r0
            java.util.Set r6 = r4.ColorUtilsCompanion(r6)
            if (r6 != 0) goto L2c
        L2a:
            java.util.Set<java.lang.Integer> r6 = r4.IsEnabledMessageCompanion
        L2c:
            if (r7 == 0) goto L32
            java.util.Set r2 = r4.ColorUtilsCompanion(r7)
        L32:
            io.reactivex.SingleTransformer r6 = r4.ColorUtils(r6, r2, r8)
            io.reactivex.Single r5 = r5.compose(r6)
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda6 r6 = new br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda6
            r6.<init>()
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda7 r7 = new br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda7
            r7.<init>()
            io.reactivex.Single r5 = r5.map(r7)
            if (r5 != 0) goto L5d
        L4a:
            r5 = r4
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper r5 = (br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper) r5
            br.com.xpinc.finance.service.core.model.exceptions.NotInitializedException r5 = new br.com.xpinc.finance.service.core.model.exceptions.NotInitializedException
            r5.<init>()
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            io.reactivex.Single r5 = io.reactivex.Single.error(r5)
            java.lang.String r6 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
        L5d:
            int r6 = br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.FlutterError
            int r6 = r6 + 53
            int r7 = r6 % 128
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessage = r7
            int r6 = r6 % r0
            return r5
        L67:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessageCompanion(io.reactivex.Single, int[], int[], kotlin.reflect.KClass):io.reactivex.Single");
    }

    public static /* synthetic */ Completable ColorUtils(RestfulRequestUnwrapper restfulRequestUnwrapper, Single single, int[] iArr, int[] iArr2) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[5];
        if (i2 % 2 == 0) {
            objArr[0] = restfulRequestUnwrapper;
            objArr[1] = single;
            objArr[2] = iArr;
            objArr[3] = iArr2;
            objArr[4] = null;
            obj.hashCode();
            throw null;
        }
        objArr[0] = restfulRequestUnwrapper;
        objArr[1] = single;
        objArr[2] = iArr;
        objArr[3] = iArr2;
        objArr[4] = null;
        Completable completable = (Completable) FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 1827430860, -1827430859, objArr, zzga.ColorUtils(), zzga.ColorUtils());
        int i3 = IsEnabledMessage + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return completable;
    }

    private static <T> SingleTransformer<Response<T>, Response<T>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SingleTransformer<Response<T>, Response<T>> singleTransformer = new SingleTransformer() { // from class: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.SingleTransformer
            public final SingleSource apply(Single single) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return RestfulRequestUnwrapper.IsEnabledMessageCompanion(single);
                }
                RestfulRequestUnwrapper.IsEnabledMessageCompanion(single);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleTransformer;
    }

    private static final SingleSource FlutterError(Single single) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = RestfulRequestUnwrapper.ColorUtilsCompanion((Throwable) obj);
                int i5 = ColorUtilsCompanion + 71;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 40 / 0;
                }
                return singleSourceColorUtilsCompanion;
            }
        };
        Single singleOnErrorResumeNext = single.onErrorResumeNext(new Function() { // from class: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return RestfulRequestUnwrapper.ColorUtilsCompanion(function12, obj);
                }
                RestfulRequestUnwrapper.ColorUtilsCompanion(function12, obj);
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return singleOnErrorResumeNext;
        }
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = IsEnabledMessage + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    private static final SingleSource ColorUtils(Throwable th) {
        RequestException.Unexpected iOException;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        if (th instanceof SocketTimeoutException) {
            int i2 = IsEnabledMessage + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                RequestException.ReadTimeout readTimeout = RequestException.ReadTimeout.INSTANCE;
                throw null;
            }
            iOException = RequestException.ReadTimeout.INSTANCE;
        } else if (th instanceof HttpException) {
            HttpException httpException = (HttpException) th;
            int i3 = httpException.IsEnabledMessage;
            Response<?> response = httpException.FlutterError;
            Intrinsics.checkNotNull(response);
            iOException = new RequestException.Api(i3, response);
        } else if (th instanceof JsonDataException) {
            iOException = new RequestException.JsonParserError(th.getMessage());
        } else if (th instanceof IOException) {
            iOException = new RequestException.IOException(th.getMessage());
            int i4 = IsEnabledMessage + 9;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            iOException = RequestException.Unexpected.INSTANCE;
        }
        Single singleError = Single.error(iOException);
        int i6 = FlutterError + 95;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return singleError;
        }
        throw null;
    }

    private final <T> SingleTransformer<Response<T>, Response<T>> ColorUtils(final Set<Integer> set, final Set<Integer> set2, final KClass<? extends Throwable> kClass) {
        int i = 2 % 2;
        SingleTransformer<Response<T>, Response<T>> singleTransformer = new SingleTransformer() { // from class: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // io.reactivex.SingleTransformer
            public final SingleSource apply(Single single) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = RestfulRequestUnwrapper.ColorUtilsCompanion(set, kClass, set2, this, single);
                int i5 = FlutterError + 119;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtilsCompanion;
            }
        };
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleTransformer;
    }

    private static final SingleSource ColorUtils(final Set set, final KClass kClass, final Set set2, final RestfulRequestUnwrapper restfulRequestUnwrapper, Single single) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(set, "");
        Intrinsics.checkNotNullParameter(restfulRequestUnwrapper, "");
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda2
            private static int IsEnabledMessageCompanion = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SingleSource singleSourceColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    singleSourceColorUtils = RestfulRequestUnwrapper.ColorUtils(set, kClass, set2, restfulRequestUnwrapper, (Response) obj);
                    int i4 = 39 / 0;
                } else {
                    singleSourceColorUtils = RestfulRequestUnwrapper.ColorUtils(set, kClass, set2, restfulRequestUnwrapper, (Response) obj);
                }
                int i5 = IsEnabledMessageCompanion + 109;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap = single.flatMap(new Function() { // from class: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = RestfulRequestUnwrapper.ColorUtils(function1, obj);
                int i5 = IsEnabledMessage + 17;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtils;
            }
        });
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static final SingleSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = FlutterError + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource IsEnabledMessage(java.util.Set r8, kotlin.reflect.KClass r9, java.util.Set r10, br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper r11, retrofit2.Response r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.FlutterError
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L8c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r2)
            okhttp3.Response r11 = r12.rawResponse
            int r11 = r11.code()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            boolean r8 = r8.contains(r11)
            if (r8 == 0) goto L37
            int r8 = br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.FlutterError
            int r8 = r8 + 121
            int r9 = r8 % 128
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessage = r9
            int r8 = r8 % r0
            io.reactivex.Single r8 = io.reactivex.Single.just(r12)
            goto L89
        L37:
            if (r9 == 0) goto L7d
            if (r10 == 0) goto L54
            int r8 = br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessage
            int r8 = r8 + 47
            int r11 = r8 % 128
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.FlutterError = r11
            int r8 = r8 % r0
            okhttp3.Response r8 = r12.rawResponse
            int r8 = r8.code()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r8 = r10.contains(r8)
            if (r8 != 0) goto L7d
        L54:
            java.lang.Object[] r5 = new java.lang.Object[r0]
            r8 = 0
            r5[r8] = r12
            r8 = 1
            r5[r8] = r9
            int r1 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
            int r6 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
            int r7 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
            int r2 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
            r4 = 528856329(0x1f85b509, float:5.662719E-20)
            r3 = -528856326(0xffffffffe07a4afa, float:-7.214201E19)
            java.lang.Object r8 = FlutterError(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            io.reactivex.Single r8 = io.reactivex.Single.error(r8)
            goto L89
        L7d:
            br.com.xpinc.finance.service.core.request.RestfulError$Companion r8 = br.com.xpinc.finance.service.core.request.RestfulError.INSTANCE
            br.com.xpinc.finance.service.core.request.RestfulError r8 = br.com.xpinc.finance.service.core.request.RestfulError.Companion.ColorUtilsCompanion(r12)
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            io.reactivex.Single r8 = io.reactivex.Single.error(r8)
        L89:
            io.reactivex.SingleSource r8 = (io.reactivex.SingleSource) r8
            return r8
        L8c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r2)
            okhttp3.Response r9 = r12.rawResponse
            int r9 = r9.code()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.contains(r9)
            r8 = 0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessage(java.util.Set, kotlin.reflect.KClass, java.util.Set, br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper, retrofit2.Response):io.reactivex.SingleSource");
    }

    private final Set<Integer> ColorUtilsCompanion(int[] iArr) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Set<Integer> mutableSet = CollectionsKt.toMutableSet(this.IsEnabledMessageCompanion);
        int i4 = IsEnabledMessage + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        for (int i6 : iArr) {
            mutableSet.add(Integer.valueOf(i6));
        }
        return mutableSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r1
      0x0024: PHI (r1v3 okhttp3.ResponseBody) = (r1v2 okhttp3.ResponseBody), (r1v10 okhttp3.ResponseBody) binds: [B:8:0x0022, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r5) throws java.lang.Exception {
        /*
            r0 = 0
            r1 = r5[r0]
            retrofit2.Response r1 = (retrofit2.Response) r1
            r2 = 1
            r5 = r5[r2]
            kotlin.reflect.KClass r5 = (kotlin.reflect.KClass) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessage
            int r3 = r3 + 59
            int r4 = r3 % 128
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.FlutterError = r4
            int r3 = r3 % r2
            if (r3 == 0) goto L20
            okhttp3.ResponseBody r1 = r1.errorBody
            r3 = 73
            int r3 = r3 / r0
            if (r1 == 0) goto L4f
            goto L24
        L20:
            okhttp3.ResponseBody r1 = r1.errorBody
            if (r1 == 0) goto L4f
        L24:
            java.lang.String r1 = r1.string()
            if (r1 == 0) goto L4f
            com.squareup.moshi.Moshi$Builder r3 = new com.squareup.moshi.Moshi$Builder
            r3.<init>()
            com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory r4 = new com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
            r4.<init>()
            com.squareup.moshi.JsonAdapter$Factory r4 = (com.squareup.moshi.JsonAdapter.Factory) r4
            com.squareup.moshi.Moshi$Builder r3 = r3.add(r4)
            com.squareup.moshi.Moshi r3 = r3.build()
            java.lang.Class r5 = kotlin.jvm.JvmClassMappingKt.getJavaObjectType(r5)
            java.lang.reflect.Type r5 = (java.lang.reflect.Type) r5
            com.squareup.moshi.JsonAdapter r5 = r3.adapter(r5)
            java.lang.Object r5 = r5.fromJson(r1)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            goto L50
        L4f:
            r5 = 0
        L50:
            int r1 = br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.IsEnabledMessage
            int r1 = r1 + 77
            int r3 = r1 % 128
            br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.FlutterError = r3
            int r1 = r1 % r2
            if (r1 == 0) goto L5e
            r1 = 87
            int r1 = r1 / r0
        L5e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.service.core.request.RestfulRequestUnwrapper.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(response);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Object objColorUtils = ColorUtils(response);
        int i3 = IsEnabledMessage + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return objColorUtils;
    }

    public final <T> Completable FlutterError(Single<Response<T>> single, int[] iArr, int[] iArr2, KClass<? extends Throwable> kClass) {
        return (Completable) FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 1827430860, -1827430859, new Object[]{this, single, iArr, iArr2, kClass}, zzga.ColorUtils(), zzga.ColorUtils());
    }

    private static <T> Throwable IsEnabledMessageCompanion(Response<T> response, KClass<? extends Throwable> kClass) {
        return (Throwable) FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -528856326, 528856329, new Object[]{response, kClass}, zzga.ColorUtils(), zzga.ColorUtils());
    }

    private static final Object FlutterError(Function1 function1, Object obj) {
        return FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 542909461, -542909459, new Object[]{function1, obj}, zzga.ColorUtils(), zzga.ColorUtils());
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtils = ColorUtils(th);
        int i3 = FlutterError + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtils;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceWakelockPlusApiCompanion;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Set set, KClass kClass, Set set2, RestfulRequestUnwrapper restfulRequestUnwrapper, Single single) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(set, kClass, set2, restfulRequestUnwrapper, single);
        int i4 = FlutterError + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Object IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 542909461, -542909459, new Object[]{function1, obj}, zzga.ColorUtils(), zzga.ColorUtils());
        int i4 = IsEnabledMessage + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return objFlutterError;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Single single) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(single);
        int i4 = IsEnabledMessage + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource ColorUtils(Set set, KClass kClass, Set set2, RestfulRequestUnwrapper restfulRequestUnwrapper, Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(set, kClass, set2, restfulRequestUnwrapper, response);
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        return singleSourceIsEnabledMessage;
    }
}
