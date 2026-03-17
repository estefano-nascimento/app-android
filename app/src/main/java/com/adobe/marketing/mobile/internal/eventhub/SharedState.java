package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00068\u0007¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\f"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/SharedState;", "", "", EventHubConstants.EventDataKeys.VERSION, "Lcom/adobe/marketing/mobile/SharedStateStatus;", "status", "", "", "data", "<init>", "(ILcom/adobe/marketing/mobile/SharedStateStatus;Ljava/util/Map;)V", "component1", "()I", "component2", "()Lcom/adobe/marketing/mobile/SharedStateStatus;", "component3", "()Ljava/util/Map;", "copy", "(ILcom/adobe/marketing/mobile/SharedStateStatus;Ljava/util/Map;)Lcom/adobe/marketing/mobile/internal/eventhub/SharedState;", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/adobe/marketing/mobile/SharedStateResult;", "getResult", "()Lcom/adobe/marketing/mobile/SharedStateResult;", "hashCode", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getData", "Lcom/adobe/marketing/mobile/SharedStateStatus;", "getStatus", "I", "getVersion"}, k = 1, mv = {1, 5, 1}, xi = 48)
final /* data */ class SharedState {
    private final Map<String, Object> data;
    private final SharedStateStatus status;
    private final int version;

    public SharedState(int i, SharedStateStatus sharedStateStatus, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(sharedStateStatus, "");
        this.version = i;
        this.status = sharedStateStatus;
        this.data = map;
    }

    public final SharedStateResult getResult() {
        return new SharedStateResult(this.status, this.data);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SharedState(version=");
        sb.append(this.version);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int i = this.version;
        int iHashCode = this.status.hashCode();
        Map<String, Object> map = this.data;
        return (((i * 31) + iHashCode) * 31) + (map == null ? 0 : map.hashCode());
    }

    public final int getVersion() {
        return this.version;
    }

    public final SharedStateStatus getStatus() {
        return this.status;
    }

    public final Map<String, Object> getData() {
        return this.data;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedState)) {
            return false;
        }
        SharedState sharedState = (SharedState) other;
        return this.version == sharedState.version && this.status == sharedState.status && Intrinsics.areEqual(this.data, sharedState.data);
    }

    public final SharedState copy(int version, SharedStateStatus status, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(status, "");
        return new SharedState(version, status, data);
    }

    public final Map<String, Object> component3() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SharedStateStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedState copy$default(SharedState sharedState, int i, SharedStateStatus sharedStateStatus, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sharedState.version;
        }
        if ((i2 & 2) != 0) {
            sharedStateStatus = sharedState.status;
        }
        if ((i2 & 4) != 0) {
            map = sharedState.data;
        }
        return sharedState.copy(i, sharedStateStatus, map);
    }
}
