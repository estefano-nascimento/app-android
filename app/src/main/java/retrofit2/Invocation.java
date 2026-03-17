package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class Invocation {
    private final List<?> IsEnabledMessage;
    final Method IsEnabledMessageCompanion;

    Invocation(Method method, List<?> list) {
        this.IsEnabledMessageCompanion = method;
        this.IsEnabledMessage = Collections.unmodifiableList(list);
    }

    public final String toString() {
        return String.format("%s.%s() %s", this.IsEnabledMessageCompanion.getDeclaringClass().getName(), this.IsEnabledMessageCompanion.getName(), this.IsEnabledMessage);
    }
}
