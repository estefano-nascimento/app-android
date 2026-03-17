package io.grpc;

import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class InternalLogId {
    private static final AtomicLong FlutterError = new AtomicLong();
    public final long ColorUtils;
    private final String ColorUtilsCompanion;

    @Nullable
    private final String IsEnabledMessageCompanion;

    public static InternalLogId ColorUtils(String str, @Nullable String str2) {
        return new InternalLogId(str, str2, FlutterError.incrementAndGet());
    }

    private InternalLogId(String str, String str2, long j) {
        Preconditions.checkNotNull(str, "typeName");
        Preconditions.checkArgument(!str.isEmpty(), "empty type");
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = str2;
        this.ColorUtils = j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.ColorUtilsCompanion);
        sb2.append("<");
        sb2.append(this.ColorUtils);
        sb2.append(">");
        sb.append(sb2.toString());
        if (this.IsEnabledMessageCompanion != null) {
            sb.append(": (");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
        }
        return sb.toString();
    }

    public static InternalLogId ColorUtils(Class<?> cls, @Nullable String str) {
        String simpleName = ((Class) Preconditions.checkNotNull(cls, "type")).getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return new InternalLogId(simpleName, str, FlutterError.incrementAndGet());
    }
}
