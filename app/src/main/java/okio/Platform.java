package okio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: okio.-Platform, reason: invalid class name */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0000*\u00020\u0001H\u0000¢\u0006\u0004\b\u0002\u0010\u0004*\n\u0010\u0006\"\u00020\u00052\u00020\u0005*\n\u0010\b\"\u00020\u00072\u00020\u0007*\n\u0010\u0002\"\u00020\t2\u00020\t*\n\u0010\u000b\"\u00020\n2\u00020\n*\n\u0010\r\"\u00020\f2\u00020\f"}, d2 = {"", "", "ColorUtils", "(Ljava/lang/String;)[B", "([B)Ljava/lang/String;", "Ljava/lang/ArrayIndexOutOfBoundsException;", "FlutterError", "Ljava/io/Closeable;", "IsEnabledMessageCompanion", "Ljava/io/EOFException;", "Ljava/io/FileNotFoundException;", "ColorUtilsCompanion", "Ljava/io/IOException;", "IsEnabledMessage"}, k = 2, mv = {1, 4, 1})
public final class Platform {
    public static final String ColorUtils(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        return new String(bArr, Charsets.UTF_8);
    }

    public static final byte[] ColorUtils(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        return bytes;
    }
}
