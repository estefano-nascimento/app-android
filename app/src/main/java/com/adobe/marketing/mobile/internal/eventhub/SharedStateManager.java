package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateManager;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "", "clear", "()V", "", "isEmpty", "()Z", "", EventHubConstants.EventDataKeys.VERSION, "Lcom/adobe/marketing/mobile/SharedStateResult;", "resolve", "(I)Lcom/adobe/marketing/mobile/SharedStateResult;", "resolveLastSet", "Lcom/adobe/marketing/mobile/internal/eventhub/SharedState;", "state", "set", "(ILcom/adobe/marketing/mobile/internal/eventhub/SharedState;)Z", "setPendingState", "(I)Z", "", "data", "setState", "(ILjava/util/Map;)Z", "updatePendingState", "LOG_TAG", "Ljava/lang/String;", "Ljava/util/TreeMap;", "states", "Ljava/util/TreeMap;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SharedStateManager {
    public static final int VERSION_LATEST = Integer.MAX_VALUE;
    private final String LOG_TAG;
    private final String name;
    private final TreeMap<Integer, SharedState> states;

    public SharedStateManager(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.name = str;
        StringBuilder sb = new StringBuilder("SharedStateManager(");
        sb.append(str);
        sb.append(')');
        this.LOG_TAG = sb.toString();
        this.states = new TreeMap<>();
    }

    public final boolean setState(int version, Map<String, ? extends Object> data) {
        boolean z;
        synchronized (this) {
            z = set(version, new SharedState(version, SharedStateStatus.SET, data));
        }
        return z;
    }

    public final boolean setPendingState(int version) {
        boolean z;
        synchronized (this) {
            z = set(version, new SharedState(version, SharedStateStatus.PENDING, resolve(Integer.MAX_VALUE).getValue()));
        }
        return z;
    }

    public final boolean updatePendingState(int version, Map<String, ? extends Object> data) {
        synchronized (this) {
            SharedState sharedState = this.states.get(Integer.valueOf(version));
            if (sharedState == null) {
                return false;
            }
            if (sharedState.getStatus() != SharedStateStatus.PENDING) {
                return false;
            }
            this.states.put(Integer.valueOf(version), new SharedState(version, SharedStateStatus.SET, data));
            return true;
        }
    }

    public final SharedStateResult resolve(int version) {
        SharedStateResult sharedStateResult;
        SharedState value;
        synchronized (this) {
            Map.Entry<Integer, SharedState> entryFloorEntry = this.states.floorEntry(Integer.valueOf(version));
            SharedState value2 = entryFloorEntry != null ? entryFloorEntry.getValue() : null;
            if (value2 != null) {
                return value2.getResult();
            }
            Map.Entry<Integer, SharedState> entryFirstEntry = this.states.firstEntry();
            if (entryFirstEntry == null || (value = entryFirstEntry.getValue()) == null || (sharedStateResult = value.getResult()) == null) {
                sharedStateResult = new SharedStateResult(SharedStateStatus.NONE, null);
            }
            return sharedStateResult;
        }
    }

    public final SharedStateResult resolveLastSet(int version) {
        SharedStateResult sharedStateResult;
        synchronized (this) {
            SortedMap<Integer, SharedState> sortedMapTailMap = this.states.descendingMap().tailMap(Integer.valueOf(version));
            Intrinsics.checkNotNullExpressionValue(sortedMapTailMap, "");
            Iterator<Map.Entry<Integer, SharedState>> it = sortedMapTailMap.entrySet().iterator();
            while (it.hasNext()) {
                SharedState value = it.next().getValue();
                if (value.getStatus() != SharedStateStatus.PENDING) {
                    return value.getResult();
                }
            }
            Map.Entry<Integer, SharedState> entryFirstEntry = this.states.firstEntry();
            SharedState value2 = entryFirstEntry != null ? entryFirstEntry.getValue() : null;
            if ((value2 != null ? value2.getStatus() : null) == SharedStateStatus.SET) {
                sharedStateResult = value2.getResult();
            } else {
                sharedStateResult = new SharedStateResult(SharedStateStatus.NONE, null);
            }
            return sharedStateResult;
        }
    }

    public final void clear() {
        synchronized (this) {
            this.states.clear();
        }
    }

    public final boolean isEmpty() {
        boolean z;
        synchronized (this) {
            z = this.states.size() == 0;
        }
        return z;
    }

    private final boolean set(int version, SharedState state) {
        if (this.states.ceilingEntry(Integer.valueOf(version)) != null) {
            String str = this.LOG_TAG;
            StringBuilder sb = new StringBuilder("Cannot create ");
            sb.append(this.name);
            sb.append(" shared state at version ");
            sb.append(version);
            sb.append(". More recent state exists.");
            Log.trace(CoreConstants.LOG_TAG, str, sb.toString(), new Object[0]);
            return false;
        }
        this.states.put(Integer.valueOf(version), state);
        return true;
    }
}
