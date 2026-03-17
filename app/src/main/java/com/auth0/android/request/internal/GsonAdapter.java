package com.auth0.android.request.internal;

import com.auth0.android.request.JsonAdapter;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import java.io.Reader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0012B!\b\u0010\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB!\b\u0010\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\nB\u0017\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lcom/auth0/android/request/internal/GsonAdapter;", "T", "Lcom/auth0/android/request/JsonAdapter;", "Ljava/lang/Class;", "p0", "Lcom/google/gson/Gson;", "p1", "<init>", "(Ljava/lang/Class;Lcom/google/gson/Gson;)V", "Lcom/google/gson/reflect/TypeToken;", "(Lcom/google/gson/reflect/TypeToken;Lcom/google/gson/Gson;)V", "Lcom/google/gson/TypeAdapter;", "(Lcom/google/gson/TypeAdapter;)V", "Ljava/io/Reader;", "IsEnabledMessage", "(Ljava/io/Reader;)Ljava/lang/Object;", "ColorUtilsCompanion", "Lcom/google/gson/TypeAdapter;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GsonAdapter<T> implements JsonAdapter<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final TypeAdapter<T> IsEnabledMessage;

    private GsonAdapter(TypeAdapter<T> typeAdapter) {
        this.IsEnabledMessage = typeAdapter;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00010\n0\t\"\u0004\b\u0001\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lcom/auth0/android/request/internal/GsonAdapter$Companion;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "p0", "Lcom/google/gson/Gson;", "p1", "Lcom/auth0/android/request/internal/GsonAdapter;", "", "", "ColorUtilsCompanion", "(Ljava/lang/Class;Lcom/google/gson/Gson;)Lcom/auth0/android/request/internal/GsonAdapter;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static <T> GsonAdapter<Map<String, T>> ColorUtilsCompanion(Class<T> p0, Gson p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            TypeToken<?> parameterized = TypeToken.getParameterized(Map.class, String.class, p0);
            if (parameterized == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.google.gson.reflect.TypeToken<kotlin.collections.Map<kotlin.String, T of com.auth0.android.request.internal.GsonAdapter.Companion.forMapOf>>");
            }
            return new GsonAdapter<>(parameterized, p1);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GsonAdapter(Class<T> cls, Gson gson) {
        Intrinsics.checkNotNullParameter(cls, "");
        Intrinsics.checkNotNullParameter(gson, "");
        TypeAdapter<T> adapter = gson.getAdapter(cls);
        Intrinsics.checkNotNullExpressionValue(adapter, "");
        this(adapter);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GsonAdapter(TypeToken<T> typeToken, Gson gson) {
        Intrinsics.checkNotNullParameter(typeToken, "");
        Intrinsics.checkNotNullParameter(gson, "");
        TypeAdapter<T> adapter = gson.getAdapter(typeToken);
        Intrinsics.checkNotNullExpressionValue(adapter, "");
        this(adapter);
    }

    @Override // com.auth0.android.request.JsonAdapter
    public final T IsEnabledMessage(Reader p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this.IsEnabledMessage.fromJson(p0);
    }
}
