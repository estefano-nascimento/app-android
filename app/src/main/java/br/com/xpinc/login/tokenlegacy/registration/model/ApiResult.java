package br.com.xpinc.login.tokenlegacy.registration.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00028\u0000HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u001a\u0010\u0007\u001a\u00028\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/model/ApiResult;", "T", "", "", "statusCode", "", "authorization", "result", "<init>", "(ILjava/lang/String;Ljava/lang/Object;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Object;", "copy", "(ILjava/lang/String;Ljava/lang/Object;)Lbr/com/xpinc/login/tokenlegacy/registration/model/ApiResult;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getStatusCode", "Ljava/lang/String;", "getAuthorization", "Ljava/lang/Object;", "getResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ApiResult<T> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String authorization;
    private final T result;
    private final int statusCode;

    public ApiResult(int i, String str, T t) {
        Intrinsics.checkNotNullParameter(str, "");
        this.statusCode = i;
        this.authorization = str;
        this.result = t;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.statusCode;
        String str = this.authorization;
        T t = this.result;
        StringBuilder sb = new StringBuilder("ApiResult(statusCode=");
        sb.append(i2);
        sb.append(", authorization=");
        sb.append(str);
        sb.append(", result=");
        sb.append(t);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 40 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = this.statusCode;
        int iHashCode2 = this.authorization.hashCode();
        T t = this.result;
        if (t == null) {
            iHashCode = 0;
        } else {
            iHashCode = t.hashCode();
            int i3 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = (((i2 * 31) + iHashCode2) * 31) + iHashCode;
        int i6 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getStatusCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.statusCode;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final T getResult() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        T t = this.result;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    public final String getAuthorization() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.authorization;
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 103;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 53;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof ApiResult)) {
            return false;
        }
        ApiResult apiResult = (ApiResult) other;
        if (this.statusCode != apiResult.statusCode) {
            int i7 = IsEnabledMessageCompanion + 115;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.authorization, apiResult.authorization)) {
            return false;
        }
        if (Intrinsics.areEqual(this.result, apiResult.result)) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final ApiResult<T> copy(int statusCode, String authorization, T result) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(authorization, "");
        ApiResult<T> apiResult = new ApiResult<>(statusCode, authorization, result);
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return apiResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final T component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        T t = this.result;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.authorization;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.statusCode;
        int i6 = i3 + 67;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiResult copy$default(ApiResult apiResult, int i, String str, Object obj, int i2, Object obj2) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessage + 27;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            int i6 = i4 % 2;
            i = apiResult.statusCode;
            int i7 = i5 + 99;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i2 & 2) != 0) {
            str = apiResult.authorization;
            int i9 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 4 / 2;
            }
        }
        if ((i2 & 4) != 0) {
            int i11 = IsEnabledMessage + 97;
            int i12 = i11 % 128;
            IsEnabledMessageCompanion = i12;
            int i13 = i11 % 2;
            obj = apiResult.result;
            int i14 = i12 + 115;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
        }
        ApiResult apiResultCopy = apiResult.copy(i, str, obj);
        int i16 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i16 % 128;
        if (i16 % 2 != 0) {
            return apiResultCopy;
        }
        throw null;
    }
}
