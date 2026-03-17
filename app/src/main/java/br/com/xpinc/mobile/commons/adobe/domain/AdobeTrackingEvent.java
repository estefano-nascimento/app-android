package br.com.xpinc.mobile.commons.adobe.domain;

import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/adobe/domain/AdobeTrackingEvent;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "ColorUtilsCompanion", "()Ljava/util/Map;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdobeTrackingEvent {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public AdobeTrackingEvent(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessage = str;
        this.ColorUtils = str2;
    }

    public final Map<String, Object> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Map<String, Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("_xpi", MapsKt.mapOf(TuplesKt.to("deepLink", MapsKt.mapOf(TuplesKt.to("url", this.ColorUtils))), TuplesKt.to("identities", MapsKt.mapOf(TuplesKt.to("ECID", this.IsEnabledMessage))))), TuplesKt.to(FlutterAEPCoreDataBridge.EVENT_TYPE_KEY, "DeepLinkOpened"), TuplesKt.to("identityMap", MapsKt.mapOf(TuplesKt.to("ECID", CollectionsKt.listOf(MapsKt.mapOf(TuplesKt.to("authenticatedState", "ambiguous"), TuplesKt.to("id", this.IsEnabledMessage), TuplesKt.to("primary", Boolean.TRUE)))))));
        int i4 = ColorUtils + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return mapMapOf;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("AdobeTrackingEvent(IsEnabledMessage=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 99 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.IsEnabledMessage.hashCode() * 31) + this.ColorUtils.hashCode();
        int i4 = IsEnabledMessage + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == p0) {
            return true;
        }
        if (p0 instanceof AdobeTrackingEvent) {
            AdobeTrackingEvent adobeTrackingEvent = (AdobeTrackingEvent) p0;
            return Intrinsics.areEqual(this.IsEnabledMessage, adobeTrackingEvent.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, adobeTrackingEvent.ColorUtils);
        }
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }
}
