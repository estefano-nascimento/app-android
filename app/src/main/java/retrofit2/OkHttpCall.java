package retrofit2;

import com.dynatrace.android.callback.OkCallback;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import retrofit2.RequestBuilder;

/* JADX INFO: loaded from: classes5.dex */
final class OkHttpCall<T> implements Call<T> {
    private boolean ColorUtils;

    @Nullable
    private Throwable ColorUtilsCompanion;
    private final Call.Factory FlutterError;
    private final Object[] IsEnabledMessage;
    private volatile boolean IsEnabledMessageCompanion;
    private final Converter<ResponseBody, T> ToggleMessage;
    private final RequestFactory WakelockPlusApi;

    @Nullable
    private okhttp3.Call WakelockPlusApiCompanion;

    OkHttpCall(RequestFactory requestFactory, Object[] objArr, Call.Factory factory, Converter<ResponseBody, T> converter) {
        this.WakelockPlusApi = requestFactory;
        this.IsEnabledMessage = objArr;
        this.FlutterError = factory;
        this.ToggleMessage = converter;
    }

    @Override // retrofit2.Call
    public final Request ColorUtils() {
        Request request;
        synchronized (this) {
            try {
                request = Messages_gKt().request();
            } catch (IOException e) {
                throw new RuntimeException("Unable to create request.", e);
            }
        }
        return request;
    }

