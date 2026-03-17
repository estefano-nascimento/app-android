package com.auth0.android.request;

import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R#\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u00068\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lcom/auth0/android/request/ServerResponse;", "", "", "p0", "Ljava/io/InputStream;", "p1", "", "", "", "p2", "<init>", "(ILjava/io/InputStream;Ljava/util/Map;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/io/InputStream;", "ColorUtils", "Ljava/util/Map;", "ColorUtilsCompanion", "IsEnabledMessage", "I"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ServerResponse {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final Map<String, List<String>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final InputStream ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final int FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    public ServerResponse(int i, InputStream inputStream, Map<String, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(inputStream, "");
        Intrinsics.checkNotNullParameter(map, "");
        this.FlutterError = i;
        this.ColorUtils = inputStream;
        this.ColorUtilsCompanion = map;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ServerResponse(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((this.FlutterError * 31) + this.ColorUtils.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ServerResponse)) {
            return false;
        }
        ServerResponse serverResponse = (ServerResponse) p0;
        return this.FlutterError == serverResponse.FlutterError && Intrinsics.areEqual(this.ColorUtils, serverResponse.ColorUtils) && Intrinsics.areEqual(this.ColorUtilsCompanion, serverResponse.ColorUtilsCompanion);
    }
}
