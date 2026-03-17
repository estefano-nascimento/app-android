package br.com.xpinc.credit.servicecore.request;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.lang.reflect.Type;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\u0004\u0018\u00010\b\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RestfulRequestUnwrapper;", "", "<init>", "()V", "T", "Lretrofit2/Response;", "p0", "Lkotlin/reflect/KClass;", "", "p1", "ColorUtils", "(Lretrofit2/Response;Lkotlin/reflect/KClass;)Ljava/lang/Throwable;", "", "", "FlutterError", "Ljava/util/Set;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RestfulRequestUnwrapper {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Set<Integer> FlutterError = SetsKt.setOf((Object[]) new Integer[]{200, 201});

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = (~(i7 | i4)) | i3;
        int i9 = ~i3;
        int i10 = ~(i9 | i4 | i2);
        int i11 = (~(i2 | i9)) | i4 | (~(i7 | i3));
        int i12 = i4 + i3 + i5 + ((-381402339) * i) + ((-2062754392) * i6);
        int i13 = i12 * i12;
        int i14 = (1317609343 * i4) + 1063714816 + (1288888451 * i3) + (i8 * 14360446) + (14360446 * i10) + ((-14360446) * i11) + (1303248896 * i5) + (1454768128 * i) + (808452096 * i6) + ((-1790509056) * i13);
        int i15 = ((i4 * (-1355236691)) - 921838429) + (i3 * (-1355236103)) + (i8 * (-294)) + (i10 * (-294)) + (i11 * 294) + (i5 * (-1355236397)) + (i * (-1583251481)) + (i6 * 1682205048) + (i13 * (-427491328));
        int i16 = i14 + (i15 * i15 * 844169216);
        return i16 != 1 ? i16 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    private static final Object ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object objInvoke = function1.invoke(obj);
        int i4 = ColorUtils + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvoke;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            return response.body;
        }
        Intrinsics.checkNotNullParameter(response, "");
        int i3 = 76 / 0;
        return response.body;
    }

    private static final SingleSource ColorUtilsCompanion(Single single) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                ColorUtils = i3 % 128;
                Throwable th = (Throwable) obj;
                if (i3 % 2 != 0) {
                    return RestfulRequestUnwrapper.IsEnabledMessageCompanion(th);
                }
                RestfulRequestUnwrapper.IsEnabledMessageCompanion(th);
                throw null;
            }
        };
        Single singleOnErrorResumeNext = single.onErrorResumeNext(new Function() { // from class: br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = RestfulRequestUnwrapper.IsEnabledMessage(function1, obj);
                int i5 = ColorUtils + 67;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 30 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorResumeNext;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource IsEnabledMessage(java.lang.Throwable r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.ColorUtils
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r3 instanceof java.net.SocketTimeoutException
            int r2 = r0 / 0
            r1 = r1 ^ 1
            if (r1 == 0) goto L23
            goto L31
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r3 instanceof java.net.SocketTimeoutException
            if (r1 == 0) goto L31
        L23:
            int r3 = br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.ColorUtils
            int r3 = r3 + 111
            int r1 = r3 % 128
            br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.IsEnabledMessageCompanion = r1
            int r3 = r3 % r0
            br.com.xpinc.credit.servicecore.request.RequestException$ReadTimeout r3 = br.com.xpinc.credit.servicecore.request.RequestException.ReadTimeout.INSTANCE
            br.com.xpinc.credit.servicecore.request.RequestException r3 = (br.com.xpinc.credit.servicecore.request.RequestException) r3
            goto L6d
        L31:
            boolean r0 = r3 instanceof retrofit2.HttpException
            if (r0 == 0) goto L47
            retrofit2.HttpException r3 = (retrofit2.HttpException) r3
            int r0 = r3.IsEnabledMessage
            retrofit2.Response<?> r3 = r3.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            br.com.xpinc.credit.servicecore.request.RequestException$Api r1 = new br.com.xpinc.credit.servicecore.request.RequestException$Api
            r1.<init>(r0, r3)
            r3 = r1
            br.com.xpinc.credit.servicecore.request.RequestException r3 = (br.com.xpinc.credit.servicecore.request.RequestException) r3
            goto L6d
        L47:
            boolean r0 = r3 instanceof com.squareup.moshi.JsonDataException
            if (r0 == 0) goto L58
            br.com.xpinc.credit.servicecore.request.RequestException$JsonParserError r0 = new br.com.xpinc.credit.servicecore.request.RequestException$JsonParserError
            java.lang.String r3 = r3.getMessage()
            r0.<init>(r3)
            r3 = r0
            br.com.xpinc.credit.servicecore.request.RequestException r3 = (br.com.xpinc.credit.servicecore.request.RequestException) r3
            goto L6d
        L58:
            boolean r0 = r3 instanceof java.io.IOException
            if (r0 == 0) goto L69
            br.com.xpinc.credit.servicecore.request.RequestException$IOException r0 = new br.com.xpinc.credit.servicecore.request.RequestException$IOException
            java.lang.String r3 = r3.getMessage()
            r0.<init>(r3)
            r3 = r0
            br.com.xpinc.credit.servicecore.request.RequestException r3 = (br.com.xpinc.credit.servicecore.request.RequestException) r3
            goto L6d
        L69:
            br.com.xpinc.credit.servicecore.request.RequestException$Unexpected r3 = br.com.xpinc.credit.servicecore.request.RequestException.Unexpected.INSTANCE
            br.com.xpinc.credit.servicecore.request.RequestException r3 = (br.com.xpinc.credit.servicecore.request.RequestException) r3
        L6d:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            io.reactivex.Single r3 = io.reactivex.Single.error(r3)
            io.reactivex.SingleSource r3 = (io.reactivex.SingleSource) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.IsEnabledMessage(java.lang.Throwable):io.reactivex.SingleSource");
    }

    private static final SingleSource IsEnabledMessage(final Set set, final KClass kClass, final Set set2, final RestfulRequestUnwrapper restfulRequestUnwrapper, Single single) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(set, "");
        Intrinsics.checkNotNullParameter(restfulRequestUnwrapper, "");
        Intrinsics.checkNotNullParameter(single, "");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int ToggleMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                SingleSource singleSource = (SingleSource) RestfulRequestUnwrapper.IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1204935276, -1204935275, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{set, kClass, set2, restfulRequestUnwrapper, (Response) obj});
                int i4 = ToggleMessageCompanion + 3;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSource;
            }
        };
        Single singleFlatMap = single.flatMap(new Function() { // from class: br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return RestfulRequestUnwrapper.ColorUtilsCompanion(function12, obj);
                }
                RestfulRequestUnwrapper.ColorUtilsCompanion(function12, obj);
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap;
        }
        throw null;
    }

    private static final SingleSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        SingleSource singleSource;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 33 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource IsEnabledMessageCompanion(java.util.Set r2, kotlin.reflect.KClass r3, java.util.Set r4, br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper r5, retrofit2.Response r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            okhttp3.Response r5 = r6.rawResponse
            int r5 = r5.code()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r2 = r2.contains(r5)
            if (r2 == 0) goto L2c
            int r2 = br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.ColorUtils
            int r2 = r2 + 13
            int r3 = r2 % 128
            br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            io.reactivex.Single r2 = io.reactivex.Single.just(r6)
            goto L5e
        L2c:
            if (r3 == 0) goto L52
            if (r4 == 0) goto L49
            int r2 = br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.IsEnabledMessageCompanion
            int r2 = r2 + 19
            int r5 = r2 % 128
            br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.ColorUtils = r5
            int r2 = r2 % r0
            okhttp3.Response r2 = r6.rawResponse
            int r2 = r2.code()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r2 = r4.contains(r2)
            if (r2 != 0) goto L52
        L49:
            java.lang.Throwable r2 = ColorUtils(r6, r3)
            io.reactivex.Single r2 = io.reactivex.Single.error(r2)
            goto L5e
        L52:
            br.com.xpinc.credit.servicecore.request.RestfulError$Companion r2 = br.com.xpinc.credit.servicecore.request.RestfulError.INSTANCE
            br.com.xpinc.credit.servicecore.request.RestfulError r2 = br.com.xpinc.credit.servicecore.request.RestfulError.Companion.IsEnabledMessage(r6)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            io.reactivex.Single r2 = io.reactivex.Single.error(r2)
        L5e:
            io.reactivex.SingleSource r2 = (io.reactivex.SingleSource) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper.IsEnabledMessageCompanion(java.util.Set, kotlin.reflect.KClass, java.util.Set, br.com.xpinc.credit.servicecore.request.RestfulRequestUnwrapper, retrofit2.Response):io.reactivex.SingleSource");
    }

    private static <T> Throwable ColorUtils(Response<T> p0, KClass<? extends Throwable> p1) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ResponseBody responseBody = p0.errorBody;
        if (responseBody != null) {
            int i4 = IsEnabledMessageCompanion + 23;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            String strString = responseBody.string();
            if (strString != null) {
                Throwable th = (Throwable) new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build().adapter((Type) JvmClassMappingKt.getJavaObjectType(p1)).fromJson(strString);
                int i6 = IsEnabledMessageCompanion + 113;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return th;
            }
        }
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Set set = (Set) objArr[0];
        KClass kClass = (KClass) objArr[1];
        Set set2 = (Set) objArr[2];
        RestfulRequestUnwrapper restfulRequestUnwrapper = (RestfulRequestUnwrapper) objArr[3];
        Response response = (Response) objArr[4];
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(set, kClass, set2, restfulRequestUnwrapper, response);
        }
        IsEnabledMessageCompanion(set, kClass, set2, restfulRequestUnwrapper, response);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Set set = (Set) objArr[0];
        KClass kClass = (KClass) objArr[1];
        Set set2 = (Set) objArr[2];
        RestfulRequestUnwrapper restfulRequestUnwrapper = (RestfulRequestUnwrapper) objArr[3];
        Single single = (Single) objArr[4];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(set, kClass, set2, restfulRequestUnwrapper, single);
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return singleSourceIsEnabledMessage;
    }

    private static final Object IsEnabledMessageCompanion(Response response) {
        return IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 537871123, -537871121, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{response});
    }

    public static /* synthetic */ SingleSource ColorUtils(Set set, KClass kClass, Set set2, RestfulRequestUnwrapper restfulRequestUnwrapper, Single single) {
        return (SingleSource) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -420275029, 420275029, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{set, kClass, set2, restfulRequestUnwrapper, single});
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Set set, KClass kClass, Set set2, RestfulRequestUnwrapper restfulRequestUnwrapper, Response response) {
        return (SingleSource) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1204935276, -1204935275, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{set, kClass, set2, restfulRequestUnwrapper, response});
    }

    public static /* synthetic */ Object FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 537871123, -537871121, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{response});
        }
        IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 537871123, -537871121, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{response});
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(function1, obj);
        }
        IsEnabledMessageCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(th);
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return singleSourceWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Object FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            ColorUtils(function1, obj);
            throw null;
        }
        Object objColorUtils = ColorUtils(function1, obj);
        int i3 = ColorUtils + 37;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return objColorUtils;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(Single single) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(single);
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }
}
