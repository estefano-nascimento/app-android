package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes11.dex */
final class GsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private final Gson IsEnabledMessage;
    private final TypeAdapter<T> IsEnabledMessageCompanion;

    GsonResponseBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.IsEnabledMessage = gson;
        this.IsEnabledMessageCompanion = typeAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // retrofit2.Converter
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public T IsEnabledMessageCompanion(ResponseBody responseBody) throws IOException {
        JsonReader jsonReaderNewJsonReader = this.IsEnabledMessage.newJsonReader(responseBody.charStream());
        try {
            T t = this.IsEnabledMessageCompanion.read2(jsonReaderNewJsonReader);
            if (jsonReaderNewJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return t;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
