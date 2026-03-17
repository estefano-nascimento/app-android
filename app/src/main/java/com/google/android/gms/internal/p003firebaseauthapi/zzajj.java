package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes9.dex */
public enum zzajj {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
    BOOLEAN(false),
    STRING(""),
    BYTE_STRING(zzaff.zzb),
    ENUM(null),
    MESSAGE(null);

    private final Object zzk;

    zzajj(Object obj) {
        this.zzk = obj;
    }
}
