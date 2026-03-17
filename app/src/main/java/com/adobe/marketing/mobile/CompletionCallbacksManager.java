package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
class CompletionCallbacksManager {
    private static final String LOG_SOURCE = "CompletionCallbacksManager";
    private final ConcurrentMap<String, EdgeCallback> completionCallbacks;
    private final ConcurrentMap<String, List<EdgeEventHandle>> edgeEventHandles;

    private CompletionCallbacksManager() {
        this.completionCallbacks = new ConcurrentHashMap();
        this.edgeEventHandles = new ConcurrentHashMap();
    }

    static class SingletonHelper {
        private static final CompletionCallbacksManager INSTANCE = new CompletionCallbacksManager();

        private SingletonHelper() {
        }
    }

    static CompletionCallbacksManager getInstance() {
        return SingletonHelper.INSTANCE;
    }

    void registerCallback(String str, EdgeCallback edgeCallback) {
        if (edgeCallback == null) {
            return;
        }
        if (StringUtils.isNullOrEmpty(str)) {
            Log.warning("Edge", LOG_SOURCE, "Failed to register response callback because of null/empty event id.", new Object[0]);
            return;
        }
        StringBuilder sb = new StringBuilder("Registering callback for Edge response with unique id ");
        sb.append(str);
        Log.trace("Edge", LOG_SOURCE, sb.toString(), new Object[0]);
        this.completionCallbacks.put(str, edgeCallback);
    }

    void unregisterCallback(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return;
        }
        EdgeCallback edgeCallbackRemove = this.completionCallbacks.remove(str);
        if (edgeCallbackRemove != null) {
            List<EdgeEventHandle> arrayList = this.edgeEventHandles.get(str);
            if (arrayList == null) {
                try {
                    arrayList = new ArrayList<>();
                } catch (Exception e) {
                    Log.warning("Edge", LOG_SOURCE, "Exception thrown when invoking completion callback for request event id %s: %s", str, android.util.Log.getStackTraceString(e));
                }
            }
            edgeCallbackRemove.onComplete(arrayList);
            StringBuilder sb = new StringBuilder("Removing callback for Edge response with request event id ");
            sb.append(str);
            Log.trace("Edge", LOG_SOURCE, sb.toString(), new Object[0]);
        }
        this.edgeEventHandles.remove(str);
    }

    void eventHandleReceived(String str, EdgeEventHandle edgeEventHandle) {
        if (StringUtils.isNullOrEmpty(str) || edgeEventHandle == null) {
            return;
        }
        this.edgeEventHandles.putIfAbsent(str, new ArrayList());
        this.edgeEventHandles.get(str).add(edgeEventHandle);
    }
}
