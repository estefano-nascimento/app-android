package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public interface Converter<F, T> {

    public static abstract class Factory {
        @Nullable
        public Converter<?, RequestBody> ColorUtilsCompanion(Type type, Annotation[] annotationArr) {
            return null;
        }

        @Nullable
        public Converter<ResponseBody, ?> ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
            return null;
        }
    }

    @Nullable
    T IsEnabledMessageCompanion(F f) throws IOException;
}
