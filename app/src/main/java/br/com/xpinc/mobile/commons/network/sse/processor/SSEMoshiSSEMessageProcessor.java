package br.com.xpinc.mobile.commons.network.sse.processor;

import com.squareup.moshi.Moshi;
import java.io.IOException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMoshiSSEMessageProcessor;", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "Lcom/squareup/moshi/Moshi;", "p0", "", "p1", "<init>", "(Lcom/squareup/moshi/Moshi;Ljava/lang/Object;)V", "T", "", "Ljava/lang/reflect/Type;", "p2", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "Lcom/squareup/moshi/Moshi;", "FlutterError", "Ljava/lang/Object;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SSEMoshiSSEMessageProcessor implements SSEMessageProcessor {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Object ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Moshi FlutterError;

    public SSEMoshiSSEMessageProcessor(Moshi moshi, Object obj) {
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(obj, "");
        this.FlutterError = moshi;
        this.ColorUtils = obj;
    }

    @Override // br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor
    public final <T> T IsEnabledMessage(String p0, String p1, Type p2) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            p0.length();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p0.length() == 0) {
            int i3 = IsEnabledMessageCompanion + 75;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return (T) this.ColorUtils;
        }
        T tFromJson = this.FlutterError.adapter(p2).fromJson(p0);
        Intrinsics.checkNotNull(tFromJson);
        int i5 = IsEnabledMessageCompanion + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
        return tFromJson;
    }
}
