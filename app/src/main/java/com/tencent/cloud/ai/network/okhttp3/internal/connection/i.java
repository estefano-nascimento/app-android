package com.tencent.cloud.ai.network.okhttp3.internal.connection;

import com.tencent.cloud.ai.network.okhttp3.Call;
import com.tencent.cloud.ai.network.okhttp3.m;
import com.tencent.cloud.ai.network.okhttp3.p;
import com.tencent.cloud.ai.network.okhttp3.s;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class i {
    public final com.tencent.cloud.ai.network.okhttp3.a ColorUtils;
    public final Call ColorUtilsCompanion;
    public final m FlutterError;
    public final g IsEnabledMessage;
    public List<Proxy> IsEnabledMessageCompanion;
    public int Messages_gKt;
    public List<InetSocketAddress> ToggleMessageCompanion = Collections.emptyList();
    public final List<s> ToggleMessage = new ArrayList();

    public static final class a {
        public int ColorUtils = 0;
        public final List<s> IsEnabledMessageCompanion;

        public a(List<s> list) {
            this.IsEnabledMessageCompanion = list;
        }
    }

    public i(com.tencent.cloud.ai.network.okhttp3.a aVar, g gVar, Call call, m mVar) {
        this.IsEnabledMessageCompanion = Collections.emptyList();
        this.ColorUtils = aVar;
        this.IsEnabledMessage = gVar;
        this.ColorUtilsCompanion = call;
        this.FlutterError = mVar;
        p pVar = aVar.ColorUtilsCompanion;
        Proxy proxy = aVar.ToggleMessage;
        if (proxy != null) {
            this.IsEnabledMessageCompanion = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = aVar.WakelockPlusApi.select(pVar.WakelockPlusApiCompanion());
            this.IsEnabledMessageCompanion = (listSelect == null || listSelect.isEmpty()) ? Collections.unmodifiableList(Arrays.asList((Object[]) new Proxy[]{Proxy.NO_PROXY}.clone())) : com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(listSelect);
        }
        this.Messages_gKt = 0;
    }
}
