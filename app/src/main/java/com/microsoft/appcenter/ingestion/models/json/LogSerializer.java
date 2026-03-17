package com.microsoft.appcenter.ingestion.models.json;

import com.microsoft.appcenter.ingestion.models.Log;
import com.microsoft.appcenter.ingestion.models.LogContainer;
import org.json.JSONException;

/* JADX INFO: loaded from: classes10.dex */
public interface LogSerializer {
    void addLogFactory(String str, LogFactory logFactory);

    Log deserializeLog(String str) throws JSONException;

    String serializeContainer(LogContainer logContainer) throws JSONException;

    String serializeLog(Log log) throws JSONException;
}
