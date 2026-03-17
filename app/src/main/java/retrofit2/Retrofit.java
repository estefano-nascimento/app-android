package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.BuiltInConverters;
import retrofit2.CallAdapter;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes.dex */
public final class Retrofit {

    @Nullable
    final Executor ColorUtils;
    final Call.Factory ColorUtilsCompanion;
    final List<Converter.Factory> FlutterError;
    final HttpUrl IsEnabledMessage;
    final List<CallAdapter.Factory> IsEnabledMessageCompanion;
    final boolean Messages_gKt;
    private final Map<Method, ServiceMethod<?>> WakelockPlusApiCompanion = new ConcurrentHashMap();

    Retrofit(Call.Factory factory, HttpUrl httpUrl, List<Converter.Factory> list, List<CallAdapter.Factory> list2, @Nullable Executor executor, boolean z) {
        this.ColorUtilsCompanion = factory;
        this.IsEnabledMessage = httpUrl;
        this.FlutterError = list;
        this.IsEnabledMessageCompanion = list2;
        this.ColorUtils = executor;
        this.Messages_gKt = z;
    }

    public final <T> T IsEnabledMessage(final Class<T> cls) {
        IsEnabledMessageCompanion(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: retrofit2.Retrofit.1
            private final Platform ColorUtils = Platform.ColorUtilsCompanion();
            private final Object[] IsEnabledMessage = new Object[0];

            @Override // java.lang.reflect.InvocationHandler
            @Nullable
            public Object invoke(Object obj, Method method, @Nullable Object[] objArr) throws Throwable {
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (objArr == null) {
                    objArr = this.IsEnabledMessage;
                }
                if (this.ColorUtils.IsEnabledMessageCompanion && method.isDefault()) {
                    return this.ColorUtils.ColorUtilsCompanion(method, cls, obj, objArr);
                }
                return Retrofit.this.FlutterError(method).ColorUtilsCompanion(objArr);
            }
        });
    }

    private void IsEnabledMessageCompanion(Class<?> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<?> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls2.getName());
                if (cls2 != cls) {
                    sb.append(" which is an interface of ");
                    sb.append(cls.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.Messages_gKt) {
            Platform platformColorUtilsCompanion = Platform.ColorUtilsCompanion();
            for (Method method : cls.getDeclaredMethods()) {
                if ((!platformColorUtilsCompanion.IsEnabledMessageCompanion || !method.isDefault()) && !Modifier.isStatic(method.getModifiers())) {
                    FlutterError(method);
                }
            }
        }
    }

    final ServiceMethod<?> FlutterError(Method method) {
        ServiceMethod<?> serviceMethodColorUtilsCompanion;
        ServiceMethod<?> serviceMethod = this.WakelockPlusApiCompanion.get(method);
        if (serviceMethod != null) {
            return serviceMethod;
        }
        synchronized (this.WakelockPlusApiCompanion) {
            serviceMethodColorUtilsCompanion = this.WakelockPlusApiCompanion.get(method);
            if (serviceMethodColorUtilsCompanion == null) {
                serviceMethodColorUtilsCompanion = ServiceMethod.ColorUtilsCompanion(this, method);
                this.WakelockPlusApiCompanion.put(method, serviceMethodColorUtilsCompanion);
            }
        }
        return serviceMethodColorUtilsCompanion;
    }

    public final <T> Converter<T, RequestBody> IsEnabledMessageCompanion(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.FlutterError.indexOf(null) + 1;
        int size = this.FlutterError.size();
        for (int i = iIndexOf; i < size; i++) {
            Converter<T, RequestBody> converter = (Converter<T, RequestBody>) this.FlutterError.get(i).ColorUtilsCompanion(type, annotationArr);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = this.FlutterError.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.FlutterError.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> Converter<ResponseBody, T> ColorUtilsCompanion(@Nullable Converter.Factory factory, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.FlutterError.indexOf(factory) + 1;
        int size = this.FlutterError.size();
        for (int i = iIndexOf; i < size; i++) {
            Converter<ResponseBody, T> converter = (Converter<ResponseBody, T>) this.FlutterError.get(i).ColorUtilsCompanion(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.FlutterError.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.FlutterError.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.FlutterError.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> Converter<T, String> IsEnabledMessage(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.FlutterError.size();
        for (int i = 0; i < size; i++) {
            this.FlutterError.get(i);
        }
        return BuiltInConverters.ToStringConverter.ColorUtilsCompanion;
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Builder {
        public final List<CallAdapter.Factory> ColorUtils;

        @Nullable
        public Call.Factory ColorUtilsCompanion;

        @Nullable
        private HttpUrl FlutterError;

        @Nullable
        private Executor IsEnabledMessage;
        public final List<Converter.Factory> IsEnabledMessageCompanion;
        private boolean Messages_gKt;
        private final Platform WakelockPlusApi;

        private Builder(Platform platform) {
            this.IsEnabledMessageCompanion = new ArrayList();
            this.ColorUtils = new ArrayList();
            this.WakelockPlusApi = platform;
        }

        public Builder() {
            this(Platform.ColorUtilsCompanion());
        }

        public Builder(Retrofit retrofit) {
            this.IsEnabledMessageCompanion = new ArrayList();
            this.ColorUtils = new ArrayList();
            Platform platformColorUtilsCompanion = Platform.ColorUtilsCompanion();
            this.WakelockPlusApi = platformColorUtilsCompanion;
            this.ColorUtilsCompanion = retrofit.ColorUtilsCompanion;
            this.FlutterError = retrofit.IsEnabledMessage;
            int size = retrofit.FlutterError.size();
            boolean z = platformColorUtilsCompanion.IsEnabledMessageCompanion;
            for (int i = 1; i < size - (z ? 1 : 0); i++) {
                this.IsEnabledMessageCompanion.add(retrofit.FlutterError.get(i));
            }
            int size2 = retrofit.IsEnabledMessageCompanion.size();
            int i2 = this.WakelockPlusApi.IsEnabledMessageCompanion ? 2 : 1;
            for (int i3 = 0; i3 < size2 - i2; i3++) {
                this.ColorUtils.add(retrofit.IsEnabledMessageCompanion.get(i3));
            }
            this.IsEnabledMessage = retrofit.ColorUtils;
            this.Messages_gKt = retrofit.Messages_gKt;
        }

        public final Builder IsEnabledMessage(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            if ("".equals(httpUrl.pathSegments().get(r0.size() - 1))) {
                this.FlutterError = httpUrl;
                return this;
            }
            StringBuilder sb = new StringBuilder("baseUrl must end in /: ");
            sb.append(httpUrl);
            throw new IllegalArgumentException(sb.toString());
        }

        public final Retrofit ColorUtilsCompanion() {
            if (this.FlutterError == null) {
                throw new IllegalStateException("Base URL required.");
            }
            Call.Factory okHttpClient = this.ColorUtilsCompanion;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            Call.Factory factory = okHttpClient;
            Executor executorIsEnabledMessage = this.IsEnabledMessage;
            if (executorIsEnabledMessage == null) {
                executorIsEnabledMessage = this.WakelockPlusApi.IsEnabledMessage();
            }
            Executor executor = executorIsEnabledMessage;
            ArrayList arrayList = new ArrayList(this.ColorUtils);
            arrayList.addAll(this.WakelockPlusApi.FlutterError(executor));
            ArrayList arrayList2 = new ArrayList(this.IsEnabledMessageCompanion.size() + 1 + (this.WakelockPlusApi.IsEnabledMessageCompanion ? 1 : 0));
            arrayList2.add(new BuiltInConverters());
            arrayList2.addAll(this.IsEnabledMessageCompanion);
            arrayList2.addAll(this.WakelockPlusApi.IsEnabledMessageCompanion ? Collections.singletonList(OptionalConverterFactory.IsEnabledMessage) : Collections.emptyList());
            return new Retrofit(factory, this.FlutterError, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.Messages_gKt);
        }
    }
}
