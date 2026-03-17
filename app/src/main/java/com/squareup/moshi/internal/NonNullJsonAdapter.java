package com.squareup.moshi.internal;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class NonNullJsonAdapter<T> extends JsonAdapter<T> {
    private final JsonAdapter<T> delegate;

    public NonNullJsonAdapter(JsonAdapter<T> jsonAdapter) {
        this.delegate = jsonAdapter;
    }

    @Override // com.squareup.moshi.JsonAdapter
    @Nullable
    public final T fromJson(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonReader.Token.NULL) {
            StringBuilder sb = new StringBuilder("Unexpected null at ");
            sb.append(jsonReader.getPath());
            throw new JsonDataException(sb.toString());
        }
        return this.delegate.fromJson(jsonReader);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public final void toJson(JsonWriter jsonWriter, @Nullable T t) throws IOException {
        if (t == null) {
            StringBuilder sb = new StringBuilder("Unexpected null at ");
            sb.append(jsonWriter.getPath());
            throw new JsonDataException(sb.toString());
        }
        this.delegate.toJson(jsonWriter, t);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.delegate);
        sb.append(".nonNull()");
        return sb.toString();
    }

    public final JsonAdapter<T> delegate() {
        return this.delegate;
    }
}
