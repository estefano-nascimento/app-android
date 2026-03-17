package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventCoder;
import com.adobe.marketing.mobile.services.DataEntity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
final class IdentityHit {
    private static final String EVENT = "EVENT";
    private static final String URL = "URL";
    private final Event event;
    private final String url;

    IdentityHit(String str, Event event) {
        this.url = str;
        this.event = event;
    }

    final DataEntity toDataEntity() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(URL, this.url);
            jSONObject.put(EVENT, EventCoder.encode(this.event));
            return new DataEntity(jSONObject.toString());
        } catch (JSONException unused) {
            return null;
        }
    }

    static IdentityHit fromDataEntity(DataEntity dataEntity) {
        if (dataEntity == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(dataEntity.getData());
            return new IdentityHit(jSONObject.getString(URL), EventCoder.decode(jSONObject.getString(EVENT)));
        } catch (JSONException unused) {
            return null;
        }
    }

    final String getUrl() {
        return this.url;
    }

    final Event getEvent() {
        return this.event;
    }
}
