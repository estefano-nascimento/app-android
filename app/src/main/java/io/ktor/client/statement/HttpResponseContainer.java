package io.ktor.client.statement;

import io.ktor.client.call.TypeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0001HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\n"}, d2 = {"Lio/ktor/client/statement/HttpResponseContainer;", "", "Lio/ktor/client/call/TypeInfo;", "expectedType", "response", "<init>", "(Lio/ktor/client/call/TypeInfo;Ljava/lang/Object;)V", "component1", "()Lio/ktor/client/call/TypeInfo;", "component2", "()Ljava/lang/Object;", "copy", "(Lio/ktor/client/call/TypeInfo;Ljava/lang/Object;)Lio/ktor/client/statement/HttpResponseContainer;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lio/ktor/client/call/TypeInfo;", "getExpectedType", "Ljava/lang/Object;", "getResponse"}, k = 1, mv = {1, 4, 1})
public final /* data */ class HttpResponseContainer {
    private final TypeInfo expectedType;
    private final Object response;

    public HttpResponseContainer(TypeInfo typeInfo, Object obj) {
        Intrinsics.checkNotNullParameter(typeInfo, "");
        Intrinsics.checkNotNullParameter(obj, "");
        this.expectedType = typeInfo;
        this.response = obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpResponseContainer(expectedType=");
        sb.append(this.expectedType);
        sb.append(", response=");
        sb.append(this.response);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        TypeInfo typeInfo = this.expectedType;
        int iHashCode = typeInfo != null ? typeInfo.hashCode() : 0;
        Object obj = this.response;
        return (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
    }

    public final Object getResponse() {
        return this.response;
    }

    public final TypeInfo getExpectedType() {
        return this.expectedType;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpResponseContainer)) {
            return false;
        }
        HttpResponseContainer httpResponseContainer = (HttpResponseContainer) other;
        return Intrinsics.areEqual(this.expectedType, httpResponseContainer.expectedType) && Intrinsics.areEqual(this.response, httpResponseContainer.response);
    }

    public final HttpResponseContainer copy(TypeInfo expectedType, Object response) {
        Intrinsics.checkNotNullParameter(expectedType, "");
        Intrinsics.checkNotNullParameter(response, "");
        return new HttpResponseContainer(expectedType, response);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TypeInfo getExpectedType() {
        return this.expectedType;
    }

    public static /* synthetic */ HttpResponseContainer copy$default(HttpResponseContainer httpResponseContainer, TypeInfo typeInfo, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            typeInfo = httpResponseContainer.expectedType;
        }
        if ((i & 2) != 0) {
            obj = httpResponseContainer.response;
        }
        return httpResponseContainer.copy(typeInfo, obj);
    }
}
