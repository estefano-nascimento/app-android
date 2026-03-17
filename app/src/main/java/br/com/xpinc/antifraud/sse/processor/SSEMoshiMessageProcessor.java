package br.com.xpinc.antifraud.sse.processor;

import com.squareup.moshi.Moshi;
import java.io.IOException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/antifraud/sse/processor/SSEMoshiMessageProcessor;", "Lbr/com/xpinc/antifraud/sse/processor/MessageProcessor;", "Lcom/squareup/moshi/Moshi;", "p0", "", "p1", "<init>", "(Lcom/squareup/moshi/Moshi;Ljava/lang/Object;)V", "T", "", "Ljava/lang/reflect/Type;", "p2", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "ColorUtils", "Lcom/squareup/moshi/Moshi;", "IsEnabledMessageCompanion", "Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SSEMoshiMessageProcessor implements MessageProcessor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Moshi IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Object ColorUtils;

    public SSEMoshiMessageProcessor(Moshi moshi, Object obj) {
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(obj, "");
        this.IsEnabledMessageCompanion = moshi;
        this.ColorUtils = obj;
    }

    @Override // br.com.xpinc.antifraud.sse.processor.MessageProcessor
    public final <T> T IsEnabledMessage(String p0, String p1, Type p2) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p0.length() == 0) {
            int i2 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return (T) this.ColorUtils;
        }
        T tFromJson = this.IsEnabledMessageCompanion.adapter(p2).fromJson(p0);
        Intrinsics.checkNotNull(tFromJson);
        int i4 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return tFromJson;
    }
}
