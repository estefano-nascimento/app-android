package com.auth0.android.request.internal;

import com.auth0.android.result.Credentials;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/auth0/android/request/internal/CredentialsDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/auth0/android/result/Credentials;", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class CredentialsDeserializer implements JsonDeserializer<Credentials> {
    @Override // com.google.gson.JsonDeserializer
    public /* synthetic */ Credentials deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Intrinsics.checkNotNullParameter(jsonElement, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(jsonDeserializationContext, "");
        if (!jsonElement.isJsonObject() || jsonElement.isJsonNull() || jsonElement.getAsJsonObject().entrySet().isEmpty()) {
            throw new JsonParseException("credentials json is not a valid json object");
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        String str = (String) jsonDeserializationContext.deserialize(asJsonObject.remove("id_token"), String.class);
        String str2 = (String) jsonDeserializationContext.deserialize(asJsonObject.remove("access_token"), String.class);
        String str3 = (String) jsonDeserializationContext.deserialize(asJsonObject.remove("token_type"), String.class);
        String str4 = (String) jsonDeserializationContext.deserialize(asJsonObject.remove("refresh_token"), String.class);
        Long l = (Long) jsonDeserializationContext.deserialize(asJsonObject.remove("expires_in"), Long.TYPE);
        String str5 = (String) jsonDeserializationContext.deserialize(asJsonObject.remove("scope"), String.class);
        String str6 = (String) jsonDeserializationContext.deserialize(asJsonObject.remove("recovery_code"), String.class);
        Date date = (Date) jsonDeserializationContext.deserialize(asJsonObject.remove("expires_at"), Date.class);
        if (date == null && l != null) {
            date = new Date(System.currentTimeMillis() + (l.longValue() * 1000));
        }
        Date date2 = date;
        Intrinsics.checkNotNullExpressionValue(str, "");
        Intrinsics.checkNotNullExpressionValue(str2, "");
        Intrinsics.checkNotNullExpressionValue(str3, "");
        Intrinsics.checkNotNullExpressionValue(date2, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(date2, "");
        Credentials credentials = new Credentials(str, str2, str3, str4, date2, str5);
        credentials.IsEnabledMessageCompanion(str6);
        return credentials;
    }
}
