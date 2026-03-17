package retrofit2;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import kotlin.coroutines.Continuation;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import retrofit2.ParameterHandler;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.QueryName;
import retrofit2.http.Tag;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
final class RequestFactory {

    @Nullable
    final MediaType ColorUtils;

    @Nullable
    final Headers ColorUtilsCompanion;
    final HttpUrl FlutterError;
    final boolean IsEnabledMessage;
    final String IsEnabledMessageCompanion;
    final boolean Messages_gKt;
    final boolean ToggleMessage;
    final ParameterHandler<?>[] ToggleMessageCompanion;
    final Method WakelockPlusApi;
    final boolean WakelockPlusApiCompanion;

    @Nullable
    final String WakelockPlusApiCompanioncodec2;

    static RequestFactory FlutterError(Retrofit retrofit, Method method) {
        Builder builder = new Builder(retrofit, method);
        for (Annotation annotation : builder._BOUNDARY) {
            if (annotation instanceof DELETE) {
                builder.ColorUtils("DELETE", ((DELETE) annotation).ColorUtilsCompanion(), false);
            } else if (annotation instanceof GET) {
                builder.ColorUtils("GET", ((GET) annotation).ColorUtilsCompanion(), false);
            } else if (annotation instanceof HEAD) {
                builder.ColorUtils("HEAD", ((HEAD) annotation).ColorUtilsCompanion(), false);
            } else if (annotation instanceof PATCH) {
                builder.ColorUtils("PATCH", ((PATCH) annotation).IsEnabledMessage(), true);
            } else if (annotation instanceof POST) {
                builder.ColorUtils("POST", ((POST) annotation).ColorUtilsCompanion(), true);
            } else if (annotation instanceof PUT) {
                builder.ColorUtils("PUT", ((PUT) annotation).FlutterError(), true);
            } else if (annotation instanceof OPTIONS) {
                builder.ColorUtils("OPTIONS", ((OPTIONS) annotation).ColorUtils(), false);
            } else if (annotation instanceof HTTP) {
                HTTP http = (HTTP) annotation;
                builder.ColorUtils(http.IsEnabledMessageCompanion(), http.IsEnabledMessage(), http.ColorUtilsCompanion());
            } else if (annotation instanceof retrofit2.http.Headers) {
                String[] strArrFlutterError = ((retrofit2.http.Headers) annotation).FlutterError();
                if (strArrFlutterError.length == 0) {
                    throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "@Headers annotation is empty.", new Object[0]);
                }
                builder.WakelockPlusApiCodec = builder.FlutterError(strArrFlutterError);
            } else if (annotation instanceof Multipart) {
                if (builder.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "Only one encoding annotation is allowed.", new Object[0]);
                }
                builder.WakelockPlusApiCompanioncodec2 = true;
            } else if (!(annotation instanceof FormUrlEncoded)) {
                continue;
            } else {
                if (builder.WakelockPlusApiCompanioncodec2) {
                    throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "Only one encoding annotation is allowed.", new Object[0]);
                }
                builder.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            }
        }
        if (builder.ArtificialStackFrames == null) {
            throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }
        if (!builder.WakelockPlusApi) {
            if (builder.WakelockPlusApiCompanioncodec2) {
                throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
            }
            if (builder.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
            }
        }
        int length = builder._CREATION.length;
        builder.CoroutineDebuggingKt = new ParameterHandler[length];
        int i = 0;
        while (i < length) {
            builder.CoroutineDebuggingKt[i] = builder.IsEnabledMessage(i, builder.ICustomTabsCallbackDefault[i], builder._CREATION[i], i == length + (-1));
            i++;
        }
        if (builder.ICustomTabsCallback_Parcel == null && !builder.Messages_gKt) {
            throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "Missing either @%s URL or @Url parameter.", builder.ArtificialStackFrames);
        }
        boolean z = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (!z && !builder.WakelockPlusApiCompanioncodec2 && !builder.WakelockPlusApi && builder.ColorUtils) {
            throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "Non-body HTTP method cannot contain @Body.", new Object[0]);
        }
        if (z && !builder.IsEnabledMessage) {
            throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "Form-encoded method must contain at least one @Field.", new Object[0]);
        }
        if (builder.WakelockPlusApiCompanioncodec2 && !builder.IsEnabledMessageCompanion) {
            throw Utils.IsEnabledMessage(builder.ICustomTabsCallback, "Multipart method must contain at least one @Part.", new Object[0]);
        }
        return new RequestFactory(builder);
    }

    private RequestFactory(Builder builder) {
        this.WakelockPlusApi = builder.ICustomTabsCallback;
        this.FlutterError = builder.ICustomTabsService.IsEnabledMessage;
        this.IsEnabledMessageCompanion = builder.ArtificialStackFrames;
        this.WakelockPlusApiCompanioncodec2 = builder.ICustomTabsCallback_Parcel;
        this.ColorUtilsCompanion = builder.WakelockPlusApiCodec;
        this.ColorUtils = builder.ColorUtilsCompanion;
        this.IsEnabledMessage = builder.WakelockPlusApi;
        this.ToggleMessage = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.Messages_gKt = builder.WakelockPlusApiCompanioncodec2;
        this.ToggleMessageCompanion = builder.CoroutineDebuggingKt;
        this.WakelockPlusApiCompanion = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    static final class Builder {
        private static final Pattern ICustomTabsCallbackStubProxy = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        private static final Pattern ICustomTabsServiceDefault = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        @Nullable
        String ArtificialStackFrames;
        boolean ColorUtils;

        @Nullable
        MediaType ColorUtilsCompanion;

        @Nullable
        ParameterHandler<?>[] CoroutineDebuggingKt;
        boolean FlutterError;
        final Method ICustomTabsCallback;
        final Type[] ICustomTabsCallbackDefault;

        @Nullable
        Set<String> ICustomTabsCallbackStub;

        @Nullable
        String ICustomTabsCallback_Parcel;
        final Retrofit ICustomTabsService;
        boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        boolean Messages_gKt;
        boolean ToggleMessage;
        boolean ToggleMessageCompanion;
        boolean WakelockPlusApi;

        @Nullable
        Headers WakelockPlusApiCodec;
        boolean WakelockPlusApiCompanion;
        boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
        boolean WakelockPlusApiCompanioncodec2;
        final Annotation[] _BOUNDARY;
        final Annotation[][] _CREATION;

        Builder(Retrofit retrofit, Method method) {
            this.ICustomTabsService = retrofit;
            this.ICustomTabsCallback = method;
            this._BOUNDARY = method.getAnnotations();
            this.ICustomTabsCallbackDefault = method.getGenericParameterTypes();
            this._CREATION = method.getParameterAnnotations();
        }

        final void ColorUtils(String str, String str2, boolean z) {
            String str3 = this.ArtificialStackFrames;
            if (str3 != null) {
                throw Utils.IsEnabledMessage(this.ICustomTabsCallback, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.ArtificialStackFrames = str;
            this.WakelockPlusApi = z;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (ICustomTabsCallbackStubProxy.matcher(strSubstring).find()) {
                    throw Utils.IsEnabledMessage(this.ICustomTabsCallback, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.ICustomTabsCallback_Parcel = str2;
            this.ICustomTabsCallbackStub = IsEnabledMessageCompanion(str2);
        }

        final Headers FlutterError(String[] strArr) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw Utils.IsEnabledMessage(this.ICustomTabsCallback, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.ColorUtilsCompanion = MediaType.get(strTrim);
                    } catch (IllegalArgumentException e) {
                        throw Utils.ColorUtils(this.ICustomTabsCallback, e, "Malformed content type: %s", strTrim);
                    }
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        @Nullable
        final ParameterHandler<?> IsEnabledMessage(int i, Type type, @Nullable Annotation[] annotationArr, boolean z) {
            ParameterHandler<?> parameterHandler;
            if (annotationArr != null) {
                parameterHandler = null;
                for (Annotation annotation : annotationArr) {
                    ParameterHandler<?> parameterHandlerColorUtils = ColorUtils(i, type, annotationArr, annotation);
                    if (parameterHandlerColorUtils != null) {
                        if (parameterHandler != null) {
                            throw Utils.FlutterError(this.ICustomTabsCallback, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        parameterHandler = parameterHandlerColorUtils;
                    }
                }
            } else {
                parameterHandler = null;
            }
            if (parameterHandler != null) {
                return parameterHandler;
            }
            if (z) {
                try {
                    if (Utils.IsEnabledMessage(type) == Continuation.class) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw Utils.FlutterError(this.ICustomTabsCallback, i, "No Retrofit annotation found.", new Object[0]);
        }

        @Nullable
        private ParameterHandler<?> ColorUtils(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof Url) {
                ColorUtilsCompanion(i, type);
                if (this.Messages_gKt) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.FlutterError) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.ToggleMessage) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.WakelockPlusApiCompanion) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.ToggleMessageCompanion) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.ICustomTabsCallback_Parcel != null) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Url cannot be used with @%s URL", this.ArtificialStackFrames);
                }
                this.Messages_gKt = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new ParameterHandler.RelativeUrl(this.ICustomTabsCallback, i);
                }
                throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof Path) {
                ColorUtilsCompanion(i, type);
                if (this.ToggleMessage) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.WakelockPlusApiCompanion) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.ToggleMessageCompanion) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.Messages_gKt) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.ICustomTabsCallback_Parcel == null) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Path can only be used with relative url on @%s", this.ArtificialStackFrames);
                }
                this.FlutterError = true;
                Path path = (Path) annotation;
                String strIsEnabledMessageCompanion = path.IsEnabledMessageCompanion();
                if (!ICustomTabsServiceDefault.matcher(strIsEnabledMessageCompanion).matches()) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Path parameter name must match %s. Found: %s", ICustomTabsCallbackStubProxy.pattern(), strIsEnabledMessageCompanion);
                }
                if (this.ICustomTabsCallbackStub.contains(strIsEnabledMessageCompanion)) {
                    return new ParameterHandler.Path(this.ICustomTabsCallback, i, strIsEnabledMessageCompanion, this.ICustomTabsService.IsEnabledMessage(type, annotationArr), path.FlutterError());
                }
                throw Utils.FlutterError(this.ICustomTabsCallback, i, "URL \"%s\" does not contain \"{%s}\".", this.ICustomTabsCallback_Parcel, strIsEnabledMessageCompanion);
            }
            if (annotation instanceof Query) {
                ColorUtilsCompanion(i, type);
                Query query = (Query) annotation;
                String strColorUtils = query.ColorUtils();
                boolean zIsEnabledMessage = query.IsEnabledMessage();
                Class<?> clsIsEnabledMessage = Utils.IsEnabledMessage(type);
                this.ToggleMessage = true;
                if (Iterable.class.isAssignableFrom(clsIsEnabledMessage)) {
                    if (!(type instanceof ParameterizedType)) {
                        Method method = this.ICustomTabsCallback;
                        StringBuilder sb = new StringBuilder();
                        sb.append(clsIsEnabledMessage.getSimpleName());
                        sb.append(" must include generic type (e.g., ");
                        sb.append(clsIsEnabledMessage.getSimpleName());
                        sb.append("<String>)");
                        throw Utils.FlutterError(method, i, sb.toString(), new Object[0]);
                    }
                    return new ParameterHandler<Iterable<T>>() { // from class: retrofit2.ParameterHandler.1
                        AnonymousClass1() {
                        }

                        @Override // retrofit2.ParameterHandler
                        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                            Iterable iterable = (Iterable) obj;
                            if (iterable != null) {
                                Iterator<T> it = iterable.iterator();
                                while (it.hasNext()) {
                                    ParameterHandler.this.IsEnabledMessage(requestBuilder, it.next());
                                }
                            }
                        }
                    };
                }
                if (!clsIsEnabledMessage.isArray()) {
                    return new ParameterHandler.Query(strColorUtils, this.ICustomTabsService.IsEnabledMessage(type, annotationArr), zIsEnabledMessage);
                }
                return new ParameterHandler<Object>() { // from class: retrofit2.ParameterHandler.2
                    AnonymousClass2() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // retrofit2.ParameterHandler
                    final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                        if (obj == null) {
                            return;
                        }
                        int length = Array.getLength(obj);
                        for (int i2 = 0; i2 < length; i2++) {
                            ParameterHandler.this.IsEnabledMessage(requestBuilder, Array.get(obj, i2));
                        }
                    }
                };
            }
            if (annotation instanceof QueryName) {
                ColorUtilsCompanion(i, type);
                boolean zFlutterError = ((QueryName) annotation).FlutterError();
                Class<?> clsIsEnabledMessage2 = Utils.IsEnabledMessage(type);
                this.WakelockPlusApiCompanion = true;
                if (Iterable.class.isAssignableFrom(clsIsEnabledMessage2)) {
                    if (!(type instanceof ParameterizedType)) {
                        Method method2 = this.ICustomTabsCallback;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(clsIsEnabledMessage2.getSimpleName());
                        sb2.append(" must include generic type (e.g., ");
                        sb2.append(clsIsEnabledMessage2.getSimpleName());
                        sb2.append("<String>)");
                        throw Utils.FlutterError(method2, i, sb2.toString(), new Object[0]);
                    }
                    return new ParameterHandler<Iterable<T>>() { // from class: retrofit2.ParameterHandler.1
                        AnonymousClass1() {
                        }

                        @Override // retrofit2.ParameterHandler
                        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                            Iterable iterable = (Iterable) obj;
                            if (iterable != null) {
                                Iterator<T> it = iterable.iterator();
                                while (it.hasNext()) {
                                    ParameterHandler.this.IsEnabledMessage(requestBuilder, it.next());
                                }
                            }
                        }
                    };
                }
                if (!clsIsEnabledMessage2.isArray()) {
                    return new ParameterHandler.QueryName(this.ICustomTabsService.IsEnabledMessage(type, annotationArr), zFlutterError);
                }
                return new ParameterHandler<Object>() { // from class: retrofit2.ParameterHandler.2
                    AnonymousClass2() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // retrofit2.ParameterHandler
                    final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                        if (obj == null) {
                            return;
                        }
                        int length = Array.getLength(obj);
                        for (int i2 = 0; i2 < length; i2++) {
                            ParameterHandler.this.IsEnabledMessage(requestBuilder, Array.get(obj, i2));
                        }
                    }
                };
            }
            if (annotation instanceof QueryMap) {
                ColorUtilsCompanion(i, type);
                Class<?> clsIsEnabledMessage3 = Utils.IsEnabledMessage(type);
                this.ToggleMessageCompanion = true;
                if (!Map.class.isAssignableFrom(clsIsEnabledMessage3)) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeColorUtils = Utils.ColorUtils(type, clsIsEnabledMessage3, Map.class);
                if (!(typeColorUtils instanceof ParameterizedType)) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeColorUtils;
                Type typeColorUtilsCompanion = Utils.ColorUtilsCompanion(0, parameterizedType);
                if (String.class != typeColorUtilsCompanion) {
                    Method method3 = this.ICustomTabsCallback;
                    StringBuilder sb3 = new StringBuilder("@QueryMap keys must be of type String: ");
                    sb3.append(typeColorUtilsCompanion);
                    throw Utils.FlutterError(method3, i, sb3.toString(), new Object[0]);
                }
                return new ParameterHandler.QueryMap(this.ICustomTabsCallback, i, this.ICustomTabsService.IsEnabledMessage(Utils.ColorUtilsCompanion(1, parameterizedType), annotationArr), ((QueryMap) annotation).ColorUtils());
            }
            if (annotation instanceof Header) {
                ColorUtilsCompanion(i, type);
                String strIsEnabledMessageCompanion2 = ((Header) annotation).IsEnabledMessageCompanion();
                Class<?> clsIsEnabledMessage4 = Utils.IsEnabledMessage(type);
                if (Iterable.class.isAssignableFrom(clsIsEnabledMessage4)) {
                    if (!(type instanceof ParameterizedType)) {
                        Method method4 = this.ICustomTabsCallback;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(clsIsEnabledMessage4.getSimpleName());
                        sb4.append(" must include generic type (e.g., ");
                        sb4.append(clsIsEnabledMessage4.getSimpleName());
                        sb4.append("<String>)");
                        throw Utils.FlutterError(method4, i, sb4.toString(), new Object[0]);
                    }
                    return new ParameterHandler<Iterable<T>>() { // from class: retrofit2.ParameterHandler.1
                        AnonymousClass1() {
                        }

                        @Override // retrofit2.ParameterHandler
                        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                            Iterable iterable = (Iterable) obj;
                            if (iterable != null) {
                                Iterator<T> it = iterable.iterator();
                                while (it.hasNext()) {
                                    ParameterHandler.this.IsEnabledMessage(requestBuilder, it.next());
                                }
                            }
                        }
                    };
                }
                if (!clsIsEnabledMessage4.isArray()) {
                    return new ParameterHandler.Header(strIsEnabledMessageCompanion2, this.ICustomTabsService.IsEnabledMessage(type, annotationArr));
                }
                return new ParameterHandler<Object>() { // from class: retrofit2.ParameterHandler.2
                    AnonymousClass2() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // retrofit2.ParameterHandler
                    final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                        if (obj == null) {
                            return;
                        }
                        int length = Array.getLength(obj);
                        for (int i2 = 0; i2 < length; i2++) {
                            ParameterHandler.this.IsEnabledMessage(requestBuilder, Array.get(obj, i2));
                        }
                    }
                };
            }
            if (annotation instanceof HeaderMap) {
                if (type == Headers.class) {
                    return new ParameterHandler.Headers(this.ICustomTabsCallback, i);
                }
                ColorUtilsCompanion(i, type);
                Class<?> clsIsEnabledMessage5 = Utils.IsEnabledMessage(type);
                if (!Map.class.isAssignableFrom(clsIsEnabledMessage5)) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeColorUtils2 = Utils.ColorUtils(type, clsIsEnabledMessage5, Map.class);
                if (!(typeColorUtils2 instanceof ParameterizedType)) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeColorUtils2;
                Type typeColorUtilsCompanion2 = Utils.ColorUtilsCompanion(0, parameterizedType2);
                if (String.class != typeColorUtilsCompanion2) {
                    Method method5 = this.ICustomTabsCallback;
                    StringBuilder sb5 = new StringBuilder("@HeaderMap keys must be of type String: ");
                    sb5.append(typeColorUtilsCompanion2);
                    throw Utils.FlutterError(method5, i, sb5.toString(), new Object[0]);
                }
                return new ParameterHandler.HeaderMap(this.ICustomTabsCallback, i, this.ICustomTabsService.IsEnabledMessage(Utils.ColorUtilsCompanion(1, parameterizedType2), annotationArr));
            }
            if (annotation instanceof Field) {
                ColorUtilsCompanion(i, type);
                if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                Field field = (Field) annotation;
                String strIsEnabledMessageCompanion3 = field.IsEnabledMessageCompanion();
                boolean zColorUtilsCompanion = field.ColorUtilsCompanion();
                this.IsEnabledMessage = true;
                Class<?> clsIsEnabledMessage6 = Utils.IsEnabledMessage(type);
                if (Iterable.class.isAssignableFrom(clsIsEnabledMessage6)) {
                    if (!(type instanceof ParameterizedType)) {
                        Method method6 = this.ICustomTabsCallback;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(clsIsEnabledMessage6.getSimpleName());
                        sb6.append(" must include generic type (e.g., ");
                        sb6.append(clsIsEnabledMessage6.getSimpleName());
                        sb6.append("<String>)");
                        throw Utils.FlutterError(method6, i, sb6.toString(), new Object[0]);
                    }
                    return new ParameterHandler<Iterable<T>>() { // from class: retrofit2.ParameterHandler.1
                        AnonymousClass1() {
                        }

                        @Override // retrofit2.ParameterHandler
                        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                            Iterable iterable = (Iterable) obj;
                            if (iterable != null) {
                                Iterator<T> it = iterable.iterator();
                                while (it.hasNext()) {
                                    ParameterHandler.this.IsEnabledMessage(requestBuilder, it.next());
                                }
                            }
                        }
                    };
                }
                if (!clsIsEnabledMessage6.isArray()) {
                    return new ParameterHandler.Field(strIsEnabledMessageCompanion3, this.ICustomTabsService.IsEnabledMessage(type, annotationArr), zColorUtilsCompanion);
                }
                return new ParameterHandler<Object>() { // from class: retrofit2.ParameterHandler.2
                    AnonymousClass2() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // retrofit2.ParameterHandler
                    final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                        if (obj == null) {
                            return;
                        }
                        int length = Array.getLength(obj);
                        for (int i2 = 0; i2 < length; i2++) {
                            ParameterHandler.this.IsEnabledMessage(requestBuilder, Array.get(obj, i2));
                        }
                    }
                };
            }
            if (annotation instanceof FieldMap) {
                ColorUtilsCompanion(i, type);
                if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsIsEnabledMessage7 = Utils.IsEnabledMessage(type);
                if (!Map.class.isAssignableFrom(clsIsEnabledMessage7)) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeColorUtils3 = Utils.ColorUtils(type, clsIsEnabledMessage7, Map.class);
                if (!(typeColorUtils3 instanceof ParameterizedType)) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeColorUtils3;
                Type typeColorUtilsCompanion3 = Utils.ColorUtilsCompanion(0, parameterizedType3);
                if (String.class != typeColorUtilsCompanion3) {
                    Method method7 = this.ICustomTabsCallback;
                    StringBuilder sb7 = new StringBuilder("@FieldMap keys must be of type String: ");
                    sb7.append(typeColorUtilsCompanion3);
                    throw Utils.FlutterError(method7, i, sb7.toString(), new Object[0]);
                }
                Converter converterIsEnabledMessage = this.ICustomTabsService.IsEnabledMessage(Utils.ColorUtilsCompanion(1, parameterizedType3), annotationArr);
                this.IsEnabledMessage = true;
                return new ParameterHandler.FieldMap(this.ICustomTabsCallback, i, converterIsEnabledMessage, ((FieldMap) annotation).IsEnabledMessageCompanion());
            }
            if (annotation instanceof Part) {
                ColorUtilsCompanion(i, type);
                if (!this.WakelockPlusApiCompanioncodec2) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                Part part = (Part) annotation;
                this.IsEnabledMessageCompanion = true;
                String strIsEnabledMessageCompanion4 = part.IsEnabledMessageCompanion();
                Class<?> clsIsEnabledMessage8 = Utils.IsEnabledMessage(type);
                if (strIsEnabledMessageCompanion4.isEmpty()) {
                    if (Iterable.class.isAssignableFrom(clsIsEnabledMessage8)) {
                        if (!(type instanceof ParameterizedType)) {
                            Method method8 = this.ICustomTabsCallback;
                            StringBuilder sb8 = new StringBuilder();
                            sb8.append(clsIsEnabledMessage8.getSimpleName());
                            sb8.append(" must include generic type (e.g., ");
                            sb8.append(clsIsEnabledMessage8.getSimpleName());
                            sb8.append("<String>)");
                            throw Utils.FlutterError(method8, i, sb8.toString(), new Object[0]);
                        }
                        if (!MultipartBody.Part.class.isAssignableFrom(Utils.IsEnabledMessage(Utils.ColorUtilsCompanion(0, (ParameterizedType) type)))) {
                            throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        return new ParameterHandler<Iterable<T>>() { // from class: retrofit2.ParameterHandler.1
                            AnonymousClass1() {
                            }

                            @Override // retrofit2.ParameterHandler
                            final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                                Iterable iterable = (Iterable) obj;
                                if (iterable != null) {
                                    Iterator<T> it = iterable.iterator();
                                    while (it.hasNext()) {
                                        ParameterHandler.this.IsEnabledMessage(requestBuilder, it.next());
                                    }
                                }
                            }
                        };
                    }
                    if (clsIsEnabledMessage8.isArray()) {
                        if (!MultipartBody.Part.class.isAssignableFrom(clsIsEnabledMessage8.getComponentType())) {
                            throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        return new ParameterHandler<Object>() { // from class: retrofit2.ParameterHandler.2
                            AnonymousClass2() {
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // retrofit2.ParameterHandler
                            final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                                if (obj == null) {
                                    return;
                                }
                                int length = Array.getLength(obj);
                                for (int i2 = 0; i2 < length; i2++) {
                                    ParameterHandler.this.IsEnabledMessage(requestBuilder, Array.get(obj, i2));
                                }
                            }
                        };
                    }
                    if (MultipartBody.Part.class.isAssignableFrom(clsIsEnabledMessage8)) {
                        return ParameterHandler.RawPart.ColorUtils;
                    }
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                }
                StringBuilder sb9 = new StringBuilder("form-data; name=\"");
                sb9.append(strIsEnabledMessageCompanion4);
                sb9.append("\"");
                Headers headersOf = Headers.of(HttpHeaders.CONTENT_DISPOSITION, sb9.toString(), "Content-Transfer-Encoding", part.ColorUtilsCompanion());
                if (Iterable.class.isAssignableFrom(clsIsEnabledMessage8)) {
                    if (!(type instanceof ParameterizedType)) {
                        Method method9 = this.ICustomTabsCallback;
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(clsIsEnabledMessage8.getSimpleName());
                        sb10.append(" must include generic type (e.g., ");
                        sb10.append(clsIsEnabledMessage8.getSimpleName());
                        sb10.append("<String>)");
                        throw Utils.FlutterError(method9, i, sb10.toString(), new Object[0]);
                    }
                    Type typeColorUtilsCompanion4 = Utils.ColorUtilsCompanion(0, (ParameterizedType) type);
                    if (MultipartBody.Part.class.isAssignableFrom(Utils.IsEnabledMessage(typeColorUtilsCompanion4))) {
                        throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new ParameterHandler<Iterable<T>>() { // from class: retrofit2.ParameterHandler.1
                        AnonymousClass1() {
                        }

                        @Override // retrofit2.ParameterHandler
                        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                            Iterable iterable = (Iterable) obj;
                            if (iterable != null) {
                                Iterator<T> it = iterable.iterator();
                                while (it.hasNext()) {
                                    ParameterHandler.this.IsEnabledMessage(requestBuilder, it.next());
                                }
                            }
                        }
                    };
                }
                if (clsIsEnabledMessage8.isArray()) {
                    Class<?> clsIsEnabledMessageCompanion = IsEnabledMessageCompanion(clsIsEnabledMessage8.getComponentType());
                    if (MultipartBody.Part.class.isAssignableFrom(clsIsEnabledMessageCompanion)) {
                        throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new ParameterHandler<Object>() { // from class: retrofit2.ParameterHandler.2
                        AnonymousClass2() {
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // retrofit2.ParameterHandler
                        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
                            if (obj == null) {
                                return;
                            }
                            int length = Array.getLength(obj);
                            for (int i2 = 0; i2 < length; i2++) {
                                ParameterHandler.this.IsEnabledMessage(requestBuilder, Array.get(obj, i2));
                            }
                        }
                    };
                }
                if (MultipartBody.Part.class.isAssignableFrom(clsIsEnabledMessage8)) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new ParameterHandler.Part(this.ICustomTabsCallback, i, headersOf, this.ICustomTabsService.IsEnabledMessageCompanion(type, annotationArr, this._BOUNDARY));
            }
            if (annotation instanceof PartMap) {
                ColorUtilsCompanion(i, type);
                if (!this.WakelockPlusApiCompanioncodec2) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.IsEnabledMessageCompanion = true;
                Class<?> clsIsEnabledMessage9 = Utils.IsEnabledMessage(type);
                if (!Map.class.isAssignableFrom(clsIsEnabledMessage9)) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeColorUtils4 = Utils.ColorUtils(type, clsIsEnabledMessage9, Map.class);
                if (!(typeColorUtils4 instanceof ParameterizedType)) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeColorUtils4;
                Type typeColorUtilsCompanion5 = Utils.ColorUtilsCompanion(0, parameterizedType4);
                if (String.class != typeColorUtilsCompanion5) {
                    Method method10 = this.ICustomTabsCallback;
                    StringBuilder sb11 = new StringBuilder("@PartMap keys must be of type String: ");
                    sb11.append(typeColorUtilsCompanion5);
                    throw Utils.FlutterError(method10, i, sb11.toString(), new Object[0]);
                }
                Type typeColorUtilsCompanion6 = Utils.ColorUtilsCompanion(1, parameterizedType4);
                if (MultipartBody.Part.class.isAssignableFrom(Utils.IsEnabledMessage(typeColorUtilsCompanion6))) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                }
                return new ParameterHandler.PartMap(this.ICustomTabsCallback, i, this.ICustomTabsService.IsEnabledMessageCompanion(typeColorUtilsCompanion6, annotationArr, this._BOUNDARY), ((PartMap) annotation).ColorUtils());
            }
            if (annotation instanceof Body) {
                ColorUtilsCompanion(i, type);
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 || this.WakelockPlusApiCompanioncodec2) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.ColorUtils) {
                    throw Utils.FlutterError(this.ICustomTabsCallback, i, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    Converter converterIsEnabledMessageCompanion = this.ICustomTabsService.IsEnabledMessageCompanion(type, annotationArr, this._BOUNDARY);
                    this.ColorUtils = true;
                    return new ParameterHandler.Body(this.ICustomTabsCallback, i, converterIsEnabledMessageCompanion);
                } catch (RuntimeException e) {
                    throw Utils.ColorUtilsCompanion(this.ICustomTabsCallback, e, i, "Unable to create @Body converter for %s", type);
                }
            }
            if (!(annotation instanceof Tag)) {
                return null;
            }
            ColorUtilsCompanion(i, type);
            Class<?> clsIsEnabledMessage10 = Utils.IsEnabledMessage(type);
            for (int i2 = i - 1; i2 >= 0; i2--) {
                ParameterHandler<?> parameterHandler = this.CoroutineDebuggingKt[i2];
                if ((parameterHandler instanceof ParameterHandler.Tag) && ((ParameterHandler.Tag) parameterHandler).IsEnabledMessage.equals(clsIsEnabledMessage10)) {
                    Method method11 = this.ICustomTabsCallback;
                    StringBuilder sb12 = new StringBuilder("@Tag type ");
                    sb12.append(clsIsEnabledMessage10.getName());
                    sb12.append(" is duplicate of parameter #");
                    sb12.append(i2 + 1);
                    sb12.append(" and would always overwrite its value.");
                    throw Utils.FlutterError(method11, i, sb12.toString(), new Object[0]);
                }
            }
            return new ParameterHandler.Tag(clsIsEnabledMessage10);
        }

        private void ColorUtilsCompanion(int i, Type type) {
            if (Utils.FlutterError(type)) {
                throw Utils.FlutterError(this.ICustomTabsCallback, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        private static Set<String> IsEnabledMessageCompanion(String str) {
            Matcher matcher = ICustomTabsCallbackStubProxy.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private static Class<?> IsEnabledMessageCompanion(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }
    }
}
