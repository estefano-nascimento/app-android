package com.microsoft.appcenter.ingestion.models.json;

import com.microsoft.appcenter.ingestion.models.CustomPropertiesLog;
import com.microsoft.appcenter.ingestion.models.Log;

/* JADX INFO: loaded from: classes10.dex */
public class CustomPropertiesLogFactory implements LogFactory {
    @Override // com.microsoft.appcenter.ingestion.models.json.LogFactory
    public final Log IsEnabledMessage() {
        return new CustomPropertiesLog();
    }
}
