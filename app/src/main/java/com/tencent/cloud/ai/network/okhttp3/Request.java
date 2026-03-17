package com.tencent.cloud.ai.network.okhttp3;

import com.tencent.cloud.ai.network.okhttp3.o;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Request {
    public final p ColorUtils;
    public final String ColorUtilsCompanion;

    @Nullable
    public final RequestBody FlutterError;
    public final o IsEnabledMessage;
    public final Map<Class<?>, Object> IsEnabledMessageCompanion;

    @Nullable
    public volatile d Messages_gKt;

    public static class Builder {
        public Map<Class<?>, Object> ColorUtils;
        public String ColorUtilsCompanion;

        @Nullable
        public p FlutterError;
        public o.a IsEnabledMessage;

        @Nullable
        public RequestBody IsEnabledMessageCompanion;

        public Builder() {
            this.ColorUtils = Collections.emptyMap();
            this.ColorUtilsCompanion = "GET";
            this.IsEnabledMessage = new o.a();
        }

        public final Builder FlutterError(String str, @Nullable RequestBody requestBody) {
            if (str == null) {
                throw new NullPointerException("method == null");
            }
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (requestBody != null && !com.tencent.cloud.ai.network.okhttp3.internal.d.FlutterError(str)) {
                StringBuilder sb = new StringBuilder("method ");
                sb.append(str);
                sb.append(" must not have a request body.");
                throw new IllegalArgumentException(sb.toString());
            }
            if (requestBody != null || (!str.equals("POST") && !str.equals("PUT") && !str.equals("PATCH") && !str.equals("PROPPATCH") && !str.equals("REPORT"))) {
                this.ColorUtilsCompanion = str;
                this.IsEnabledMessageCompanion = requestBody;
                return this;
            }
            StringBuilder sb2 = new StringBuilder("method ");
            sb2.append(str);
            sb2.append(" must have a request body.");
            throw new IllegalArgumentException(sb2.toString());
        }

        public final Builder ColorUtilsCompanion(String str, String str2) {
            o.a aVar = this.IsEnabledMessage;
            o.FlutterError(str);
            o.ColorUtils(str2, str);
            aVar.ColorUtils.add(str);
            aVar.ColorUtils.add(str2.trim());
            return this;
        }

        public final Builder IsEnabledMessage(String str, String str2) {
            o.a aVar = this.IsEnabledMessage;
            o.FlutterError(str);
            o.ColorUtils(str2, str);
            aVar.FlutterError(str);
            aVar.ColorUtils.add(str);
            aVar.ColorUtils.add(str2.trim());
            return this;
        }

        public Builder(Request request) {
            Map<Class<?>, Object> linkedHashMap;
            this.ColorUtils = Collections.emptyMap();
            this.FlutterError = request.ColorUtils;
            this.ColorUtilsCompanion = request.ColorUtilsCompanion;
            this.IsEnabledMessageCompanion = request.FlutterError;
            if (request.IsEnabledMessageCompanion.isEmpty()) {
                linkedHashMap = Collections.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap<>(request.IsEnabledMessageCompanion);
            }
            this.ColorUtils = linkedHashMap;
            o oVar = request.IsEnabledMessage;
            o.a aVar = new o.a();
            Collections.addAll(aVar.ColorUtils, oVar.IsEnabledMessage);
            this.IsEnabledMessage = aVar;
        }
    }

    public Request(Builder builder) {
        this.ColorUtils = builder.FlutterError;
        this.ColorUtilsCompanion = builder.ColorUtilsCompanion;
        this.IsEnabledMessage = new o(builder.IsEnabledMessage);
        this.FlutterError = builder.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError(builder.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", url=");
        sb.append(this.ColorUtils);
        sb.append(", tags=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append('}');
        return sb.toString();
    }
}
