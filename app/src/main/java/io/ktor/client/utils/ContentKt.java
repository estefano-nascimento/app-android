package io.ktor.client.utils;

import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/http/content/OutgoingContent;", "Lkotlin/Function1;", "Lio/ktor/http/Headers;", "block", "wrapHeaders", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/jvm/functions/Function1;)Lio/ktor/http/content/OutgoingContent;"}, k = 2, mv = {1, 4, 1})
public final class ContentKt {
    public static final OutgoingContent wrapHeaders(OutgoingContent outgoingContent, Function1<? super Headers, ? extends Headers> function1) {
        Intrinsics.checkNotNullParameter(outgoingContent, "");
        Intrinsics.checkNotNullParameter(function1, "");
        if (outgoingContent instanceof OutgoingContent.NoContent) {
            return new OutgoingContent.NoContent(function1) { // from class: io.ktor.client.utils.ContentKt.wrapHeaders.1
                final /* synthetic */ Function1 $block;
                private final Headers headers;

                {
                    this.$block = function1;
                    this.headers = (Headers) function1.invoke(this.$this_wrapHeaders.getHeaders());
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Long getContentLength() {
                    return this.$this_wrapHeaders.getContentLength();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final ContentType getContentType() {
                    return this.$this_wrapHeaders.getContentType();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final HttpStatusCode getStatus() {
                    return this.$this_wrapHeaders.getStatus();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Headers getHeaders() {
                    return this.headers;
                }
            };
        }
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return new OutgoingContent.ReadChannelContent(function1) { // from class: io.ktor.client.utils.ContentKt.wrapHeaders.2
                final /* synthetic */ Function1 $block;
                private final Headers headers;

                {
                    this.$block = function1;
                    this.headers = (Headers) function1.invoke(this.$this_wrapHeaders.getHeaders());
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Long getContentLength() {
                    return this.$this_wrapHeaders.getContentLength();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final ContentType getContentType() {
                    return this.$this_wrapHeaders.getContentType();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final HttpStatusCode getStatus() {
                    return this.$this_wrapHeaders.getStatus();
                }

                @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                /* JADX INFO: renamed from: readFrom */
                public final ByteReadChannel getChannel() {
                    return ((OutgoingContent.ReadChannelContent) this.$this_wrapHeaders).getChannel();
                }

                @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                public final ByteReadChannel readFrom(LongRange range) {
                    Intrinsics.checkNotNullParameter(range, "");
                    return ((OutgoingContent.ReadChannelContent) this.$this_wrapHeaders).readFrom(range);
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Headers getHeaders() {
                    return this.headers;
                }
            };
        }
        if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
            return new OutgoingContent.WriteChannelContent(function1) { // from class: io.ktor.client.utils.ContentKt.wrapHeaders.3
                final /* synthetic */ Function1 $block;
                private final Headers headers;

                {
                    this.$block = function1;
                    this.headers = (Headers) function1.invoke(this.$this_wrapHeaders.getHeaders());
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Long getContentLength() {
                    return this.$this_wrapHeaders.getContentLength();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final ContentType getContentType() {
                    return this.$this_wrapHeaders.getContentType();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final HttpStatusCode getStatus() {
                    return this.$this_wrapHeaders.getStatus();
                }

                @Override // io.ktor.http.content.OutgoingContent.WriteChannelContent
                public final Object writeTo(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
                    Object objWriteTo = ((OutgoingContent.WriteChannelContent) this.$this_wrapHeaders).writeTo(byteWriteChannel, continuation);
                    return objWriteTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWriteTo : Unit.INSTANCE;
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Headers getHeaders() {
                    return this.headers;
                }
            };
        }
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            return new OutgoingContent.ByteArrayContent(function1) { // from class: io.ktor.client.utils.ContentKt.wrapHeaders.4
                final /* synthetic */ Function1 $block;
                private final Headers headers;

                {
                    this.$block = function1;
                    this.headers = (Headers) function1.invoke(this.$this_wrapHeaders.getHeaders());
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Long getContentLength() {
                    return this.$this_wrapHeaders.getContentLength();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final ContentType getContentType() {
                    return this.$this_wrapHeaders.getContentType();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final HttpStatusCode getStatus() {
                    return this.$this_wrapHeaders.getStatus();
                }

                @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
                /* JADX INFO: renamed from: bytes */
                public final byte[] getContent() {
                    return ((OutgoingContent.ByteArrayContent) this.$this_wrapHeaders).getContent();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Headers getHeaders() {
                    return this.headers;
                }
            };
        }
        if (outgoingContent instanceof OutgoingContent.ProtocolUpgrade) {
            return new OutgoingContent.ProtocolUpgrade(function1) { // from class: io.ktor.client.utils.ContentKt.wrapHeaders.5
                final /* synthetic */ Function1 $block;
                private final Headers headers;

                {
                    this.$block = function1;
                    this.headers = (Headers) function1.invoke(this.$this_wrapHeaders.getHeaders());
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Long getContentLength() {
                    return this.$this_wrapHeaders.getContentLength();
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final ContentType getContentType() {
                    return this.$this_wrapHeaders.getContentType();
                }

                @Override // io.ktor.http.content.OutgoingContent.ProtocolUpgrade
                public final Object upgrade(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, Continuation<? super Job> continuation) {
                    return ((OutgoingContent.ProtocolUpgrade) this.$this_wrapHeaders).upgrade(byteReadChannel, byteWriteChannel, coroutineContext, coroutineContext2, continuation);
                }

                @Override // io.ktor.http.content.OutgoingContent
                public final Headers getHeaders() {
                    return this.headers;
                }
            };
        }
        throw new NoWhenBranchMatchedException();
    }
}
