package br.com.xpinc.mobile.commons.network.ret.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/ret/model/RemoteEndpointToggleModel;", "", "", "baseURL", "rewritePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/network/ret/model/RemoteEndpointToggleModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBaseURL", "getRewritePath"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RemoteEndpointToggleModel {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String baseURL;
    private final String rewritePath;

    public RemoteEndpointToggleModel(@JsonProperty("baseURL") String str, @JsonProperty("rewritePath") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.baseURL = str;
        this.rewritePath = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.baseURL;
        String str2 = this.rewritePath;
        StringBuilder sb = new StringBuilder("RemoteEndpointToggleModel(baseURL=");
        sb.append(str);
        sb.append(", rewritePath=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.baseURL.hashCode();
        String str = this.rewritePath;
        if (str == null) {
            int i3 = ColorUtils + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode2 = str.hashCode();
            int i5 = ColorUtils + 87;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode2;
        }
        return (iHashCode * 31) + i;
    }

    public final String getRewritePath() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.rewritePath;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBaseURL() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.baseURL;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteEndpointToggleModel)) {
            return false;
        }
        RemoteEndpointToggleModel remoteEndpointToggleModel = (RemoteEndpointToggleModel) other;
        if (Intrinsics.areEqual(this.baseURL, remoteEndpointToggleModel.baseURL)) {
            if (!Intrinsics.areEqual(this.rewritePath, remoteEndpointToggleModel.rewritePath)) {
                return false;
            }
            int i2 = ColorUtils + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 49 / 0;
            }
            return true;
        }
        int i4 = ColorUtils + 35;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 3;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 25 / 0;
        }
        return false;
    }

    public final RemoteEndpointToggleModel copy(@JsonProperty("baseURL") String baseURL, @JsonProperty("rewritePath") String rewritePath) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(baseURL, "");
        RemoteEndpointToggleModel remoteEndpointToggleModel = new RemoteEndpointToggleModel(baseURL, rewritePath);
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return remoteEndpointToggleModel;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.rewritePath;
        int i4 = i3 + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.baseURL;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ RemoteEndpointToggleModel copy$default(RemoteEndpointToggleModel remoteEndpointToggleModel, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = remoteEndpointToggleModel.baseURL;
        }
        if ((i & 2) != 0) {
            str2 = remoteEndpointToggleModel.rewritePath;
            int i5 = i3 + 73;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return remoteEndpointToggleModel.copy(str, str2);
    }
}
