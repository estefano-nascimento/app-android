package com.tencent.cloud.ai.network.okhttp3;

import com.tencent.cloud.ai.network.okhttp3.m;
import com.tencent.cloud.ai.network.okhttp3.o;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes10.dex */
public class OkHttpClient implements Cloneable {
    public final l ArtificialStackFrames;
    public final Dispatcher ColorUtilsCompanion;
    public final SSLSocketFactory CoroutineDebuggingKt;
    public final int FlutterError;
    public final com.tencent.cloud.ai.network.okhttp3.internal.tls.c ICustomTabsCallback;
    public final HostnameVerifier ICustomTabsCallbackDefault;
    public final Dns ICustomTabsCallbackStub;
    public final i ICustomTabsCallbackStubProxy;
    public final b ICustomTabsCallback_Parcel;
    public final boolean ICustomTabsService;
    public final b ICustomTabsServiceDefault;
    public final int ICustomTabsServiceStub;
    public final boolean ICustomTabsServiceStubProxy;
    public final boolean ICustomTabsService_Parcel;
    public final int IEngagementSignalsCallback;
    public final int IEngagementSignalsCallbackDefault;
    public final int IsEnabledMessageCompanion;
    public final List<Interceptor> Messages_gKt;

    @Nullable
    public final Proxy ToggleMessage;
    public final List<j> ToggleMessageCompanion;
    public final List<Interceptor> WakelockPlusApi;

    @Nullable
    public final com.tencent.cloud.ai.network.okhttp3.internal.cache.d WakelockPlusApiCodec;
    public final List<q> WakelockPlusApiCompanion;
    public final ProxySelector WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final m.b WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Nullable
    public final c WakelockPlusApiCompanioncodec2;
    public final SocketFactory _BOUNDARY;
    public final e _CREATION;
    public static final List<q> IsEnabledMessage = com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(q.HTTP_2, q.HTTP_1_1);
    public static final List<j> ColorUtils = Collections.unmodifiableList(Arrays.asList((Object[]) new j[]{j.ColorUtils, j.IsEnabledMessage}.clone()));

    public static final class Builder {
        public boolean ArtificialStackFrames;

        @Nullable
        public com.tencent.cloud.ai.network.okhttp3.internal.tls.c ColorUtils;
        public int ColorUtilsCompanion;

        @Nullable
        public com.tencent.cloud.ai.network.okhttp3.internal.cache.d CoroutineDebuggingKt;
        public b FlutterError;
        public SocketFactory ICustomTabsCallbackStub;
        public boolean ICustomTabsCallbackStubProxy;
        public ProxySelector ICustomTabsCallback_Parcel;
        public b ICustomTabsService;
        public int ICustomTabsServiceDefault;

        @Nullable
        public SSLSocketFactory ICustomTabsServiceStub;
        public int IEngagementSignalsCallback;
        public int IsEnabledMessage;
        public e IsEnabledMessageCompanion;
        public i ToggleMessage;
        public Dns ToggleMessageCompanion;
        public l WakelockPlusApiCompanion;
        public HostnameVerifier WakelockPlusApiCompanionExternalSyntheticLambda0;
        public boolean WakelockPlusApiCompanioncodec2;
        public int _BOUNDARY;

        @Nullable
        public Proxy _CREATION;
        public final List<Interceptor> WakelockPlusApiCodec = new ArrayList();
        public final List<Interceptor> ICustomTabsCallback = new ArrayList();
        public Dispatcher Messages_gKt = new Dispatcher();
        public List<q> ICustomTabsCallbackDefault = OkHttpClient.IsEnabledMessage;
        public List<j> WakelockPlusApi = OkHttpClient.ColorUtils;
        public m.b WakelockPlusApiCompanionExternalSyntheticLambda1 = m.IsEnabledMessageCompanion(m.IsEnabledMessage);

        public Builder() {
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.ICustomTabsCallback_Parcel = proxySelector;
            if (proxySelector == null) {
                this.ICustomTabsCallback_Parcel = new com.tencent.cloud.ai.network.okhttp3.internal.proxy.a();
            }
            this.WakelockPlusApiCompanion = l.IsEnabledMessageCompanion;
            this.ICustomTabsCallbackStub = SocketFactory.getDefault();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = com.tencent.cloud.ai.network.okhttp3.internal.tls.d.IsEnabledMessage;
            this.IsEnabledMessageCompanion = e.IsEnabledMessageCompanion;
            b bVar = b.IsEnabledMessageCompanion;
            this.ICustomTabsService = bVar;
            this.FlutterError = bVar;
            this.ToggleMessage = new i();
            this.ToggleMessageCompanion = Dns.ColorUtilsCompanion;
            this.WakelockPlusApiCompanioncodec2 = true;
            this.ArtificialStackFrames = true;
            this.ICustomTabsCallbackStubProxy = true;
            this.IsEnabledMessage = 0;
            this.ColorUtilsCompanion = 10000;
            this.ICustomTabsServiceDefault = 10000;
            this.IEngagementSignalsCallback = 10000;
            this._BOUNDARY = 0;
        }
    }

