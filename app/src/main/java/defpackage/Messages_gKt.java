package defpackage;

import android.util.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class Messages_gKt {
    public static final /* synthetic */ List FlutterError(Throwable th) {
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            return CollectionsKt.listOf(flutterError.ColorUtils, th.getMessage(), flutterError.FlutterError);
        }
        String simpleName = th.getClass().getSimpleName();
        String string = th.toString();
        StringBuilder sb = new StringBuilder("Cause: ");
        sb.append(th.getCause());
        sb.append(", Stacktrace: ");
        sb.append(Log.getStackTraceString(th));
        return CollectionsKt.listOf((Object[]) new String[]{simpleName, string, sb.toString()});
    }
}
