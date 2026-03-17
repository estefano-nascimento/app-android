package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonValue;
import com.google.android.gms.common.Scopes;

/* JADX INFO: loaded from: classes9.dex */
public enum JsonValueFormat {
    COLOR(TtmlNode.ATTR_TTS_COLOR),
    DATE("date"),
    DATE_TIME("date-time"),
    EMAIL(Scopes.EMAIL),
    HOST_NAME("host-name"),
    IP_ADDRESS("ip-address"),
    IPV6("ipv6"),
    PHONE("phone"),
    REGEX("regex"),
    STYLE("style"),
    TIME("time"),
    URI("uri"),
    UTC_MILLISEC("utc-millisec"),
    UUID(MobileIdentitiesProvider.SharedStateKeys.Audience.UUID);

    private final String _desc;

    JsonValueFormat(String str) {
        this._desc = str;
    }

    @Override // java.lang.Enum
    @JsonValue
    public final String toString() {
        return this._desc;
    }
}
