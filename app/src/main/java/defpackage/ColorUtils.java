package defpackage;

import android.graphics.Color;
import com.dynatrace.android.agent.AdkSettings;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LColorUtils;", "", "<init>", "()V", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ColorUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t"}, d2 = {"LColorUtils$Companion;", "", "<init>", "()V", "", "p0", "", "p1", "FlutterError", "(Ljava/lang/String;I)I"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int FlutterError(String p0, int p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            return (p0.length() == 0 || CollectionsKt.listOf((Object[]) new String[]{"-1", "#-1", "#0", AdkSettings.PLATFORM_TYPE_MOBILE}).contains(p0)) ? p1 : Color.parseColor(p0);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
