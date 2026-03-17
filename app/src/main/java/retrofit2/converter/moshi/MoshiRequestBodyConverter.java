package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonWriter;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes5.dex */
final class MoshiRequestBodyConverter<T> implements Converter<T, RequestBody> {
    private static final MediaType IsEnabledMessageCompanion = MediaType.get("application/json; charset=UTF-8");
    private final JsonAdapter<T> ColorUtils;

    MoshiRequestBodyConverter(JsonAdapter<T> jsonAdapter) {
        this.ColorUtils = jsonAdapter;
    }

    @Override // retrofit2.Converter
    public final /* synthetic */ RequestBody IsEnabledMessageCompanion(Object obj) throws IOException {
        Buffer buffer = new Buffer();
        this.ColorUtils.toJson(JsonWriter.of(buffer), obj);
        return RequestBody.create(IsEnabledMessageCompanion, buffer.ColorUtils(buffer.size));
    }
}
