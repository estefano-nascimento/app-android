package com.google.firebase.remoteconfig;

/* JADX INFO: loaded from: classes10.dex */
public interface FirebaseRemoteConfigInfo {
    FirebaseRemoteConfigSettings getConfigSettings();

    long getFetchTimeMillis();

    int getLastFetchStatus();
}
