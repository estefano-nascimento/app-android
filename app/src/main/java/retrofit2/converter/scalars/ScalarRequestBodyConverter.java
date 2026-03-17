package retrofit2.converter.scalars;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes.dex */
final class ScalarRequestBodyConverter<T> implements Converter<T, RequestBody> {
    static final ScalarRequestBodyConverter<Object> ColorUtilsCompanion = new ScalarRequestBodyConverter<>();
    private static final MediaType IsEnabledMessage = MediaType.get("text/plain; charset=UTF-8");

    @Override // retrofit2.Converter
    public final /* synthetic */ RequestBody IsEnabledMessageCompanion(Object obj) throws IOException {
        return RequestBody.create(IsEnabledMessage, String.valueOf(obj));
    }

    private ScalarRequestBodyConverter() {
    }
}
