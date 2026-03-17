package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.http.Streaming;

/* JADX INFO: loaded from: classes5.dex */
final class BuiltInConverters extends Converter.Factory {
    private boolean FlutterError = true;

    BuiltInConverters() {
    }

    @Override // retrofit2.Converter.Factory
    @Nullable
    public final Converter<ResponseBody, ?> ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type == ResponseBody.class) {
            if (Utils.FlutterError(annotationArr, (Class<? extends Annotation>) Streaming.class)) {
                return StreamingResponseBodyConverter.ColorUtils;
            }
            return BufferingResponseBodyConverter.IsEnabledMessageCompanion;
        }
        if (type == Void.class) {
            return VoidResponseBodyConverter.ColorUtilsCompanion;
        }
        if (!this.FlutterError || type != Unit.class) {
            return null;
        }
        try {
            return UnitResponseBodyConverter.ColorUtilsCompanion;
        } catch (NoClassDefFoundError unused) {
            this.FlutterError = false;
            return null;
        }
    }

    @Override // retrofit2.Converter.Factory
    @Nullable
    public final Converter<?, RequestBody> ColorUtilsCompanion(Type type, Annotation[] annotationArr) {
        if (RequestBody.class.isAssignableFrom(Utils.IsEnabledMessage(type))) {
            return RequestBodyConverter.ColorUtilsCompanion;
        }
        return null;
    }

    static final class VoidResponseBodyConverter implements Converter<ResponseBody, Void> {
        static final VoidResponseBodyConverter ColorUtilsCompanion = new VoidResponseBodyConverter();

        VoidResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Void IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            responseBody.close();
            return null;
        }
    }

    static final class UnitResponseBodyConverter implements Converter<ResponseBody, Unit> {
        static final UnitResponseBodyConverter ColorUtilsCompanion = new UnitResponseBodyConverter();

        UnitResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ Unit IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            responseBody.close();
            return Unit.INSTANCE;
        }
    }

    static final class RequestBodyConverter implements Converter<RequestBody, RequestBody> {
        static final RequestBodyConverter ColorUtilsCompanion = new RequestBodyConverter();

        RequestBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* bridge */ /* synthetic */ RequestBody IsEnabledMessageCompanion(RequestBody requestBody) throws IOException {
            return requestBody;
        }
    }

    static final class StreamingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
        static final StreamingResponseBodyConverter ColorUtils = new StreamingResponseBodyConverter();

        StreamingResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* bridge */ /* synthetic */ ResponseBody IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return responseBody;
        }
    }

    static final class BufferingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
        static final BufferingResponseBodyConverter IsEnabledMessageCompanion = new BufferingResponseBodyConverter();

        BufferingResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ ResponseBody IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return ColorUtils(responseBody);
        }

        private static ResponseBody ColorUtils(ResponseBody responseBody) throws IOException {
            try {
                return Utils.ColorUtils(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    static final class ToStringConverter implements Converter<Object, String> {
        static final ToStringConverter ColorUtilsCompanion = new ToStringConverter();

        ToStringConverter() {
        }

        @Override // retrofit2.Converter
        public final /* synthetic */ String IsEnabledMessageCompanion(Object obj) throws IOException {
            return obj.toString();
        }
    }
}
