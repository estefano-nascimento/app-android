package com.tencent.cloud.ai.network.okhttp3;

import com.dynatrace.android.agent.Global;
import com.tencent.cloud.ai.network.okio.ByteString;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes10.dex */
public final class e {
    public static final e IsEnabledMessageCompanion = new e(new LinkedHashSet(new ArrayList()), null);
    public final Set<a> ColorUtilsCompanion;

    @Nullable
    public final com.tencent.cloud.ai.network.okhttp3.internal.tls.c IsEnabledMessage;

    public static final class a {
        public final ByteString ColorUtils;
        public final String ColorUtilsCompanion;
        public final String IsEnabledMessage;

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            String str = ((a) obj).ColorUtilsCompanion;
            throw null;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    public e(Set<a> set, @Nullable com.tencent.cloud.ai.network.okhttp3.internal.tls.c cVar) {
        this.ColorUtilsCompanion = set;
        this.IsEnabledMessage = cVar;
    }

    public final void FlutterError(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List listEmptyList = Collections.emptyList();
        Iterator<a> it = this.ColorUtilsCompanion.iterator();
        if (it.hasNext()) {
            it.next();
            throw null;
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        com.tencent.cloud.ai.network.okhttp3.internal.tls.c cVar = this.IsEnabledMessage;
        if (cVar != null) {
            list = cVar.IsEnabledMessage(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i);
            int size2 = listEmptyList.size();
            ByteString byteStringColorUtils = null;
            ByteString byteStringIsEnabledMessageCompanion = null;
            for (int i2 = 0; i2 < size2; i2++) {
                a aVar = (a) listEmptyList.get(i2);
                if (aVar.IsEnabledMessage.equals("sha256/")) {
                    if (byteStringColorUtils == null) {
                        byteStringColorUtils = ByteString.IsEnabledMessageCompanion(x509Certificate.getPublicKey().getEncoded()).ColorUtils();
                    }
                    if (aVar.ColorUtils.equals(byteStringColorUtils)) {
                        return;
                    }
                } else {
                    if (!aVar.IsEnabledMessage.equals("sha1/")) {
                        StringBuilder sb = new StringBuilder("unsupported hashAlgorithm: ");
                        sb.append(aVar.IsEnabledMessage);
                        throw new AssertionError(sb.toString());
                    }
                    if (byteStringIsEnabledMessageCompanion == null) {
                        byteStringIsEnabledMessageCompanion = ByteString.IsEnabledMessageCompanion(x509Certificate.getPublicKey().getEncoded()).IsEnabledMessageCompanion();
                    }
                    if (aVar.ColorUtils.equals(byteStringIsEnabledMessageCompanion)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
            sb2.append("\n    ");
            sb2.append(IsEnabledMessageCompanion(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(str);
        sb2.append(Global.COLON);
        int size4 = listEmptyList.size();
        for (int i4 = 0; i4 < size4; i4++) {
            a aVar2 = (a) listEmptyList.get(i4);
            sb2.append("\n    ");
            sb2.append(aVar2);
        }
        throw new SSLPeerUnverifiedException(sb2.toString());
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (Objects.equals(this.IsEnabledMessage, eVar.IsEnabledMessage) && this.ColorUtilsCompanion.equals(eVar.ColorUtilsCompanion)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Objects.hashCode(this.IsEnabledMessage) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    public static String IsEnabledMessageCompanion(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            StringBuilder sb = new StringBuilder("sha256/");
            sb.append(ByteString.IsEnabledMessageCompanion(((X509Certificate) certificate).getPublicKey().getEncoded()).ColorUtils().IsEnabledMessage());
            return sb.toString();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }
}
