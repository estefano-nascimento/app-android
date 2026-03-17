package com.bumptech.glide.manager;

import com.bumptech.glide.request.Request;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class RequestTracker {
    public boolean ColorUtils;
    public final Set<Request> IsEnabledMessageCompanion = Collections.newSetFromMap(new WeakHashMap());
    public final List<Request> IsEnabledMessage = new ArrayList();

    public final boolean IsEnabledMessageCompanion(Request request) {
        boolean z = true;
        if (request == null) {
            return true;
        }
        boolean zRemove = this.IsEnabledMessageCompanion.remove(request);
        if (!this.IsEnabledMessage.remove(request) && !zRemove) {
            z = false;
        }
        if (z) {
            request.ColorUtils();
        }
        return z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{numRequests=");
        sb.append(this.IsEnabledMessageCompanion.size());
        sb.append(", isPaused=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }
}
