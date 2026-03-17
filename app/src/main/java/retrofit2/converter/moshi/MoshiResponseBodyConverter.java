package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.ByteString;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes5.dex */
final class MoshiResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private static final ByteString IsEnabledMessage = ByteString.IsEnabledMessageCompanion("EFBBBF");
    private final JsonAdapter<T> ColorUtils;

    MoshiResponseBodyConverter(JsonAdapter<T> jsonAdapter) {
        this.ColorUtils = jsonAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // retrofit2.Converter
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public T IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
        BufferedSource bufferedSourceSource = responseBody.source();
        try {
            if (bufferedSourceSource.IsEnabledMessageCompanion(0L, IsEnabledMessage)) {
                bufferedSourceSource.WakelockPlusApiCompanion(r1.ColorUtilsCompanion());
            }
            JsonReader jsonReaderOf = JsonReader.of(bufferedSourceSource);
            T tFromJson = this.ColorUtils.fromJson(jsonReaderOf);
            if (jsonReaderOf.peek() == JsonReader.Token.END_DOCUMENT) {
                return tFromJson;
            }
            throw new JsonDataException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
