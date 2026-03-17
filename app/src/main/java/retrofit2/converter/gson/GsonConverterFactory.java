package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes11.dex */
public final class GsonConverterFactory extends Converter.Factory {
    private final Gson FlutterError;

    public static GsonConverterFactory ColorUtilsCompanion() {
        return new GsonConverterFactory(new Gson());
    }

    public static GsonConverterFactory ColorUtils(Gson gson) {
        if (gson == null) {
            throw new NullPointerException("gson == null");
        }
        return new GsonConverterFactory(gson);
    }

    private GsonConverterFactory(Gson gson) {
        this.FlutterError = gson;
    }

    @Override // retrofit2.Converter.Factory
    public final Converter<ResponseBody, ?> ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new GsonResponseBodyConverter(this.FlutterError, this.FlutterError.getAdapter(TypeToken.get(type)));
    }

    @Override // retrofit2.Converter.Factory
    public final Converter<?, RequestBody> ColorUtilsCompanion(Type type, Annotation[] annotationArr) {
        return new GsonRequestBodyConverter(this.FlutterError, this.FlutterError.getAdapter(TypeToken.get(type)));
    }
}
