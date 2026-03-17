package _COROUTINE;

import com.dynatrace.android.agent.Global;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u001a\u0010\u0001\u001a\u00020\u00008\u0001X\u0080D¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "()Ljava/lang/String;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CoroutineDebuggingKt {
    private static final String ColorUtils = "_COROUTINE";

    public static final /* synthetic */ StackTraceElement ColorUtilsCompanion(Throwable th, String str) {
        StackTraceElement stackTraceElement = th.getStackTrace()[0];
        StringBuilder sb = new StringBuilder();
        sb.append(ColorUtils);
        sb.append('.');
        sb.append(str);
        return new StackTraceElement(sb.toString(), Global.UNDERSCORE, stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static final String ColorUtilsCompanion() {
        return ColorUtils;
    }
}
