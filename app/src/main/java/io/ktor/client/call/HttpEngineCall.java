package io.ktor.client.call;

import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.InternalAPI;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(level = DeprecationLevel.ERROR, message = "HttpEngineCall deprecated.", replaceWith = @ReplaceWith(expression = "HttpResponseData", imports = {}))
@InternalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lio/ktor/client/call/HttpEngineCall;", "", "Lio/ktor/client/request/HttpRequest;", "request", "Lio/ktor/client/statement/HttpResponse;", "response", "<init>", "(Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;)V", "component1", "()Lio/ktor/client/request/HttpRequest;", "component2", "()Lio/ktor/client/statement/HttpResponse;", "copy", "(Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;)Lio/ktor/client/call/HttpEngineCall;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lio/ktor/client/request/HttpRequest;", "getRequest", "Lio/ktor/client/statement/HttpResponse;", "getResponse"}, k = 1, mv = {1, 4, 1})
public final /* data */ class HttpEngineCall {
    private final HttpRequest request;
    private final HttpResponse response;

    public HttpEngineCall(HttpRequest httpRequest, HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpRequest, "");
        Intrinsics.checkNotNullParameter(httpResponse, "");
        this.request = httpRequest;
        this.response = httpResponse;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpEngineCall(request=");
        sb.append(this.request);
        sb.append(", response=");
        sb.append(this.response);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        HttpRequest httpRequest = this.request;
        int iHashCode = httpRequest != null ? httpRequest.hashCode() : 0;
        HttpResponse httpResponse = this.response;
        return (iHashCode * 31) + (httpResponse != null ? httpResponse.hashCode() : 0);
    }

    public final HttpResponse getResponse() {
        return this.response;
    }

    public final HttpRequest getRequest() {
        return this.request;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpEngineCall)) {
            return false;
        }
        HttpEngineCall httpEngineCall = (HttpEngineCall) other;
        return Intrinsics.areEqual(this.request, httpEngineCall.request) && Intrinsics.areEqual(this.response, httpEngineCall.response);
    }

    public final HttpEngineCall copy(HttpRequest request, HttpResponse response) {
        Intrinsics.checkNotNullParameter(request, "");
        Intrinsics.checkNotNullParameter(response, "");
        return new HttpEngineCall(request, response);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HttpResponse getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HttpRequest getRequest() {
        return this.request;
    }

    public static /* synthetic */ HttpEngineCall copy$default(HttpEngineCall httpEngineCall, HttpRequest httpRequest, HttpResponse httpResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            httpRequest = httpEngineCall.request;
        }
        if ((i & 2) != 0) {
            httpResponse = httpEngineCall.response;
        }
        return httpEngineCall.copy(httpRequest, httpResponse);
    }
}
