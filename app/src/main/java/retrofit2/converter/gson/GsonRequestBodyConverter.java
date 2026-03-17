package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.Buffer$outputStream$1;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes11.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
    private final Gson ColorUtilsCompanion;
    private final TypeAdapter<T> IsEnabledMessageCompanion;
    private static final MediaType IsEnabledMessage = MediaType.get("application/json; charset=UTF-8");
    private static final Charset FlutterError = Charset.forName("UTF-8");

    GsonRequestBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.ColorUtilsCompanion = gson;
        this.IsEnabledMessageCompanion = typeAdapter;
    }

    @Override // retrofit2.Converter
    public final /* synthetic */ RequestBody IsEnabledMessageCompanion(Object obj) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter jsonWriterNewJsonWriter = this.ColorUtilsCompanion.newJsonWriter(new OutputStreamWriter(new Buffer$outputStream$1(buffer), FlutterError));
        this.IsEnabledMessageCompanion.write(jsonWriterNewJsonWriter, obj);
        jsonWriterNewJsonWriter.close();
        return RequestBody.create(IsEnabledMessage, buffer.ColorUtils(buffer.size));
    }
}
