package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import javax.annotation.Nullable;
import kotlin.coroutines.Continuation;
import okhttp3.Call;
import okhttp3.ResponseBody;
import retrofit2.Utils;

/* JADX INFO: loaded from: classes5.dex */
abstract class HttpServiceMethod<ResponseT, ReturnT> extends ServiceMethod<ReturnT> {
    private final Converter<ResponseBody, ResponseT> ColorUtils;
    private final Call.Factory ColorUtilsCompanion;
    private final RequestFactory IsEnabledMessageCompanion;

    @Nullable
    protected abstract ReturnT IsEnabledMessageCompanion(Call<ResponseT> call, Object[] objArr);

    static <ResponseT, ReturnT> HttpServiceMethod<ResponseT, ReturnT> ColorUtilsCompanion(Retrofit retrofit, Method method, RequestFactory requestFactory) {
        Type genericReturnType;
        boolean z;
        boolean z2 = requestFactory.WakelockPlusApiCompanion;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeIsEnabledMessage = Utils.IsEnabledMessage((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (Utils.IsEnabledMessage(typeIsEnabledMessage) == Response.class && (typeIsEnabledMessage instanceof ParameterizedType)) {
                typeIsEnabledMessage = Utils.ColorUtilsCompanion(0, (ParameterizedType) typeIsEnabledMessage);
                z = true;
            } else {
                z = false;
            }
            genericReturnType = new Utils.ParameterizedTypeImpl(null, Call.class, typeIsEnabledMessage);
            annotations = SkipCallbackExecutorImpl.ColorUtilsCompanion(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z = false;
        }
        CallAdapter callAdapterColorUtilsCompanion = ColorUtilsCompanion(retrofit, method, genericReturnType, annotations);
        Type typeIsEnabledMessageCompanion = callAdapterColorUtilsCompanion.IsEnabledMessageCompanion();
        if (typeIsEnabledMessageCompanion == okhttp3.Response.class) {
            StringBuilder sb = new StringBuilder("'");
            sb.append(Utils.IsEnabledMessage(typeIsEnabledMessageCompanion).getName());
            sb.append("' is not a valid response body type. Did you mean ResponseBody?");
            throw Utils.IsEnabledMessage(method, sb.toString(), new Object[0]);
        }
        if (typeIsEnabledMessageCompanion == Response.class) {
            throw Utils.IsEnabledMessage(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (requestFactory.IsEnabledMessageCompanion.equals("HEAD") && !Void.class.equals(typeIsEnabledMessageCompanion)) {
            throw Utils.IsEnabledMessage(method, "HEAD method must use Void as response type.", new Object[0]);
        }
        Converter converterIsEnabledMessage = IsEnabledMessage(retrofit, method, typeIsEnabledMessageCompanion);
        Call.Factory factory = retrofit.ColorUtilsCompanion;
        if (!z2) {
            return new CallAdapted(requestFactory, factory, converterIsEnabledMessage, callAdapterColorUtilsCompanion);
        }
        if (z) {
            return new SuspendForResponse(requestFactory, factory, converterIsEnabledMessage, callAdapterColorUtilsCompanion);
        }
        return new SuspendForBody(requestFactory, factory, converterIsEnabledMessage, callAdapterColorUtilsCompanion);
    }

    private static <ResponseT> Converter<ResponseBody, ResponseT> IsEnabledMessage(Retrofit retrofit, Method method, Type type) {
        try {
            return retrofit.ColorUtilsCompanion(null, type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw Utils.ColorUtils(method, e, "Unable to create converter for %s", type);
        }
    }

    HttpServiceMethod(RequestFactory requestFactory, Call.Factory factory, Converter<ResponseBody, ResponseT> converter) {
        this.IsEnabledMessageCompanion = requestFactory;
        this.ColorUtilsCompanion = factory;
        this.ColorUtils = converter;
    }

    @Override // retrofit2.ServiceMethod
    @Nullable
    final ReturnT ColorUtilsCompanion(Object[] objArr) {
        return IsEnabledMessageCompanion(new OkHttpCall(this.IsEnabledMessageCompanion, objArr, this.ColorUtilsCompanion, this.ColorUtils), objArr);
    }

    static final class CallAdapted<ResponseT, ReturnT> extends HttpServiceMethod<ResponseT, ReturnT> {
        private final CallAdapter<ResponseT, ReturnT> ColorUtils;

        CallAdapted(RequestFactory requestFactory, Call.Factory factory, Converter<ResponseBody, ResponseT> converter, CallAdapter<ResponseT, ReturnT> callAdapter) {
            super(requestFactory, factory, converter);
            this.ColorUtils = callAdapter;
        }

        @Override // retrofit2.HttpServiceMethod
        protected final ReturnT IsEnabledMessageCompanion(Call<ResponseT> call, Object[] objArr) {
            return this.ColorUtils.IsEnabledMessage(call);
        }
    }

    static final class SuspendForResponse<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
        private final CallAdapter<ResponseT, Call<ResponseT>> ColorUtilsCompanion;

        SuspendForResponse(RequestFactory requestFactory, Call.Factory factory, Converter<ResponseBody, ResponseT> converter, CallAdapter<ResponseT, Call<ResponseT>> callAdapter) {
            super(requestFactory, factory, converter);
            this.ColorUtilsCompanion = callAdapter;
        }

        @Override // retrofit2.HttpServiceMethod
        protected final Object IsEnabledMessageCompanion(Call<ResponseT> call, Object[] objArr) {
            Call<ResponseT> callIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(call);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.ColorUtils(callIsEnabledMessage, continuation);
            } catch (Exception e) {
                return KotlinExtensions.IsEnabledMessageCompanion(e, (Continuation<?>) continuation);
            }
        }
    }

    static final class SuspendForBody<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
        private final CallAdapter<ResponseT, Call<ResponseT>> ColorUtils;
        private final boolean FlutterError;

        SuspendForBody(RequestFactory requestFactory, Call.Factory factory, Converter<ResponseBody, ResponseT> converter, CallAdapter<ResponseT, Call<ResponseT>> callAdapter) {
            super(requestFactory, factory, converter);
            this.ColorUtils = callAdapter;
            this.FlutterError = false;
        }

        @Override // retrofit2.HttpServiceMethod
        protected final Object IsEnabledMessageCompanion(Call<ResponseT> call, Object[] objArr) {
            Call<ResponseT> callIsEnabledMessage = this.ColorUtils.IsEnabledMessage(call);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                if (this.FlutterError) {
                    return KotlinExtensions.IsEnabledMessage(callIsEnabledMessage, continuation);
                }
                return KotlinExtensions.IsEnabledMessageCompanion(callIsEnabledMessage, continuation);
            } catch (Exception e) {
                return KotlinExtensions.IsEnabledMessageCompanion(e, (Continuation<?>) continuation);
            }
        }
    }

    private static <ResponseT, ReturnT> CallAdapter<ResponseT, ReturnT> ColorUtilsCompanion(Retrofit retrofit, Method method, Type type, Annotation[] annotationArr) {
        try {
            Objects.requireNonNull(type, "returnType == null");
            Objects.requireNonNull(annotationArr, "annotations == null");
            int iIndexOf = retrofit.IsEnabledMessageCompanion.indexOf(null) + 1;
            int size = retrofit.IsEnabledMessageCompanion.size();
            for (int i = iIndexOf; i < size; i++) {
                CallAdapter<ResponseT, ReturnT> callAdapter = (CallAdapter<ResponseT, ReturnT>) retrofit.IsEnabledMessageCompanion.get(i).ColorUtilsCompanion(type, annotationArr, retrofit);
                if (callAdapter != null) {
                    return callAdapter;
                }
            }
            StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
            sb.append(type);
            sb.append(".\n");
            sb.append("  Tried:");
            int size2 = retrofit.IsEnabledMessageCompanion.size();
            while (iIndexOf < size2) {
                sb.append("\n   * ");
                sb.append(retrofit.IsEnabledMessageCompanion.get(iIndexOf).getClass().getName());
                iIndexOf++;
            }
            throw new IllegalArgumentException(sb.toString());
        } catch (RuntimeException e) {
            throw Utils.ColorUtils(method, e, "Unable to create call adapter for %s", type);
        }
    }
}
