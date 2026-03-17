package kotlinx.serialization.json.internal;

import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlinx/serialization/json/internal/JavaStreamSerialReader;", "Lkotlinx/serialization/json/internal/SerialReader;", "", "p0", "", "p1", "p2", "ColorUtils", "([CII)I", "Ljava/io/InputStreamReader;", "IsEnabledMessage", "Ljava/io/InputStreamReader;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JavaStreamSerialReader implements SerialReader {
    private final InputStreamReader IsEnabledMessage;

    @Override // kotlinx.serialization.json.internal.SerialReader
    public final int ColorUtils(char[] p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this.IsEnabledMessage.read(p0, p1, p2);
    }
}
