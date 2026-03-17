package com.tencent.cloud.ai.network.okhttp3.internal.http;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.tencent.cloud.ai.network.okhttp3.Call;
import com.tencent.cloud.ai.network.okhttp3.Interceptor;
import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.internal.connection.j;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RealInterceptorChain implements Interceptor.Chain {

    @Nullable
    public final com.tencent.cloud.ai.network.okhttp3.internal.connection.b ColorUtils;
    public final List<Interceptor> ColorUtilsCompanion;
    public final j FlutterError;
    public final int IsEnabledMessage;
    public final Request IsEnabledMessageCompanion;
    public final int Messages_gKt;
    public final int ToggleMessage;
    public final Call ToggleMessageCompanion;
    public int WakelockPlusApi;
    public final int WakelockPlusApiCompanion;

    public RealInterceptorChain(List<Interceptor> list, j jVar, @Nullable com.tencent.cloud.ai.network.okhttp3.internal.connection.b bVar, int i, Request request, Call call, int i2, int i3, int i4) {
        this.ColorUtilsCompanion = list;
        this.FlutterError = jVar;
        this.ColorUtils = bVar;
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = request;
        this.ToggleMessageCompanion = call;
        this.ToggleMessage = i2;
        this.Messages_gKt = i3;
        this.WakelockPlusApiCompanion = i4;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain
    public final Interceptor.Chain ColorUtilsCompanion(int i, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.ToggleMessage, com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, i, timeUnit), this.WakelockPlusApiCompanion);
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain
    public final Interceptor.Chain FlutterError(int i, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.ToggleMessage, this.Messages_gKt, com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, i, timeUnit));
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain
    public final Response IsEnabledMessage(Request request) {
        return ColorUtilsCompanion(request, this.FlutterError, this.ColorUtils);
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain
    public final Interceptor.Chain IsEnabledMessageCompanion(int i, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, i, timeUnit), this.Messages_gKt, this.WakelockPlusApiCompanion);
    }

    public final Response ColorUtilsCompanion(Request request, j jVar, @Nullable com.tencent.cloud.ai.network.okhttp3.internal.connection.b bVar) {
        if (this.IsEnabledMessage >= this.ColorUtilsCompanion.size()) {
            throw new AssertionError();
        }
        this.WakelockPlusApi++;
        com.tencent.cloud.ai.network.okhttp3.internal.connection.b bVar2 = this.ColorUtils;
        if (bVar2 != null && !bVar2.IsEnabledMessageCompanion.FlutterError().ColorUtils(request.ColorUtils)) {
            StringBuilder sb = new StringBuilder("network interceptor ");
            sb.append(this.ColorUtilsCompanion.get(this.IsEnabledMessage - 1));
            sb.append(" must retain the same host and port");
            throw new IllegalStateException(sb.toString());
        }
        if (this.ColorUtils != null && this.WakelockPlusApi > 1) {
            StringBuilder sb2 = new StringBuilder("network interceptor ");
            sb2.append(this.ColorUtilsCompanion.get(this.IsEnabledMessage - 1));
            sb2.append(" must call proceed() exactly once");
            throw new IllegalStateException(sb2.toString());
        }
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.ColorUtilsCompanion, jVar, bVar, this.IsEnabledMessage + 1, request, this.ToggleMessageCompanion, this.ToggleMessage, this.Messages_gKt, this.WakelockPlusApiCompanion);
        Interceptor interceptor = this.ColorUtilsCompanion.get(this.IsEnabledMessage);
        Response responseIntercept = interceptor.intercept(realInterceptorChain);
        if (bVar != null) {
            if (this.IsEnabledMessage + 1 < this.ColorUtilsCompanion.size() && realInterceptorChain.WakelockPlusApi != 1) {
                StringBuilder sb3 = new StringBuilder("network interceptor ");
                sb3.append(interceptor);
                sb3.append(" must call proceed() exactly once");
                throw new IllegalStateException(sb3.toString());
            }
        }
        if (responseIntercept == null) {
            StringBuilder sb4 = new StringBuilder("interceptor ");
            sb4.append(interceptor);
            sb4.append(" returned null");
            throw new NullPointerException(sb4.toString());
        }
        if (responseIntercept.ToggleMessageCompanion != null) {
            return responseIntercept;
        }
        StringBuilder sb5 = new StringBuilder("interceptor ");
        sb5.append(interceptor);
        sb5.append(" returned a response with no body");
        throw new IllegalStateException(sb5.toString());
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain
    public final int ColorUtils() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain
    public final Request IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain
    public final int FlutterError() {
        return this.Messages_gKt;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor.Chain
    public final int IsEnabledMessageCompanion() {
        return this.ToggleMessage;
    }
}
