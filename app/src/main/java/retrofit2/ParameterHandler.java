package retrofit2;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes5.dex */
abstract class ParameterHandler<T> {
    abstract void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable T t) throws IOException;

    ParameterHandler() {
    }

    static final class RelativeUrl extends ParameterHandler<Object> {
        private final Method ColorUtils;
        private final int ColorUtilsCompanion;

        RelativeUrl(Method method, int i) {
            this.ColorUtils = method;
            this.ColorUtilsCompanion = i;
        }

        @Override // retrofit2.ParameterHandler
        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) {
            if (obj == null) {
                throw Utils.FlutterError(this.ColorUtils, this.ColorUtilsCompanion, "@Url parameter is null.", new Object[0]);
            }
            requestBuilder.WakelockPlusApi = obj.toString();
        }
    }

    static final class Header<T> extends ParameterHandler<T> {
        private final Converter<T, String> ColorUtilsCompanion;
        private final String IsEnabledMessageCompanion;

        Header(String str, Converter<T, String> converter) {
            this.IsEnabledMessageCompanion = (String) Objects.requireNonNull(str, "name == null");
            this.ColorUtilsCompanion = converter;
        }

        @Override // retrofit2.ParameterHandler
        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable T t) throws IOException {
            String strIsEnabledMessageCompanion;
            if (t == null || (strIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(t)) == null) {
                return;
            }
            requestBuilder.ColorUtils(this.IsEnabledMessageCompanion, strIsEnabledMessageCompanion);
        }
    }

    static final class Path<T> extends ParameterHandler<T> {
        private final Method ColorUtils;
        private final Converter<T, String> ColorUtilsCompanion;
        private final int FlutterError;
        private final boolean IsEnabledMessage;
        private final String IsEnabledMessageCompanion;

        Path(Method method, int i, String str, Converter<T, String> converter, boolean z) {
            this.ColorUtils = method;
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = (String) Objects.requireNonNull(str, "name == null");
            this.ColorUtilsCompanion = converter;
            this.IsEnabledMessage = z;
        }

        @Override // retrofit2.ParameterHandler
        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable T t) throws IOException {
            if (t != null) {
                String str = this.IsEnabledMessageCompanion;
                String strIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(t);
                boolean z = this.IsEnabledMessage;
                if (requestBuilder.WakelockPlusApi == null) {
                    throw new AssertionError();
                }
                String strIsEnabledMessageCompanion2 = RequestBuilder.IsEnabledMessageCompanion(strIsEnabledMessageCompanion, z);
                String str2 = requestBuilder.WakelockPlusApi;
                StringBuilder sb = new StringBuilder("{");
                sb.append(str);
                sb.append("}");
                String strReplace = str2.replace(sb.toString(), strIsEnabledMessageCompanion2);
                if (!RequestBuilder.ColorUtilsCompanion.matcher(strReplace).matches()) {
                    requestBuilder.WakelockPlusApi = strReplace;
                    return;
                } else {
                    StringBuilder sb2 = new StringBuilder("@Path parameters shouldn't perform path traversal ('.' or '..'): ");
                    sb2.append(strIsEnabledMessageCompanion);
                    throw new IllegalArgumentException(sb2.toString());
                }
            }
            Method method = this.ColorUtils;
            int i = this.FlutterError;
            StringBuilder sb3 = new StringBuilder("Path parameter \"");
            sb3.append(this.IsEnabledMessageCompanion);
            sb3.append("\" value must not be null.");
            throw Utils.FlutterError(method, i, sb3.toString(), new Object[0]);
        }
    }

    static final class Query<T> extends ParameterHandler<T> {
        private final boolean ColorUtils;
        private final Converter<T, String> FlutterError;
        private final String IsEnabledMessageCompanion;

        Query(String str, Converter<T, String> converter, boolean z) {
            this.IsEnabledMessageCompanion = (String) Objects.requireNonNull(str, "name == null");
            this.FlutterError = converter;
            this.ColorUtils = z;
        }

        @Override // retrofit2.ParameterHandler
        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable T t) throws IOException {
            String strIsEnabledMessageCompanion;
            if (t == null || (strIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(t)) == null) {
                return;
            }
            requestBuilder.FlutterError(this.IsEnabledMessageCompanion, strIsEnabledMessageCompanion, this.ColorUtils);
        }
    }

    static final class QueryName<T> extends ParameterHandler<T> {
        private final boolean ColorUtilsCompanion;
        private final Converter<T, String> IsEnabledMessageCompanion;

        QueryName(Converter<T, String> converter, boolean z) {
            this.IsEnabledMessageCompanion = converter;
            this.ColorUtilsCompanion = z;
        }

        @Override // retrofit2.ParameterHandler
        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable T t) throws IOException {
            if (t == null) {
                return;
            }
            requestBuilder.FlutterError(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(t), null, this.ColorUtilsCompanion);
        }
    }

    static final class QueryMap<T> extends ParameterHandler<Map<String, T>> {
        private final int ColorUtils;
        private final Converter<T, String> ColorUtilsCompanion;
        private final Method FlutterError;
        private final boolean IsEnabledMessage;

        @Override // retrofit2.ParameterHandler
        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                throw Utils.FlutterError(this.FlutterError, this.ColorUtils, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw Utils.FlutterError(this.FlutterError, this.ColorUtils, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    Method method = this.FlutterError;
                    int i = this.ColorUtils;
                    StringBuilder sb = new StringBuilder("Query map contained null value for key '");
                    sb.append(str);
                    sb.append("'.");
                    throw Utils.FlutterError(method, i, sb.toString(), new Object[0]);
                }
                String strIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion((T) value);
                if (strIsEnabledMessageCompanion == null) {
                    Method method2 = this.FlutterError;
                    int i2 = this.ColorUtils;
                    StringBuilder sb2 = new StringBuilder("Query map value '");
                    sb2.append(value);
                    sb2.append("' converted to null by ");
                    sb2.append(this.ColorUtilsCompanion.getClass().getName());
                    sb2.append(" for key '");
                    sb2.append(str);
                    sb2.append("'.");
                    throw Utils.FlutterError(method2, i2, sb2.toString(), new Object[0]);
                }
                requestBuilder.FlutterError(str, strIsEnabledMessageCompanion, this.IsEnabledMessage);
            }
        }

        QueryMap(Method method, int i, Converter<T, String> converter, boolean z) {
            this.FlutterError = method;
            this.ColorUtils = i;
            this.ColorUtilsCompanion = converter;
            this.IsEnabledMessage = z;
        }
    }

    static final class HeaderMap<T> extends ParameterHandler<Map<String, T>> {
        private final Method ColorUtils;
        private final Converter<T, String> FlutterError;
        private final int IsEnabledMessage;

        @Override // retrofit2.ParameterHandler
        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                throw Utils.FlutterError(this.ColorUtils, this.IsEnabledMessage, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw Utils.FlutterError(this.ColorUtils, this.IsEnabledMessage, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    Method method = this.ColorUtils;
                    int i = this.IsEnabledMessage;
                    StringBuilder sb = new StringBuilder("Header map contained null value for key '");
                    sb.append(str);
                    sb.append("'.");
                    throw Utils.FlutterError(method, i, sb.toString(), new Object[0]);
                }
                requestBuilder.ColorUtils(str, this.FlutterError.IsEnabledMessageCompanion((T) value));
            }
        }

        HeaderMap(Method method, int i, Converter<T, String> converter) {
            this.ColorUtils = method;
            this.IsEnabledMessage = i;
            this.FlutterError = converter;
        }
    }

    static final class Headers extends ParameterHandler<okhttp3.Headers> {
        private final Method ColorUtilsCompanion;
        private final int FlutterError;

        @Override // retrofit2.ParameterHandler
        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable okhttp3.Headers headers) throws IOException {
            okhttp3.Headers headers2 = headers;
            if (headers2 == null) {
                throw Utils.FlutterError(this.ColorUtilsCompanion, this.FlutterError, "Headers parameter must not be null.", new Object[0]);
            }
            requestBuilder.WakelockPlusApiCompanion.addAll(headers2);
        }

        Headers(Method method, int i) {
            this.ColorUtilsCompanion = method;
            this.FlutterError = i;
        }
    }

    static final class Field<T> extends ParameterHandler<T> {
        private final String ColorUtils;
        private final boolean ColorUtilsCompanion;
        private final Converter<T, String> FlutterError;

        Field(String str, Converter<T, String> converter, boolean z) {
            this.ColorUtils = (String) Objects.requireNonNull(str, "name == null");
            this.FlutterError = converter;
            this.ColorUtilsCompanion = z;
        }

        @Override // retrofit2.ParameterHandler
        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable T t) throws IOException {
            String strIsEnabledMessageCompanion;
            if (t == null || (strIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(t)) == null) {
                return;
            }
            String str = this.ColorUtils;
            if (this.ColorUtilsCompanion) {
                requestBuilder.IsEnabledMessageCompanion.addEncoded(str, strIsEnabledMessageCompanion);
            } else {
                requestBuilder.IsEnabledMessageCompanion.add(str, strIsEnabledMessageCompanion);
            }
        }
    }

    static final class FieldMap<T> extends ParameterHandler<Map<String, T>> {
        private final boolean ColorUtils;
        private final Method FlutterError;
        private final int IsEnabledMessage;
        private final Converter<T, String> IsEnabledMessageCompanion;

        @Override // retrofit2.ParameterHandler
        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                throw Utils.FlutterError(this.FlutterError, this.IsEnabledMessage, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw Utils.FlutterError(this.FlutterError, this.IsEnabledMessage, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    Method method = this.FlutterError;
                    int i = this.IsEnabledMessage;
                    StringBuilder sb = new StringBuilder("Field map contained null value for key '");
                    sb.append(str);
                    sb.append("'.");
                    throw Utils.FlutterError(method, i, sb.toString(), new Object[0]);
                }
                String strIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion((T) value);
                if (strIsEnabledMessageCompanion == null) {
                    Method method2 = this.FlutterError;
                    int i2 = this.IsEnabledMessage;
                    StringBuilder sb2 = new StringBuilder("Field map value '");
                    sb2.append(value);
                    sb2.append("' converted to null by ");
                    sb2.append(this.IsEnabledMessageCompanion.getClass().getName());
                    sb2.append(" for key '");
                    sb2.append(str);
                    sb2.append("'.");
                    throw Utils.FlutterError(method2, i2, sb2.toString(), new Object[0]);
                }
                if (this.ColorUtils) {
                    requestBuilder.IsEnabledMessageCompanion.addEncoded(str, strIsEnabledMessageCompanion);
                } else {
                    requestBuilder.IsEnabledMessageCompanion.add(str, strIsEnabledMessageCompanion);
                }
            }
        }

        FieldMap(Method method, int i, Converter<T, String> converter, boolean z) {
            this.FlutterError = method;
            this.IsEnabledMessage = i;
            this.IsEnabledMessageCompanion = converter;
            this.ColorUtils = z;
        }
    }

    static final class Part<T> extends ParameterHandler<T> {
        private final Method ColorUtils;
        private final int FlutterError;
        private final Converter<T, RequestBody> IsEnabledMessage;
        private final okhttp3.Headers IsEnabledMessageCompanion;

        Part(Method method, int i, okhttp3.Headers headers, Converter<T, RequestBody> converter) {
            this.ColorUtils = method;
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = headers;
            this.IsEnabledMessage = converter;
        }

        @Override // retrofit2.ParameterHandler
        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable T t) {
            if (t == null) {
                return;
            }
            try {
                requestBuilder.ToggleMessageCompanion.addPart(this.IsEnabledMessageCompanion, this.IsEnabledMessage.IsEnabledMessageCompanion(t));
            } catch (IOException e) {
                Method method = this.ColorUtils;
                int i = this.FlutterError;
                StringBuilder sb = new StringBuilder("Unable to convert ");
                sb.append(t);
                sb.append(" to RequestBody");
                throw Utils.FlutterError(method, i, sb.toString(), e);
            }
        }
    }

    static final class RawPart extends ParameterHandler<MultipartBody.Part> {
        static final RawPart ColorUtils = new RawPart();

        @Override // retrofit2.ParameterHandler
        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable MultipartBody.Part part) throws IOException {
            MultipartBody.Part part2 = part;
            if (part2 != null) {
                requestBuilder.ToggleMessageCompanion.addPart(part2);
            }
        }

        private RawPart() {
        }
    }

    static final class PartMap<T> extends ParameterHandler<Map<String, T>> {
        private final String ColorUtils;
        private final Method ColorUtilsCompanion;
        private final Converter<T, RequestBody> FlutterError;
        private final int IsEnabledMessage;

        @Override // retrofit2.ParameterHandler
        final /* synthetic */ void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                throw Utils.FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw Utils.FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessage, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value != null) {
                    StringBuilder sb = new StringBuilder("form-data; name=\"");
                    sb.append(str);
                    sb.append("\"");
                    requestBuilder.ToggleMessageCompanion.addPart(okhttp3.Headers.of(HttpHeaders.CONTENT_DISPOSITION, sb.toString(), "Content-Transfer-Encoding", this.ColorUtils), this.FlutterError.IsEnabledMessageCompanion((T) value));
                } else {
                    Method method = this.ColorUtilsCompanion;
                    int i = this.IsEnabledMessage;
                    StringBuilder sb2 = new StringBuilder("Part map contained null value for key '");
                    sb2.append(str);
                    sb2.append("'.");
                    throw Utils.FlutterError(method, i, sb2.toString(), new Object[0]);
                }
            }
        }

        PartMap(Method method, int i, Converter<T, RequestBody> converter, String str) {
            this.ColorUtilsCompanion = method;
            this.IsEnabledMessage = i;
            this.FlutterError = converter;
            this.ColorUtils = str;
        }
    }

    static final class Body<T> extends ParameterHandler<T> {
        private final Method ColorUtilsCompanion;
        private final Converter<T, RequestBody> FlutterError;
        private final int IsEnabledMessageCompanion;

        Body(Method method, int i, Converter<T, RequestBody> converter) {
            this.ColorUtilsCompanion = method;
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = converter;
        }

        @Override // retrofit2.ParameterHandler
        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable T t) {
            if (t == null) {
                throw Utils.FlutterError(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                requestBuilder.ColorUtils = this.FlutterError.IsEnabledMessageCompanion(t);
            } catch (IOException e) {
                Method method = this.ColorUtilsCompanion;
                int i = this.IsEnabledMessageCompanion;
                StringBuilder sb = new StringBuilder("Unable to convert ");
                sb.append(t);
                sb.append(" to RequestBody");
                throw Utils.ColorUtilsCompanion(method, e, i, sb.toString(), new Object[0]);
            }
        }
    }

    static final class Tag<T> extends ParameterHandler<T> {
        final Class<T> IsEnabledMessage;

        Tag(Class<T> cls) {
            this.IsEnabledMessage = cls;
        }

        @Override // retrofit2.ParameterHandler
        final void IsEnabledMessage(RequestBuilder requestBuilder, @Nullable T t) {
            requestBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0.tag(this.IsEnabledMessage, t);
        }
    }
}
