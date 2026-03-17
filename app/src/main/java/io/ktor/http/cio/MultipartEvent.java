package io.ktor.http.cio;

import android.content.Context;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.core.ByteReadPacket;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003\u0082\u0001\u0003\t\n\u000b"}, d2 = {"Lio/ktor/http/cio/MultipartEvent;", "", "<init>", "()V", "", "release", "Epilogue", "MultipartPart", "Preamble", "Lio/ktor/http/cio/MultipartEvent$Preamble;", "Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent$Epilogue;"}, k = 1, mv = {1, 4, 1})
public abstract class MultipartEvent {
    public abstract void release();

    private MultipartEvent() {
    }

    public /* synthetic */ MultipartEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$Preamble;", "Lio/ktor/http/cio/MultipartEvent;", "Lio/ktor/utils/io/core/ByteReadPacket;", "body", "<init>", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "", "release", "()V", "Lio/ktor/utils/io/core/ByteReadPacket;", "getBody", "()Lio/ktor/utils/io/core/ByteReadPacket;"}, k = 1, mv = {1, 4, 1})
    public static final class Preamble extends MultipartEvent {
        private final ByteReadPacket body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Preamble(ByteReadPacket byteReadPacket) {
            super(null);
            Intrinsics.checkNotNullParameter(byteReadPacket, "");
            this.body = byteReadPacket;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public final void release() {
            this.body.release();
        }

        public final ByteReadPacket getBody() {
            return this.body;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent;", "Lkotlinx/coroutines/Deferred;", "Lio/ktor/http/cio/HttpHeadersMap;", "headers", "Lio/ktor/utils/io/ByteReadChannel;", "body", "<init>", "(Lkotlinx/coroutines/Deferred;Lio/ktor/utils/io/ByteReadChannel;)V", "", "release", "()V", "Lio/ktor/utils/io/ByteReadChannel;", "getBody", "()Lio/ktor/utils/io/ByteReadChannel;", "Lkotlinx/coroutines/Deferred;", "getHeaders", "()Lkotlinx/coroutines/Deferred;"}, k = 1, mv = {1, 4, 1})
    public static final class MultipartPart extends MultipartEvent {
        private final ByteReadChannel body;
        private final Deferred<HttpHeadersMap> headers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultipartPart(Deferred<HttpHeadersMap> deferred, ByteReadChannel byteReadChannel) {
            super(null);
            Intrinsics.checkNotNullParameter(deferred, "");
            Intrinsics.checkNotNullParameter(byteReadChannel, "");
            this.headers = deferred;
            this.body = byteReadChannel;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public final void release() throws InterruptedException {
            this.headers.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: io.ktor.http.cio.MultipartEvent$MultipartPart$release$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    if (th != null) {
                        this.this$0.getHeaders().ColorUtilsCompanion().release();
                    }
                }

                {
                    super(1);
                }
            });
            BuildersKt__BuildersKt.ColorUtils$default(null, new MultipartEvent$MultipartPart$release$2(this, null), 1, null);
        }

        public final Deferred<HttpHeadersMap> getHeaders() {
            return this.headers;
        }

        public final ByteReadChannel getBody() {
            return this.body;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$Epilogue;", "Lio/ktor/http/cio/MultipartEvent;", "Lio/ktor/utils/io/core/ByteReadPacket;", "body", "<init>", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "", "release", "()V", "Lio/ktor/utils/io/core/ByteReadPacket;", "getBody", "()Lio/ktor/utils/io/core/ByteReadPacket;"}, k = 1, mv = {1, 4, 1})
    public static final class Epilogue extends MultipartEvent {
        public static int ColorUtils;
        public static int IsEnabledMessage;
        private final ByteReadPacket body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Epilogue(ByteReadPacket byteReadPacket) {
            super(null);
            Intrinsics.checkNotNullParameter(byteReadPacket, "");
            this.body = byteReadPacket;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public final void release() {
            this.body.release();
        }

        public static int FlutterError() {
            int i = ColorUtils;
            int i2 = i % 7184666;
            ColorUtils = i + 1;
            if (i2 != 0) {
                return IsEnabledMessage;
            }
            int layoutDirection = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().getLayoutDirection();
            IsEnabledMessage = layoutDirection;
            return layoutDirection;
        }

        public final ByteReadPacket getBody() {
            return this.body;
        }
    }
}
