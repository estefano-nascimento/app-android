package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonQualifier;
import com.squareup.moshi.Moshi;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes5.dex */
public final class MoshiConverterFactory extends Converter.Factory {
    private final Moshi FlutterError;
    private final boolean ColorUtils = false;
    private final boolean ColorUtilsCompanion = false;
    private final boolean IsEnabledMessage = false;

    public static MoshiConverterFactory IsEnabledMessageCompanion(Moshi moshi) {
        if (moshi == null) {
            throw new NullPointerException("moshi == null");
        }
        return new MoshiConverterFactory(moshi);
    }

    private MoshiConverterFactory(Moshi moshi) {
        this.FlutterError = moshi;
    }

    @Override // retrofit2.Converter.Factory
    public final Converter<ResponseBody, ?> ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        JsonAdapter jsonAdapterAdapter = this.FlutterError.adapter(type, FlutterError(annotationArr));
        if (this.ColorUtils) {
            jsonAdapterAdapter = jsonAdapterAdapter.lenient();
        }
        if (this.ColorUtilsCompanion) {
            jsonAdapterAdapter = jsonAdapterAdapter.failOnUnknown();
        }
        if (this.IsEnabledMessage) {
            jsonAdapterAdapter = jsonAdapterAdapter.serializeNulls();
        }
        return new MoshiResponseBodyConverter(jsonAdapterAdapter);
    }

    @Override // retrofit2.Converter.Factory
    public final Converter<?, RequestBody> ColorUtilsCompanion(Type type, Annotation[] annotationArr) {
        JsonAdapter jsonAdapterAdapter = this.FlutterError.adapter(type, FlutterError(annotationArr));
        if (this.ColorUtils) {
            jsonAdapterAdapter = jsonAdapterAdapter.lenient();
        }
        if (this.ColorUtilsCompanion) {
            jsonAdapterAdapter = jsonAdapterAdapter.failOnUnknown();
        }
        if (this.IsEnabledMessage) {
            jsonAdapterAdapter = jsonAdapterAdapter.serializeNulls();
        }
        return new MoshiRequestBodyConverter(jsonAdapterAdapter);
    }

    private static Set<? extends Annotation> FlutterError(Annotation[] annotationArr) {
        LinkedHashSet linkedHashSet = null;
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().isAnnotationPresent(JsonQualifier.class)) {
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.add(annotation);
            }
        }
        return linkedHashSet != null ? Collections.unmodifiableSet(linkedHashSet) : Collections.emptySet();
    }
}
