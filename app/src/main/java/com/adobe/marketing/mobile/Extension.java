package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Extension {
    private final ExtensionApi extensionApi;

    protected String getFriendlyName() {
        return null;
    }

    protected Map<String, String> getMetadata() {
        return null;
    }

    protected abstract String getName();

    protected String getVersion() {
        return null;
    }

    public boolean readyForEvent(Event event) {
        return true;
    }

    public Extension(ExtensionApi extensionApi) {
        this.extensionApi = extensionApi;
    }

    public void onRegistered() {
        Log.trace(CoreConstants.LOG_TAG, getLogTag(), "Extension registered successfully.", new Object[0]);
    }

    protected void onUnregistered() {
        Log.trace(CoreConstants.LOG_TAG, getLogTag(), "Extension unregistered successfully.", new Object[0]);
    }

    private String getLogTag() {
        StringBuilder sb = new StringBuilder("Extension[");
        sb.append(getName());
        sb.append("(");
        sb.append(getVersion());
        sb.append(")]");
        return sb.toString();
    }

    public final ExtensionApi getApi() {
        return this.extensionApi;
    }
}
