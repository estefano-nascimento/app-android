package com.microsoft.appcenter.ingestion;

import com.microsoft.appcenter.http.ServiceCall;
import com.microsoft.appcenter.http.ServiceCallback;
import com.microsoft.appcenter.ingestion.models.LogContainer;
import java.io.Closeable;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public interface Ingestion extends Closeable {
    void ColorUtilsCompanion();

    void ColorUtilsCompanion(String str);

    ServiceCall IsEnabledMessageCompanion(String str, UUID uuid, LogContainer logContainer, ServiceCallback serviceCallback) throws IllegalArgumentException;
}
