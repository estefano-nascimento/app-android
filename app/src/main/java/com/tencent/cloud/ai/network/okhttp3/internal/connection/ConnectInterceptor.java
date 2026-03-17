package com.tencent.cloud.ai.network.okhttp3.internal.connection;

import com.tencent.cloud.ai.network.helper.AiOkHttpHelper;
import com.tencent.cloud.ai.network.helper.NetworkLogger;
import com.tencent.cloud.ai.network.okhttp3.Interceptor;
import com.tencent.cloud.ai.network.okhttp3.OkHttpClient;
import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.internal.http.RealInterceptorChain;
import com.tencent.cloud.ai.network.okhttp3.internal.http2.o;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public final class ConnectInterceptor implements Interceptor {
    public final OkHttpClient FlutterError;

    public ConnectInterceptor(OkHttpClient okHttpClient) {
        this.FlutterError = okHttpClient;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws Throwable {
        com.tencent.cloud.ai.network.okhttp3.internal.http.a aVar;
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.IsEnabledMessageCompanion;
        j jVar = realInterceptorChain.FlutterError;
        boolean zEquals = request.ColorUtilsCompanion.equals("GET");
        synchronized (jVar.ColorUtils) {
            if (jVar.ICustomTabsCallbackDefault) {
                throw new IllegalStateException("released");
            }
            if (jVar.ArtificialStackFrames != null) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
        }
        c cVar = jVar.ToggleMessageCompanion;
        OkHttpClient okHttpClient = jVar.IsEnabledMessage;
        try {
            e eVarIsEnabledMessage = cVar.IsEnabledMessage(chain.IsEnabledMessageCompanion(), chain.FlutterError(), chain.ColorUtils(), okHttpClient.IsEnabledMessageCompanion, okHttpClient.ICustomTabsServiceStubProxy, !zEquals);
            if (eVarIsEnabledMessage.WakelockPlusApiCompanion != null) {
                aVar = new o(okHttpClient, eVarIsEnabledMessage, chain, eVarIsEnabledMessage.WakelockPlusApiCompanion);
            } else {
                eVarIsEnabledMessage.ColorUtilsCompanion.setSoTimeout(chain.FlutterError());
                eVarIsEnabledMessage.Messages_gKt.IsEnabledMessage().IsEnabledMessage(chain.FlutterError(), TimeUnit.MILLISECONDS);
                eVarIsEnabledMessage.ToggleMessageCompanion.IsEnabledMessage().IsEnabledMessage(chain.ColorUtils(), TimeUnit.MILLISECONDS);
                aVar = new com.tencent.cloud.ai.network.okhttp3.internal.http1.a(okHttpClient, eVarIsEnabledMessage, eVarIsEnabledMessage.Messages_gKt, eVarIsEnabledMessage.ToggleMessageCompanion);
            }
            InetSocketAddress inetSocketAddress = aVar.FlutterError().FlutterError.ColorUtilsCompanion;
            if (inetSocketAddress != null) {
                AiOkHttpHelper aiOkHttpHelperIsEnabledMessageCompanion = AiOkHttpHelper.IsEnabledMessageCompanion();
                StringBuilder sb = new StringBuilder("socketAddress:");
                sb.append(inetSocketAddress);
                NetworkLogger.IsEnabledMessageCompanion("AiOkHttpHelper", sb.toString(), aiOkHttpHelperIsEnabledMessageCompanion.ColorUtilsCompanion);
            }
            b bVar = new b(jVar, jVar.IsEnabledMessageCompanion, jVar.FlutterError, jVar.ToggleMessageCompanion, aVar);
            synchronized (jVar.ColorUtils) {
                jVar.ArtificialStackFrames = bVar;
                jVar.WakelockPlusApiCompanioncodec2 = false;
                jVar.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
            }
            return realInterceptorChain.ColorUtilsCompanion(request, jVar, bVar);
        } catch (h e) {
            cVar.IsEnabledMessage();
            throw e;
        } catch (IOException e2) {
            cVar.IsEnabledMessage();
            throw new h(e2);
        }
    }
}
