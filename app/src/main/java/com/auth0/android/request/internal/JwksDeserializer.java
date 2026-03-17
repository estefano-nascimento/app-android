package com.auth0.android.request.internal;

import android.util.Base64;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000f2\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lcom/auth0/android/request/internal/JwksDeserializer;", "Lcom/google/gson/JsonDeserializer;", "", "", "Ljava/security/PublicKey;", "<init>", "()V", "Lcom/google/gson/JsonElement;", "p0", "Ljava/lang/reflect/Type;", "p1", "Lcom/google/gson/JsonDeserializationContext;", "p2", "ColorUtils", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Ljava/util/Map;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class JwksDeserializer implements JsonDeserializer<Map<String, ? extends PublicKey>> {
    @Override // com.google.gson.JsonDeserializer
    public final /* synthetic */ Map<String, ? extends PublicKey> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return ColorUtils(jsonElement, type, jsonDeserializationContext);
    }

    private static Map<String, PublicKey> ColorUtils(JsonElement p0, Type p1, JsonDeserializationContext p2) throws JsonParseException {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (!p0.isJsonObject() || p0.isJsonNull() || p0.getAsJsonObject().entrySet().isEmpty()) {
            throw new JsonParseException("jwks json must be a valid and non-empty json object");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<JsonElement> it = p0.getAsJsonObject().getAsJsonArray(UserMetadata.KEYDATA_FILENAME).iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = it.next().getAsJsonObject();
            String str = (String) p2.deserialize(asJsonObject.get("alg"), String.class);
            String str2 = (String) p2.deserialize(asJsonObject.get("use"), String.class);
            if (Intrinsics.areEqual("RS256", str) && Intrinsics.areEqual("sig", str2)) {
                String str3 = (String) p2.deserialize(asJsonObject.get("kty"), String.class);
                String str4 = (String) p2.deserialize(asJsonObject.get("kid"), String.class);
                try {
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str3).generatePublic(new RSAPublicKeySpec(new BigInteger(1, Base64.decode((String) p2.deserialize(asJsonObject.get("n"), String.class), 11)), new BigInteger(1, Base64.decode((String) p2.deserialize(asJsonObject.get("e"), String.class), 11))));
                    Intrinsics.checkNotNullExpressionValue(str4, "");
                    Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "");
                    linkedHashMap.put(str4, publicKeyGeneratePublic);
                } catch (NoSuchAlgorithmException e) {
                    Intrinsics.stringPlus("Could not parse the JWK with ID ", str4);
                } catch (InvalidKeySpecException e2) {
                    Intrinsics.stringPlus("Could not parse the JWK with ID ", str4);
                }
            }
        }
        return MapsKt.toMap(linkedHashMap);
    }
}
