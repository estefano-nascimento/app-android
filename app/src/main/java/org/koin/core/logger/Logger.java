package org.koin.core.logger;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H&¢\u0006\u0004\b\f\u0010\u000bR\u0016\u0010\r\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lorg/koin/core/logger/Logger;", "", "Lorg/koin/core/logger/Level;", "p0", "<init>", "(Lorg/koin/core/logger/Level;)V", "", "Lorg/koin/core/logger/MESSAGE;", "p1", "", "FlutterError", "(Lorg/koin/core/logger/Level;Ljava/lang/String;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lorg/koin/core/logger/Level;"}, k = 1, mv = {2, 2, 0})
public abstract class Logger {
    public Level IsEnabledMessageCompanion;

    public abstract void IsEnabledMessage(Level p0, String p1);

    public Logger(Level level) {
        this.IsEnabledMessageCompanion = level;
    }

    public /* synthetic */ Logger(Level level, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Level.INFO : level);
    }

    public final void FlutterError(Level p0, String p1) {
        if (this.IsEnabledMessageCompanion.compareTo(p0) <= 0) {
            IsEnabledMessage(p0, p1);
        }
    }

    public Logger() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
