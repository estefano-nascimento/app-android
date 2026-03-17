package kotlin.reflect.jvm.internal.impl.name;

import com.dynatrace.android.agent.Global;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes.dex */
public final class NameUtils {
    public static final NameUtils INSTANCE = new NameUtils();
    private static final Regex SANITIZE_AS_JAVA_INVALID_CHARACTERS = new Regex("[^\\p{L}\\p{Digit}]");
    private static final String CONTEXT_RECEIVER_PREFIX = "$context_receiver";

    private NameUtils() {
    }

    @JvmStatic
    public static final String sanitizeAsJavaIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return SANITIZE_AS_JAVA_INVALID_CHARACTERS.replace(str, Global.UNDERSCORE);
    }

    @JvmStatic
    public static final Name contextReceiverName(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(CONTEXT_RECEIVER_PREFIX);
        sb.append('_');
        sb.append(i);
        Name nameIdentifier = Name.identifier(sb.toString());
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return nameIdentifier;
    }
}
