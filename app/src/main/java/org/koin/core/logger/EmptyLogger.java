package org.koin.core.logger;

import java.io.PrintStream;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lorg/koin/core/logger/EmptyLogger;", "Lorg/koin/core/logger/Logger;", "<init>", "()V", "Lorg/koin/core/logger/Level;", "p0", "", "Lorg/koin/core/logger/MESSAGE;", "p1", "", "IsEnabledMessage", "(Lorg/koin/core/logger/Level;Ljava/lang/String;)V"}, k = 1, mv = {2, 2, 0})
public final class EmptyLogger extends Logger {
    public EmptyLogger() {
        super(Level.NONE);
    }

    @Override // org.koin.core.logger.Logger
    public final void IsEnabledMessage(Level p0, String p1) {
        PrintStream printStream = System.err;
        StringBuilder sb = new StringBuilder("should not see this - ");
        sb.append(p0);
        sb.append(" - ");
        sb.append(p1);
        printStream.println(sb.toString());
    }
}
