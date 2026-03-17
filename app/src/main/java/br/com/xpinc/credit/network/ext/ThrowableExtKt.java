package br.com.xpinc.credit.network.ext;

import br.com.xpinc.credit.network.exception.NetworkException;
import br.com.xpinc.credit.network.exception.ResponseException;
import br.com.xpinc.credit.network.exception.UnauthorizedException;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import com.squareup.moshi.Moshi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005*\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005*\u00020\bH\u0000¢\u0006\u0004\b\u0006\u0010\t\u001a\u0017\u0010\n\u001a\u00060\u0004j\u0002`\u0005*\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0007\u001a\u0017\u0010\n\u001a\u00060\u0004j\u0002`\u0005*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\t\u001a\u0019\u0010\u0001\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0001\u0010\u000e\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"", "FlutterError", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Lretrofit2/HttpException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "IsEnabledMessage", "(Lretrofit2/HttpException;)Ljava/lang/Exception;", "Lcom/jakewharton/retrofit2/adapter/rxjava2/HttpException;", "(Lcom/jakewharton/retrofit2/adapter/rxjava2/HttpException;)Ljava/lang/Exception;", "ColorUtilsCompanion", "", "p0", "Lbr/com/xpinc/credit/network/exception/ResponseException;", "(Ljava/lang/String;)Lbr/com/xpinc/credit/network/exception/ResponseException;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "ColorUtils", "(Ljava/lang/Throwable;)Lbr/com/xpinc/credit/network/model/NetworkErrorType;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ThrowableExtKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:41:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Throwable FlutterError(java.lang.Throwable r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            boolean r1 = r4 instanceof java.net.UnknownHostException
            r2 = 1
            if (r1 == r2) goto L6c
            int r1 = br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.credit.network.ext.ThrowableExtKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L20
            boolean r1 = r4 instanceof java.util.concurrent.TimeoutException
            r3 = 5
            int r3 = r3 / 0
            if (r1 != 0) goto L6c
            goto L24
        L20:
            boolean r1 = r4 instanceof java.util.concurrent.TimeoutException
            if (r1 != 0) goto L6c
        L24:
            boolean r1 = r4 instanceof java.lang.InterruptedException
            if (r1 != 0) goto L6c
            boolean r1 = r4 instanceof java.net.SocketTimeoutException
            if (r1 != 0) goto L6c
            int r2 = r2 + 89
            int r1 = r2 % 128
            br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError = r1
            int r2 = r2 % r0
            boolean r2 = r4 instanceof java.net.SocketException
            if (r2 != 0) goto L6c
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.credit.network.ext.ThrowableExtKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            boolean r1 = r4 instanceof java.net.ConnectException
            if (r1 != 0) goto L6c
            boolean r1 = r4 instanceof retrofit2.HttpException
            if (r1 == 0) goto L58
            retrofit2.HttpException r4 = (retrofit2.HttpException) r4
            java.lang.Exception r4 = IsEnabledMessage(r4)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            int r1 = br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.credit.network.ext.ThrowableExtKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            goto L73
        L58:
            boolean r1 = r4 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException
            if (r1 == 0) goto L73
            int r2 = r2 + 77
            int r1 = r2 % 128
            br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError = r1
            int r2 = r2 % r0
            com.jakewharton.retrofit2.adapter.rxjava2.HttpException r4 = (com.jakewharton.retrofit2.adapter.rxjava2.HttpException) r4
            java.lang.Exception r4 = IsEnabledMessage(r4)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            goto L73
        L6c:
            br.com.xpinc.credit.network.exception.NetworkException r4 = new br.com.xpinc.credit.network.exception.NetworkException
            r4.<init>()
            java.lang.Throwable r4 = (java.lang.Throwable) r4
        L73:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError(java.lang.Throwable):java.lang.Throwable");
    }

    private static Exception IsEnabledMessage(HttpException httpException) {
        UnauthorizedException unauthorizedExceptionColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(httpException, "");
        if (httpException.IsEnabledMessage == 401) {
            unauthorizedExceptionColorUtilsCompanion = new UnauthorizedException();
            int i2 = FlutterError + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } else {
            unauthorizedExceptionColorUtilsCompanion = ColorUtilsCompanion(httpException);
        }
        int i4 = IsEnabledMessage + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unauthorizedExceptionColorUtilsCompanion;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0017, code lost:
    
        if (r3.ColorUtils == 2001) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0021, code lost:
    
        if (r3.ColorUtils == 401) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0023, code lost:
    
        r3 = new br.com.xpinc.credit.network.exception.UnauthorizedException();
        r1 = br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError + 47;
        br.com.xpinc.credit.network.ext.ThrowableExtKt.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0038, code lost:
    
        return ColorUtilsCompanion(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Exception IsEnabledMessage(com.jakewharton.retrofit2.adapter.rxjava2.HttpException r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.credit.network.ext.ThrowableExtKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            int r1 = r3.ColorUtils
            r2 = 2001(0x7d1, float:2.804E-42)
            if (r1 != r2) goto L34
            goto L23
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            int r1 = r3.ColorUtils
            r2 = 401(0x191, float:5.62E-43)
            if (r1 != r2) goto L34
        L23:
            br.com.xpinc.credit.network.exception.UnauthorizedException r3 = new br.com.xpinc.credit.network.exception.UnauthorizedException
            r3.<init>()
            java.lang.Exception r3 = (java.lang.Exception) r3
            int r1 = br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.credit.network.ext.ThrowableExtKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            goto L38
        L34:
            java.lang.Exception r3 = ColorUtilsCompanion(r3)
        L38:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.network.ext.ThrowableExtKt.IsEnabledMessage(com.jakewharton.retrofit2.adapter.rxjava2.HttpException):java.lang.Exception");
    }

    private static final Exception ColorUtilsCompanion(HttpException httpException) {
        HttpException httpException2;
        String strString;
        ResponseBody responseBody;
        int i = 2 % 2;
        try {
            Response<?> response = httpException.FlutterError;
            if (response == null || (responseBody = response.errorBody) == null || (strString = responseBody.string()) == null) {
                strString = "";
            }
            ResponseException responseExceptionFlutterError = FlutterError(strString);
            if (responseExceptionFlutterError != null) {
                int i2 = IsEnabledMessage + 31;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                httpException2 = responseExceptionFlutterError;
            } else {
                httpException2 = httpException;
                int i4 = IsEnabledMessage + 125;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        } catch (Exception e) {
            httpException2 = e;
        }
        int i6 = FlutterError + 37;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return httpException2;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x001a A[PHI: r1
      0x001a: PHI (r1v5 retrofit2.Response<?>) = (r1v4 retrofit2.Response<?>), (r1v6 retrofit2.Response<?>) binds: [B:41:0x0018, B:38:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.Exception ColorUtilsCompanion(com.jakewharton.retrofit2.adapter.rxjava2.HttpException r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.credit.network.ext.ThrowableExtKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L16
            retrofit2.Response<?> r1 = r4.ColorUtilsCompanion     // Catch: java.lang.Exception -> L43
            r2 = 3
            int r2 = r2 / 0
            if (r1 == 0) goto L34
            goto L1a
        L16:
            retrofit2.Response<?> r1 = r4.ColorUtilsCompanion     // Catch: java.lang.Exception -> L43
            if (r1 == 0) goto L34
        L1a:
            int r2 = br.com.xpinc.credit.network.ext.ThrowableExtKt.FlutterError
            int r2 = r2 + 95
            int r3 = r2 % 128
            br.com.xpinc.credit.network.ext.ThrowableExtKt.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L30
            okhttp3.ResponseBody r0 = r1.errorBody     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.string()     // Catch: java.lang.Exception -> L43
            if (r0 != 0) goto L36
            goto L34
        L30:
            okhttp3.ResponseBody r4 = r1.errorBody     // Catch: java.lang.Exception -> L43
            r4 = 0
            throw r4
        L34:
            java.lang.String r0 = ""
        L36:
            br.com.xpinc.credit.network.exception.ResponseException r0 = FlutterError(r0)     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L3f
            java.lang.Exception r0 = (java.lang.Exception) r0     // Catch: java.lang.Exception -> L43
            goto L45
        L3f:
            r0 = r4
            java.lang.Exception r0 = (java.lang.Exception) r0     // Catch: java.lang.Exception -> L43
            goto L45
        L43:
            r4 = move-exception
            r0 = r4
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.network.ext.ThrowableExtKt.ColorUtilsCompanion(com.jakewharton.retrofit2.adapter.rxjava2.HttpException):java.lang.Exception");
    }

    private static final ResponseException FlutterError(String str) {
        int i = 2 % 2;
        ResponseException responseException = (ResponseException) new Moshi.Builder().build().adapter(ResponseException.class).fromJson(str);
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return responseException;
    }

    public static final NetworkErrorType ColorUtils(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        if (th instanceof UnauthorizedException) {
            int i2 = FlutterError + 105;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return NetworkErrorType.Unauthorized.INSTANCE;
            }
            NetworkErrorType.Unauthorized unauthorized = NetworkErrorType.Unauthorized.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (th instanceof NetworkException) {
            return NetworkErrorType.Network.INSTANCE;
        }
        if (!(th instanceof ResponseException)) {
            return NetworkErrorType.Generic.INSTANCE;
        }
        int i3 = IsEnabledMessage + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ResponseException responseException = (ResponseException) th;
        String strIsEnabledMessage = responseException.IsEnabledMessage();
        return (strIsEnabledMessage == null || strIsEnabledMessage.length() <= 0) ? NetworkErrorType.Generic.INSTANCE : new NetworkErrorType.Response(responseException.FlutterError(), responseException.IsEnabledMessage(), responseException.ColorUtilsCompanion());
    }
}
