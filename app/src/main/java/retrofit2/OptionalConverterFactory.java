package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import x.e3$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes5.dex */
final class OptionalConverterFactory extends Converter.Factory {
    static final Converter.Factory IsEnabledMessage = new OptionalConverterFactory();

    OptionalConverterFactory() {
    }

    static final class OptionalConverter<T> implements Converter<ResponseBody, Optional<T>> {
        final Converter<ResponseBody, T> IsEnabledMessageCompanion;

        @Override // retrofit2.Converter
        public final /* synthetic */ Object IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(responseBody));
        }

        OptionalConverter(Converter<ResponseBody, T> converter) {
            this.IsEnabledMessageCompanion = converter;
        }
    }

    @Override // retrofit2.Converter.Factory
    @Nullable
    public final Converter<ResponseBody, ?> ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (Utils.IsEnabledMessage(type) != e3$$ExternalSyntheticApiModelOutline0.ToggleMessage()) {
            return null;
        }
        return new OptionalConverter(retrofit.ColorUtilsCompanion(null, Utils.ColorUtilsCompanion(0, (ParameterizedType) type), annotationArr));
    }
}
