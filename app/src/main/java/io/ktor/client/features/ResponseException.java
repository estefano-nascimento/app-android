package io.ktor.client.features;

import io.ktor.client.statement.HttpResponse;
import io.ktor.utils.io.concurrent.SharedJvmKt;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tR\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u00038CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r"}, d2 = {"Lio/ktor/client/features/ResponseException;", "Ljava/lang/IllegalStateException;", "Lkotlin/Messages_gKt;", "Lio/ktor/client/statement/HttpResponse;", "response", "<init>", "(Lio/ktor/client/statement/HttpResponse;)V", "", "cachedResponseText", "(Lio/ktor/client/statement/HttpResponse;Ljava/lang/String;)V", "_response$delegate", "Lkotlin/properties/ReadOnlyProperty;", "get_response", "()Lio/ktor/client/statement/HttpResponse;", "_response", "getResponse"}, k = 1, mv = {1, 4, 1})
public class ResponseException extends IllegalStateException {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ResponseException.class, "_response", "get_response()Lio/ktor/client/statement/HttpResponse;", 0))};

    /* JADX INFO: renamed from: _response$delegate, reason: from kotlin metadata */
    private final ReadOnlyProperty _response;

    public ResponseException(HttpResponse httpResponse, String str) {
        Intrinsics.checkNotNullParameter(httpResponse, "");
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder("Bad response: ");
        sb.append(httpResponse);
        sb.append(". Text: \"");
        sb.append(str);
        sb.append('\"');
        super(sb.toString());
        this._response = SharedJvmKt.threadLocal(httpResponse);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.WARNING, message = DefaultResponseValidationKt.DEPRECATED_EXCEPTION_CTOR)
    public ResponseException(HttpResponse httpResponse) {
        this(httpResponse, DefaultResponseValidationKt.NO_RESPONSE_TEXT);
        Intrinsics.checkNotNullParameter(httpResponse, "");
    }

    public final HttpResponse getResponse() {
        HttpResponse httpResponse = get_response();
        if (httpResponse != null) {
            return httpResponse;
        }
        throw new IllegalStateException("Failed to access response from a different native thread".toString());
    }

    private final HttpResponse get_response() {
        return (HttpResponse) this._response.getValue(this, $$delegatedProperties[0]);
    }
}
