package com.tencent.cloud.ai.network.okhttp3;

import com.tencent.cloud.ai.network.okhttp3.Dns;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface Dns {
    public static final Dns ColorUtilsCompanion = new Dns() { // from class: com.tencent.cloud.ai.network.okhttp3.Dns$$ExternalSyntheticLambda0
        @Override // com.tencent.cloud.ai.network.okhttp3.Dns
        public final List lookup(String str) {
            return Dns.CC.IsEnabledMessageCompanion(str);
        }
    };

    List<InetAddress> lookup(String str);

    /* JADX INFO: renamed from: com.tencent.cloud.ai.network.okhttp3.Dns$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ List IsEnabledMessageCompanion(String str) throws UnknownHostException {
            if (str == null) {
                throw new UnknownHostException("hostname == null");
            }
            try {
                return Arrays.asList(InetAddress.getAllByName(str));
            } catch (NullPointerException e) {
                StringBuilder sb = new StringBuilder("Broken system behaviour for dns lookup of ");
                sb.append(str);
                UnknownHostException unknownHostException = new UnknownHostException(sb.toString());
                unknownHostException.initCause(e);
                throw unknownHostException;
            }
        }

        static {
            Dns dns = Dns.ColorUtilsCompanion;
        }
    }
}
