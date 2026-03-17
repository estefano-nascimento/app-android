package br.com.xpinc.login.tokenlegacy.core.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;", "T", "", "request", "<init>", "(Ljava/lang/Object;)V", "component1", "()Ljava/lang/Object;", "copy", "(Ljava/lang/Object;)Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "getRequest"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ApiRequest<T> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final T request;

    public ApiRequest(T t) {
        this.request = t;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ApiRequest(Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 119;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 47;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 % 3;
            } else {
                int i7 = 2 % 2;
            }
            obj = null;
        }
        this(obj);
    }

    public final String toString() {
        int i = 2 % 2;
        T t = this.request;
        StringBuilder sb = new StringBuilder("ApiRequest(request=");
        sb.append(t);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        T t = this.request;
        int iHashCode = t == null ? 0 : t.hashCode();
        int i3 = FlutterError + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final T getRequest() {
        T t;
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            t = this.request;
            int i4 = 86 / 0;
        } else {
            t = this.request;
        }
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return t;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiRequest)) {
            return false;
        }
        if (Intrinsics.areEqual(this.request, ((ApiRequest) other).request)) {
            int i3 = ColorUtils + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }
        int i5 = FlutterError + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final ApiRequest<T> copy(T request) {
        int i = 2 % 2;
        ApiRequest<T> apiRequest = new ApiRequest<>(request);
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return apiRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final T component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        T t = this.request;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiRequest copy$default(ApiRequest apiRequest, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 23;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            obj = apiRequest.request;
            int i5 = i4 + 117;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        return apiRequest.copy(obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ApiRequest() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }
}