    public class a extends com.tencent.cloud.ai.network.okhttp3.internal.a {
        @Override // com.tencent.cloud.ai.network.okhttp3.internal.a
        public final com.tencent.cloud.ai.network.okhttp3.internal.connection.f FlutterError(i iVar) {
            return iVar.FlutterError;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.internal.a
        public final void ColorUtils(o.a aVar, String str, String str2) {
            aVar.ColorUtils.add(str);
            aVar.ColorUtils.add(str2.trim());
        }
    }

    static {
        com.tencent.cloud.ai.network.okhttp3.internal.a.ColorUtils = new a();
    }

    public OkHttpClient() {
        this(new Builder());
    }

    private static SSLSocketFactory ColorUtilsCompanion(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextFlutterError = com.tencent.cloud.ai.network.okhttp3.internal.platform.c.ToggleMessage.FlutterError();
            sSLContextFlutterError.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextFlutterError.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }

    public OkHttpClient(Builder builder) {
        boolean z;
        this.ColorUtilsCompanion = builder.Messages_gKt;
        this.ToggleMessage = builder._CREATION;
        this.WakelockPlusApiCompanion = builder.ICustomTabsCallbackDefault;
        List<j> list = builder.WakelockPlusApi;
        this.ToggleMessageCompanion = list;
        this.WakelockPlusApi = com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(builder.WakelockPlusApiCodec);
        this.Messages_gKt = com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(builder.ICustomTabsCallback);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = builder.ICustomTabsCallback_Parcel;
        this.ArtificialStackFrames = builder.WakelockPlusApiCompanion;
        this.WakelockPlusApiCompanioncodec2 = null;
        this.WakelockPlusApiCodec = builder.CoroutineDebuggingKt;
        this._BOUNDARY = builder.ICustomTabsCallbackStub;
        Iterator<j> it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || it.next().ColorUtilsCompanion;
            }
        }
        if (builder.ICustomTabsServiceStub == null && z) {
            X509TrustManager x509TrustManagerIsEnabledMessageCompanion = com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion();
            this.CoroutineDebuggingKt = ColorUtilsCompanion(x509TrustManagerIsEnabledMessageCompanion);
            this.ICustomTabsCallback = com.tencent.cloud.ai.network.okhttp3.internal.tls.c.IsEnabledMessageCompanion(x509TrustManagerIsEnabledMessageCompanion);
        } else {
            this.CoroutineDebuggingKt = builder.ICustomTabsServiceStub;
            this.ICustomTabsCallback = builder.ColorUtils;
        }
        if (this.CoroutineDebuggingKt != null) {
            com.tencent.cloud.ai.network.okhttp3.internal.platform.c.ColorUtilsCompanion();
        }
        this.ICustomTabsCallbackDefault = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        e eVar = builder.IsEnabledMessageCompanion;
        com.tencent.cloud.ai.network.okhttp3.internal.tls.c cVar = this.ICustomTabsCallback;
        this._CREATION = Objects.equals(eVar.IsEnabledMessage, cVar) ? eVar : new e(eVar.ColorUtilsCompanion, cVar);
        this.ICustomTabsServiceDefault = builder.ICustomTabsService;
        this.ICustomTabsCallback_Parcel = builder.FlutterError;
        this.ICustomTabsCallbackStubProxy = builder.ToggleMessage;
        this.ICustomTabsCallbackStub = builder.ToggleMessageCompanion;
        this.ICustomTabsService = builder.WakelockPlusApiCompanioncodec2;
        this.ICustomTabsService_Parcel = builder.ArtificialStackFrames;
        this.ICustomTabsServiceStubProxy = builder.ICustomTabsCallbackStubProxy;
        this.IEngagementSignalsCallbackDefault = builder.IsEnabledMessage;
        this.ICustomTabsServiceStub = builder.ColorUtilsCompanion;
        this.IEngagementSignalsCallback = builder.ICustomTabsServiceDefault;
        this.FlutterError = builder.IEngagementSignalsCallback;
        this.IsEnabledMessageCompanion = builder._BOUNDARY;
        if (this.WakelockPlusApi.contains(null)) {
            StringBuilder sb = new StringBuilder("Null interceptor: ");
            sb.append(this.WakelockPlusApi);
            throw new IllegalStateException(sb.toString());
        }
        if (this.Messages_gKt.contains(null)) {
            StringBuilder sb2 = new StringBuilder("Null network interceptor: ");
            sb2.append(this.Messages_gKt);
            throw new IllegalStateException(sb2.toString());
        }
    }
}
