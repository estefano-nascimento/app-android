package br.com.xpinc.mobile.commons.network.ret.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001a\u00020\u00002\u0014\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/ret/model/RemoteEndpointToggleListModel;", "", "", "", "Lbr/com/xpinc/mobile/commons/network/ret/model/RemoteEndpointToggleModel;", "endpoints", "<init>", "(Ljava/util/Map;)V", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)Lbr/com/xpinc/mobile/commons/network/ret/model/RemoteEndpointToggleListModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getEndpoints"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RemoteEndpointToggleListModel {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Map<String, RemoteEndpointToggleModel> endpoints;

    public RemoteEndpointToggleListModel(@JsonProperty("endpoints") Map<String, RemoteEndpointToggleModel> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.endpoints = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RemoteEndpointToggleListModel(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 85;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                map = MapsKt.emptyMap();
                int i3 = 32 / 0;
            } else {
                map = MapsKt.emptyMap();
            }
            int i4 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 % 4;
            } else {
                int i6 = 2 % 2;
            }
        }
        this(map);
    }

    public final String toString() {
        int i = 2 % 2;
        Map<String, RemoteEndpointToggleModel> map = this.endpoints;
        StringBuilder sb = new StringBuilder("RemoteEndpointToggleListModel(endpoints=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.endpoints.hashCode();
        int i4 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final Map<String, RemoteEndpointToggleModel> getEndpoints() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Map<String, RemoteEndpointToggleModel> map = this.endpoints;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 53;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof RemoteEndpointToggleListModel)) {
            return false;
        }
        if (Intrinsics.areEqual(this.endpoints, ((RemoteEndpointToggleListModel) other).endpoints)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final RemoteEndpointToggleListModel copy(@JsonProperty("endpoints") Map<String, RemoteEndpointToggleModel> endpoints) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(endpoints, "");
        RemoteEndpointToggleListModel remoteEndpointToggleListModel = new RemoteEndpointToggleListModel(endpoints);
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return remoteEndpointToggleListModel;
    }

    public final Map<String, RemoteEndpointToggleModel> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Map<String, RemoteEndpointToggleModel> map = this.endpoints;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteEndpointToggleListModel copy$default(RemoteEndpointToggleListModel remoteEndpointToggleListModel, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 119;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            map = remoteEndpointToggleListModel.endpoints;
            int i6 = i4 + 81;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return remoteEndpointToggleListModel.copy(map);
    }

    public RemoteEndpointToggleListModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
