package br.com.xpinc.commons.shared.sse;

import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/shared/sse/SseLinkRequest;", "", "", "type", "platform", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/shared/sse/SseLinkRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getPlatform"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SseLinkRequest {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String platform;
    private final String type;

    public SseLinkRequest(@Json(name = "type") String str, @Json(name = "platform") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.type = str;
        this.platform = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SseLinkRequest(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = "SSE";
            int i2 = ColorUtils + 99;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 61;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            str2 = EventMetricsAggregator.TECHNOLOGY_TYPE;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        String str2 = this.platform;
        StringBuilder sb = new StringBuilder("SseLinkRequest(type=");
        sb.append(str);
        sb.append(", platform=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.type.hashCode() * 31) + this.platform.hashCode();
        int i4 = ColorUtils + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getPlatform() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.platform;
        int i5 = i3 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 9;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SseLinkRequest)) {
            int i7 = ColorUtils + 93;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 6 / 0;
            }
            return false;
        }
        SseLinkRequest sseLinkRequest = (SseLinkRequest) other;
        if (!Intrinsics.areEqual(this.type, sseLinkRequest.type) || !Intrinsics.areEqual(this.platform, sseLinkRequest.platform)) {
            return false;
        }
        int i9 = ColorUtils + 123;
        ColorUtilsCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SseLinkRequest copy(@Json(name = "type") String type, @Json(name = "platform") String platform) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(platform, "");
        SseLinkRequest sseLinkRequest = new SseLinkRequest(type, platform);
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
        return sseLinkRequest;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.platform;
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ SseLinkRequest copy$default(SseLinkRequest sseLinkRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 83;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = sseLinkRequest.type;
            int i5 = i4 + 31;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 21;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str2 = sseLinkRequest.platform;
        }
        return sseLinkRequest.copy(str, str2);
    }

    public SseLinkRequest() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
