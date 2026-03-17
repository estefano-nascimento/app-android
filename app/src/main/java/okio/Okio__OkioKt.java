package okio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lokio/Sink;", "ColorUtilsCompanion", "()Lokio/Sink;", "Lokio/BufferedSink;", "FlutterError", "(Lokio/Sink;)Lokio/BufferedSink;", "Lokio/Source;", "Lokio/BufferedSource;", "IsEnabledMessage", "(Lokio/Source;)Lokio/BufferedSource;"}, k = 5, mv = {1, 4, 1}, xs = "okio/Okio")
final /* synthetic */ class Okio__OkioKt {
    public static final BufferedSource IsEnabledMessage(Source source) {
        Intrinsics.checkNotNullParameter(source, "");
        return new RealBufferedSource(source);
    }

    public static final BufferedSink FlutterError(Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "");
        return new RealBufferedSink(sink);
    }

    public static final Sink ColorUtilsCompanion() {
        return new BlackholeSink();
    }
}
