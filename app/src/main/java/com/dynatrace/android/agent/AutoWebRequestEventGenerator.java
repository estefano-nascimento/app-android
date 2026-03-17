package com.dynatrace.android.agent;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;
import kotlin.UByte$$ExternalSyntheticBackport0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AutoWebRequestEventGenerator extends WebRequestEventGenerator {
    @Override // com.dynatrace.android.agent.WebRequestEventGenerator
    JSONObject generateAdditionalData(JSONObject jSONObject) throws JSONException {
        jSONObject.put("http.request.method", this.httpRequestMethod);
        if (this.networkProtocolName != null && this.networkProtocolName.startsWith("http")) {
            jSONObject.put("network.protocol.name", "http");
        } else {
            jSONObject.put("network.protocol.name", this.networkProtocolName);
        }
        if (this.httpResponseReasonPhrase != null && !this.httpResponseReasonPhrase.isEmpty()) {
            jSONObject.put("http.response.reason_phrase", this.httpResponseReasonPhrase);
        }
        if (this.exception != null) {
            jSONObject.put("has_exception", true);
            StringWriter stringWriter = new StringWriter();
            this.exception.printStackTrace(new PrintWriter(stringWriter));
            jSONObject.put("exception.stack_trace", stringWriter.toString());
            jSONObject.put("exception.type", this.exception.getClass().getName());
            jSONObject.put("exception.message", this.exception.getMessage());
            jSONObject.put("has_error", true);
            jSONObject.put("has_failed_request", true);
        }
        if (this.responseHeaders != null) {
            for (Map.Entry<String, List<String>> entry : this.responseHeaders.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    jSONObject.put("http.response.header." + key.toLowerCase(), UByte$$ExternalSyntheticBackport0.m(", ", entry.getValue()));
                }
            }
        }
        if (this.requestHeaders != null) {
            for (Map.Entry<String, List<String>> entry2 : this.requestHeaders.entrySet()) {
                String key2 = entry2.getKey();
                if (key2 != null) {
                    jSONObject.put("http.request.header." + key2.toLowerCase(), UByte$$ExternalSyntheticBackport0.m(", ", entry2.getValue()));
                }
            }
        }
        return jSONObject;
    }
}
