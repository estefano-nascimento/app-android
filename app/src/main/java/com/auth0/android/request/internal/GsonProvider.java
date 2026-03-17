package com.auth0.android.request.internal;

import com.auth0.android.result.Credentials;
import com.auth0.android.result.UserProfile;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.security.PublicKey;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lcom/auth0/android/request/internal/GsonProvider;", "", "<init>", "()V", "Lcom/google/gson/Gson;", "IsEnabledMessageCompanion", "Lcom/google/gson/Gson;", "()Lcom/google/gson/Gson;", "Ljava/text/SimpleDateFormat;", "ColorUtilsCompanion", "Ljava/text/SimpleDateFormat;", "IsEnabledMessage"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GsonProvider {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static SimpleDateFormat IsEnabledMessage;
    public static final GsonProvider INSTANCE = new GsonProvider();
    private static final Gson IsEnabledMessageCompanion;

    private GsonProvider() {
    }

    static {
        Gson gsonCreate = new GsonBuilder().registerTypeAdapterFactory(new JsonRequiredTypeAdapterFactory()).registerTypeAdapter(UserProfile.class, new UserProfileDeserializer()).registerTypeAdapter(Credentials.class, new CredentialsDeserializer()).registerTypeAdapter(TypeToken.getParameterized(Map.class, String.class, PublicKey.class).getType(), new JwksDeserializer()).setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "");
        IsEnabledMessageCompanion = gsonCreate;
        IsEnabledMessage = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
    }

    public static Gson IsEnabledMessageCompanion() {
        return IsEnabledMessageCompanion;
    }
}