    private okhttp3.Call Messages_gKt() throws IOException {
        okhttp3.Call call = this.WakelockPlusApiCompanion;
        if (call != null) {
            return call;
        }
        Throwable th = this.ColorUtilsCompanion;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            okhttp3.Call callToggleMessageCompanion = ToggleMessageCompanion();
            this.WakelockPlusApiCompanion = callToggleMessageCompanion;
            return callToggleMessageCompanion;
        } catch (IOException | Error | RuntimeException e) {
            Utils.IsEnabledMessage(e);
            this.ColorUtilsCompanion = e;
            throw e;
        }
    }

    @Override // retrofit2.Call
    public final void ColorUtils(final Callback<T> callback) {
        okhttp3.Call call;
        Throwable th;
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            if (this.ColorUtils) {
                throw new IllegalStateException("Already executed.");
            }
            this.ColorUtils = true;
            call = this.WakelockPlusApiCompanion;
            th = this.ColorUtilsCompanion;
            if (call == null && th == null) {
                try {
                    okhttp3.Call callToggleMessageCompanion = ToggleMessageCompanion();
                    this.WakelockPlusApiCompanion = callToggleMessageCompanion;
                    call = callToggleMessageCompanion;
                } catch (Throwable th2) {
                    th = th2;
                    Utils.IsEnabledMessage(th);
                    this.ColorUtilsCompanion = th;
                }
            }
        }
        if (th != null) {
            callback.onFailure(this, th);
            return;
        }
        if (this.IsEnabledMessageCompanion) {
            call.cancel();
        }
        OkCallback.enqueue(call, new okhttp3.Callback() { // from class: retrofit2.OkHttpCall.1
            @Override // okhttp3.Callback
            public void onResponse(okhttp3.Call call2, okhttp3.Response response) {
                OkCallback.onResponse_enter(call2, response);
                try {
                    try {
                        try {
                            callback.onResponse(OkHttpCall.this, OkHttpCall.this.ColorUtils(response));
                        } catch (Throwable th3) {
                            Utils.IsEnabledMessage(th3);
                            th3.printStackTrace();
                        }
                        OkCallback.onResponse_exit();
                    } catch (Throwable th4) {
                        Utils.IsEnabledMessage(th4);
                        try {
                            callback.onFailure(OkHttpCall.this, th4);
                        } catch (Throwable th5) {
                            Utils.IsEnabledMessage(th5);
                            th5.printStackTrace();
                        }
                        OkCallback.onResponse_exit();
                    }
                } catch (Throwable th6) {
                    OkCallback.onResponse_exit();
                    throw th6;
                }
            }

            @Override // okhttp3.Callback
            public void onFailure(okhttp3.Call call2, IOException iOException) {
                OkCallback.onFailure_enter(call2, iOException);
                try {
                    callback.onFailure(OkHttpCall.this, iOException);
                } catch (Throwable th3) {
                    Utils.IsEnabledMessage(th3);
                    th3.printStackTrace();
                } finally {
                }
            }
        });
    }

    @Override // retrofit2.Call
    public final Response<T> IsEnabledMessageCompanion() throws IOException {
        okhttp3.Call callMessages_gKt;
        synchronized (this) {
            if (this.ColorUtils) {
                throw new IllegalStateException("Already executed.");
            }
            this.ColorUtils = true;
            callMessages_gKt = Messages_gKt();
        }
        if (this.IsEnabledMessageCompanion) {
            callMessages_gKt.cancel();
        }
        return ColorUtils(OkCallback.execute(callMessages_gKt));
    }

    private okhttp3.Call ToggleMessageCompanion() throws IOException {
        HttpUrl httpUrlResolve;
        Call.Factory factory = this.FlutterError;
        RequestFactory requestFactory = this.WakelockPlusApi;
        Object[] objArr = this.IsEnabledMessage;
        ParameterHandler<?>[] parameterHandlerArr = requestFactory.ToggleMessageCompanion;
        int length = objArr.length;
        if (length != parameterHandlerArr.length) {
            StringBuilder sb = new StringBuilder("Argument count (");
            sb.append(length);
            sb.append(") doesn't match expected count (");
            sb.append(parameterHandlerArr.length);
            sb.append(")");
            throw new IllegalArgumentException(sb.toString());
        }
        RequestBuilder requestBuilder = new RequestBuilder(requestFactory.IsEnabledMessageCompanion, requestFactory.FlutterError, requestFactory.WakelockPlusApiCompanioncodec2, requestFactory.ColorUtilsCompanion, requestFactory.ColorUtils, requestFactory.IsEnabledMessage, requestFactory.ToggleMessage, requestFactory.Messages_gKt);
        if (requestFactory.WakelockPlusApiCompanion) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            parameterHandlerArr[i].IsEnabledMessage(requestBuilder, objArr[i]);
        }
        HttpUrl.Builder builder = requestBuilder.WakelockPlusApiCompanioncodec2;
        if (builder != null) {
            httpUrlResolve = builder.build();
        } else {
            httpUrlResolve = requestBuilder.IsEnabledMessage.resolve(requestBuilder.WakelockPlusApi);
            if (httpUrlResolve == null) {
                StringBuilder sb2 = new StringBuilder("Malformed URL. Base: ");
                sb2.append(requestBuilder.IsEnabledMessage);
                sb2.append(", Relative: ");
                sb2.append(requestBuilder.WakelockPlusApi);
                throw new IllegalArgumentException(sb2.toString());
            }
        }
        RequestBody contentTypeOverridingRequestBody = requestBuilder.ColorUtils;
        if (contentTypeOverridingRequestBody == null) {
            FormBody.Builder builder2 = requestBuilder.IsEnabledMessageCompanion;
            if (builder2 != null) {
                contentTypeOverridingRequestBody = builder2.build();
            } else {
                MultipartBody.Builder builder3 = requestBuilder.ToggleMessageCompanion;
                if (builder3 != null) {
                    contentTypeOverridingRequestBody = builder3.build();
                } else if (requestBuilder.ToggleMessage) {
                    contentTypeOverridingRequestBody = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = requestBuilder.FlutterError;
        if (mediaType != null) {
            if (contentTypeOverridingRequestBody != null) {
                contentTypeOverridingRequestBody = new RequestBuilder.ContentTypeOverridingRequestBody(contentTypeOverridingRequestBody, mediaType);
            } else {
                requestBuilder.WakelockPlusApiCompanion.add("Content-Type", mediaType.toString());
            }
        }
        okhttp3.Call callNewCall = factory.newCall(requestBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0.url(httpUrlResolve).headers(requestBuilder.WakelockPlusApiCompanion.build()).method(requestBuilder.Messages_gKt, contentTypeOverridingRequestBody).tag(Invocation.class, new Invocation(requestFactory.WakelockPlusApi, arrayList)).build());
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    final Response<T> ColorUtils(okhttp3.Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        okhttp3.Response responseBuild = response.newBuilder().body(new NoContentResponseBody(responseBodyBody.contentType(), responseBodyBody.contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                return Response.ColorUtils(Utils.ColorUtils(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        if (iCode == 204 || iCode == 205) {
            responseBodyBody.close();
            return Response.FlutterError(null, responseBuild);
        }
        ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(responseBodyBody);
        try {
            return Response.FlutterError(this.ToggleMessage.IsEnabledMessageCompanion(exceptionCatchingResponseBody), responseBuild);
        } catch (RuntimeException e) {
            IOException iOException = exceptionCatchingResponseBody.ColorUtilsCompanion;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // retrofit2.Call
    public final void FlutterError() {
        okhttp3.Call call;
        this.IsEnabledMessageCompanion = true;
        synchronized (this) {
            call = this.WakelockPlusApiCompanion;
        }
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    @Override // retrofit2.Call
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion() {
        /*
            r2 = this;
            boolean r0 = r2.IsEnabledMessageCompanion
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            monitor-enter(r2)
            okhttp3.Call r0 = r2.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L12
            boolean r0 = r0.isCanceled()     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L12
            goto L13
        L12:
            r1 = 0
        L13:
            monitor-exit(r2)
            return r1
        L15:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.ColorUtilsCompanion():boolean");
    }

    static final class NoContentResponseBody extends ResponseBody {
        private final long IsEnabledMessage;

        @Nullable
        private final MediaType IsEnabledMessageCompanion;

        NoContentResponseBody(@Nullable MediaType mediaType, long j) {
            this.IsEnabledMessageCompanion = mediaType;
            this.IsEnabledMessage = j;
        }

        @Override // okhttp3.ResponseBody
        public final BufferedSource source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            return this.IsEnabledMessage;
        }
    }

    static final class ExceptionCatchingResponseBody extends ResponseBody {

        @Nullable
        IOException ColorUtilsCompanion;
        private final ResponseBody FlutterError;
        private final BufferedSource IsEnabledMessageCompanion;

        ExceptionCatchingResponseBody(ResponseBody responseBody) {
            this.FlutterError = responseBody;
            this.IsEnabledMessageCompanion = Okio.IsEnabledMessage(new ForwardingSource(responseBody.source()) { // from class: retrofit2.OkHttpCall.ExceptionCatchingResponseBody.1
                @Override // okio.ForwardingSource, okio.Source
                public long read(Buffer buffer, long j) throws IOException {
                    try {
                        return super.read(buffer, j);
                    } catch (IOException e) {
                        ExceptionCatchingResponseBody.this.ColorUtilsCompanion = e;
                        throw e;
                    }
                }
            });
        }

        @Override // okhttp3.ResponseBody
        public final MediaType contentType() {
            return this.FlutterError.contentType();
        }

        @Override // okhttp3.ResponseBody
        public final long contentLength() {
            return this.FlutterError.contentLength();
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.FlutterError.close();
        }

        @Override // okhttp3.ResponseBody
        public final BufferedSource source() {
            return this.IsEnabledMessageCompanion;
        }
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return new OkHttpCall(this.WakelockPlusApi, this.IsEnabledMessage, this.FlutterError, this.ToggleMessage);
    }

    @Override // retrofit2.Call
    public final /* synthetic */ Call IsEnabledMessage() {
        return new OkHttpCall(this.WakelockPlusApi, this.IsEnabledMessage, this.FlutterError, this.ToggleMessage);
    }
}
