package com.microsoft.appcenter.ingestion.models.json;

import com.microsoft.appcenter.ingestion.models.Log;
import com.microsoft.appcenter.ingestion.models.StartServiceLog;

/* JADX INFO: loaded from: classes10.dex */
public class StartServiceLogFactory implements LogFactory {
    @Override // com.microsoft.appcenter.ingestion.models.json.LogFactory
    public final Log IsEnabledMessage() {
        return new StartServiceLog();
    }
}
