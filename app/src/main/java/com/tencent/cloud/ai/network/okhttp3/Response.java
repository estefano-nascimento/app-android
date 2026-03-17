package com.tencent.cloud.ai.network.okhttp3;

import com.tencent.cloud.ai.network.okhttp3.o;
import java.io.Closeable;
import java.util.Collections;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Response implements Closeable {
    public final long ArtificialStackFrames;
    public final q ColorUtils;
    public final int ColorUtilsCompanion;
    public final Request FlutterError;
    public final String IsEnabledMessage;

    @Nullable
    public final n IsEnabledMessageCompanion;
    public final o Messages_gKt;

    @Nullable
    public final Response ToggleMessage;

    @Nullable
    public final ResponseBody ToggleMessageCompanion;

    @Nullable
    public final Response WakelockPlusApi;

    @Nullable
    public volatile d WakelockPlusApiCodec;

    @Nullable
    public final Response WakelockPlusApiCompanion;
    public final long WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Nullable
    public final com.tencent.cloud.ai.network.okhttp3.internal.connection.b WakelockPlusApiCompanioncodec2;

    public static class Builder {
        public int ColorUtils;

        @Nullable
        public n ColorUtilsCompanion;

        @Nullable
        public ResponseBody FlutterError;

        @Nullable
        public Response IsEnabledMessage;

        @Nullable
        public com.tencent.cloud.ai.network.okhttp3.internal.connection.b IsEnabledMessageCompanion;

        @Nullable
        public q Messages_gKt;
        public String ToggleMessage;

        @Nullable
        public Response ToggleMessageCompanion;
        public o.a WakelockPlusApi;

        @Nullable
        public Response WakelockPlusApiCompanion;

        @Nullable
        public Request WakelockPlusApiCompanionExternalSyntheticLambda0;
        public long WakelockPlusApiCompanionExternalSyntheticLambda1;
        public long WakelockPlusApiCompanioncodec2;

        public Builder() {
            this.ColorUtils = -1;
            this.WakelockPlusApi = new o.a();
        }

        public static void IsEnabledMessage(String str, Response response) {
            if (response.ToggleMessageCompanion != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(".body != null");
                throw new IllegalArgumentException(sb.toString());
            }
            if (response.WakelockPlusApi != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(".networkResponse != null");
                throw new IllegalArgumentException(sb2.toString());
            }
            if (response.WakelockPlusApiCompanion != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(".cacheResponse != null");
                throw new IllegalArgumentException(sb3.toString());
            }
            if (response.ToggleMessage == null) {
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            sb4.append(".priorResponse != null");
            throw new IllegalArgumentException(sb4.toString());
        }

        public final Builder ColorUtils(String str, String str2) {
            o.a aVar = this.WakelockPlusApi;
            o.FlutterError(str);
            o.ColorUtils(str2, str);
            aVar.ColorUtils.add(str);
            aVar.ColorUtils.add(str2.trim());
            return this;
        }

        public final Response ColorUtils() {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.Messages_gKt == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.ColorUtils >= 0) {
                if (this.ToggleMessage != null) {
                    return new Response(this);
                }
                throw new IllegalStateException("message == null");
            }
            StringBuilder sb = new StringBuilder("code < 0: ");
            sb.append(this.ColorUtils);
            throw new IllegalStateException(sb.toString());
        }

        public Builder(Response response) {
            this.ColorUtils = -1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = response.FlutterError;
            this.Messages_gKt = response.ColorUtils;
            this.ColorUtils = response.ColorUtilsCompanion;
            this.ToggleMessage = response.IsEnabledMessage;
            this.ColorUtilsCompanion = response.IsEnabledMessageCompanion;
            o oVar = response.Messages_gKt;
            o.a aVar = new o.a();
            Collections.addAll(aVar.ColorUtils, oVar.IsEnabledMessage);
            this.WakelockPlusApi = aVar;
            this.FlutterError = response.ToggleMessageCompanion;
            this.ToggleMessageCompanion = response.WakelockPlusApi;
            this.IsEnabledMessage = response.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = response.ToggleMessage;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = response.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanioncodec2 = response.ArtificialStackFrames;
            this.IsEnabledMessageCompanion = response.WakelockPlusApiCompanioncodec2;
        }
    }

    public Response(Builder builder) {
        this.FlutterError = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.ColorUtils = builder.Messages_gKt;
        this.ColorUtilsCompanion = builder.ColorUtils;
        this.IsEnabledMessage = builder.ToggleMessage;
        this.IsEnabledMessageCompanion = builder.ColorUtilsCompanion;
        this.Messages_gKt = new o(builder.WakelockPlusApi);
        this.ToggleMessageCompanion = builder.FlutterError;
        this.WakelockPlusApi = builder.ToggleMessageCompanion;
        this.WakelockPlusApiCompanion = builder.IsEnabledMessage;
        this.ToggleMessage = builder.WakelockPlusApiCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.ArtificialStackFrames = builder.WakelockPlusApiCompanioncodec2;
        this.WakelockPlusApiCompanioncodec2 = builder.IsEnabledMessageCompanion;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Response{protocol=");
        sb.append(this.ColorUtils);
        sb.append(", code=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", message=");
        sb.append(this.IsEnabledMessage);
        sb.append(", url=");
        sb.append(this.FlutterError.ColorUtils);
        sb.append('}');
        return sb.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ResponseBody responseBody = this.ToggleMessageCompanion;
        if (responseBody != null) {
            responseBody.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }
}
