package androidx.content.preferences.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public enum JavaType {
    VOID(Void.class, Void.class, null),
    INT(Integer.TYPE, Integer.class, 0),
    LONG(Long.TYPE, Long.class, 0L),
    FLOAT(Float.TYPE, Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.TYPE, Double.class, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
    BOOLEAN(Boolean.TYPE, Boolean.class, Boolean.FALSE),
    STRING(String.class, String.class, ""),
    BYTE_STRING(ByteString.class, ByteString.class, ByteString.ColorUtils),
    ENUM(Integer.TYPE, Integer.class, null),
    MESSAGE(Object.class, Object.class, null);

    private final Object WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Class<?> WakelockPlusApiCompanionExternalSyntheticLambda1;
    final Class<?> WakelockPlusApiCompanioncodec2;

    JavaType(Class cls, Class cls2, Object obj) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = cls;
        this.WakelockPlusApiCompanioncodec2 = cls2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = obj;
    }
}
