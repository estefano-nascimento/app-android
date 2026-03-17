package com.tencent.cloud.ai.network.okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes10.dex */
public final class j {
    public static final j ColorUtils;
    public static final g[] FlutterError;
    public static final j IsEnabledMessage;
    public static final g[] IsEnabledMessageCompanion;
    public final boolean ColorUtilsCompanion;

    @Nullable
    public final String[] Messages_gKt;

    @Nullable
    public final String[] ToggleMessage;
    public final boolean WakelockPlusApi;

    static {
        g[] gVarArr = {g.ICustomTabsCallbackDefault, g._BOUNDARY, g._CREATION, g.ToggleMessageCompanion, g.WakelockPlusApiCodec, g.ArtificialStackFrames, g.WakelockPlusApiCompanioncodec2, g.WakelockPlusApiCompanionExternalSyntheticLambda0, g.WakelockPlusApiCompanionExternalSyntheticLambda1};
        IsEnabledMessageCompanion = gVarArr;
        g[] gVarArr2 = {g.ICustomTabsCallbackDefault, g._BOUNDARY, g._CREATION, g.ToggleMessageCompanion, g.WakelockPlusApiCodec, g.ArtificialStackFrames, g.WakelockPlusApiCompanioncodec2, g.WakelockPlusApiCompanionExternalSyntheticLambda0, g.WakelockPlusApiCompanionExternalSyntheticLambda1, g.WakelockPlusApiCompanion, g.Messages_gKt, g.ToggleMessage, g.WakelockPlusApi, g.ColorUtilsCompanion, g.FlutterError, g.IsEnabledMessageCompanion};
        FlutterError = gVarArr2;
        a aVarIsEnabledMessage = new a(true).IsEnabledMessage(gVarArr).IsEnabledMessage(t.TLS_1_3, t.TLS_1_2);
        if (!aVarIsEnabledMessage.IsEnabledMessage) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        aVarIsEnabledMessage.FlutterError = true;
        new j(aVarIsEnabledMessage);
        a aVarIsEnabledMessage2 = new a(true).IsEnabledMessage(gVarArr2).IsEnabledMessage(t.TLS_1_3, t.TLS_1_2);
        if (!aVarIsEnabledMessage2.IsEnabledMessage) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        aVarIsEnabledMessage2.FlutterError = true;
        ColorUtils = new j(aVarIsEnabledMessage2);
        a aVarIsEnabledMessage3 = new a(true).IsEnabledMessage(gVarArr2).IsEnabledMessage(t.TLS_1_3, t.TLS_1_2, t.TLS_1_1, t.TLS_1_0);
        if (!aVarIsEnabledMessage3.IsEnabledMessage) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        aVarIsEnabledMessage3.FlutterError = true;
        new j(aVarIsEnabledMessage3);
        IsEnabledMessage = new j(new a(false));
    }

    private j(a aVar) {
        this.ColorUtilsCompanion = aVar.IsEnabledMessage;
        this.ToggleMessage = aVar.ColorUtilsCompanion;
        this.Messages_gKt = aVar.ColorUtils;
        this.WakelockPlusApi = aVar.FlutterError;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        j jVar = (j) obj;
        boolean z = this.ColorUtilsCompanion;
        if (z != jVar.ColorUtilsCompanion) {
            return false;
        }
        return !z || (Arrays.equals(this.ToggleMessage, jVar.ToggleMessage) && Arrays.equals(this.Messages_gKt, jVar.Messages_gKt) && this.WakelockPlusApi == jVar.WakelockPlusApi);
    }

    public static final class a {

        @Nullable
        public String[] ColorUtils;

        @Nullable
        public String[] ColorUtilsCompanion;
        public boolean FlutterError;
        public boolean IsEnabledMessage;

        public a(boolean z) {
            this.IsEnabledMessage = z;
        }

        public a(j jVar) {
            this.IsEnabledMessage = jVar.ColorUtilsCompanion;
            this.ColorUtilsCompanion = jVar.ToggleMessage;
            this.ColorUtils = jVar.Messages_gKt;
            this.FlutterError = jVar.WakelockPlusApi;
        }

        public final a IsEnabledMessage(g... gVarArr) {
            if (this.IsEnabledMessage) {
                String[] strArr = new String[gVarArr.length];
                for (int i = 0; i < gVarArr.length; i++) {
                    strArr[i] = gVarArr[i].CoroutineDebuggingKt;
                }
                return ColorUtils(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public final a IsEnabledMessage(String... strArr) {
            if (this.IsEnabledMessage) {
                if (strArr.length != 0) {
                    this.ColorUtils = (String[]) strArr.clone();
                    return this;
                }
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public final a ColorUtils(String... strArr) {
            if (this.IsEnabledMessage) {
                if (strArr.length != 0) {
                    this.ColorUtilsCompanion = (String[]) strArr.clone();
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public final a IsEnabledMessage(t... tVarArr) {
            if (this.IsEnabledMessage) {
                String[] strArr = new String[tVarArr.length];
                for (int i = 0; i < tVarArr.length; i++) {
                    strArr[i] = tVarArr[i].WakelockPlusApiCompanion;
                }
                return IsEnabledMessage(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
    }

    public final int hashCode() {
        if (!this.ColorUtilsCompanion) {
            return 17;
        }
        return ((((Arrays.hashCode(this.ToggleMessage) + 527) * 31) + Arrays.hashCode(this.Messages_gKt)) * 31) + (!this.WakelockPlusApi ? 1 : 0);
    }

    public final String toString() {
        List listUnmodifiableList;
        if (!this.ColorUtilsCompanion) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        String[] strArr = this.ToggleMessage;
        List listUnmodifiableList2 = null;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(g.FlutterError(str));
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        } else {
            listUnmodifiableList = null;
        }
        sb.append(Objects.toString(listUnmodifiableList, "[all enabled]"));
        sb.append(", tlsVersions=");
        String[] strArr2 = this.Messages_gKt;
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String str2 : strArr2) {
                arrayList2.add(t.FlutterError(str2));
            }
            listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
        }
        sb.append(Objects.toString(listUnmodifiableList2, "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        sb.append(this.WakelockPlusApi);
        sb.append(")");
        return sb.toString();
    }

    public final boolean IsEnabledMessageCompanion(SSLSocket sSLSocket) {
        if (!this.ColorUtilsCompanion) {
            return false;
        }
        String[] strArr = this.Messages_gKt;
        if (strArr != null && !com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(com.tencent.cloud.ai.network.okhttp3.internal.c.WakelockPlusApiCompanion, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.ToggleMessage;
        return strArr2 == null || com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(g.ColorUtils, strArr2, sSLSocket.getEnabledCipherSuites());
    }
}
