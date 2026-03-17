package io.ktor.client.features.json;

import io.ktor.client.call.TypeInfo;
import io.ktor.http.ContentType;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.core.Input;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\n\u0010\u000e"}, d2 = {"Lio/ktor/client/features/json/JsonSerializer;", "", "Lio/ktor/client/call/TypeInfo;", "type", "Lio/ktor/utils/io/core/Input;", "body", "read", "(Lio/ktor/client/call/TypeInfo;Lio/ktor/utils/io/core/Input;)Ljava/lang/Object;", "data", "Lio/ktor/http/content/OutgoingContent;", "write", "(Ljava/lang/Object;)Lio/ktor/http/content/OutgoingContent;", "Lio/ktor/http/ContentType;", "contentType", "(Ljava/lang/Object;Lio/ktor/http/ContentType;)Lio/ktor/http/content/OutgoingContent;"}, k = 1, mv = {1, 4, 1})
public interface JsonSerializer {
    Object read(TypeInfo type, Input body);

    OutgoingContent write(Object data);

    OutgoingContent write(Object data, ContentType contentType);

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class DefaultImpls {
        public static OutgoingContent write(JsonSerializer jsonSerializer, Object obj) {
            Intrinsics.checkNotNullParameter(obj, "");
            return jsonSerializer.write(obj, ContentType.Application.INSTANCE.getJson());
        }
    }
}
