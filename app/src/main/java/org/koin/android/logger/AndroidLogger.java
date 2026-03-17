package org.koin.android.logger;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lorg/koin/android/logger/AndroidLogger;", "Lorg/koin/core/logger/Logger;", "Lorg/koin/core/logger/Level;", "p0", "<init>", "(Lorg/koin/core/logger/Level;)V", "", "Lorg/koin/core/logger/MESSAGE;", "p1", "", "IsEnabledMessage", "(Lorg/koin/core/logger/Level;Ljava/lang/String;)V"}, k = 1, mv = {2, 2, 0})
public final class AndroidLogger extends Logger {
    public AndroidLogger(Level level) {
        super(level);
    }

    public /* synthetic */ AndroidLogger(Level level, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Level.INFO : level);
    }

    @Override // org.koin.core.logger.Logger
    public final void IsEnabledMessage(Level p0, String p1) {
        if (this.IsEnabledMessageCompanion.compareTo(p0) <= 0) {
            int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {2, 2, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Level.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[Level.DEBUG.ordinal()] = 1;
            iArr[Level.INFO.ordinal()] = 2;
            iArr[Level.ERROR.ordinal()] = 3;
        }
    }

    public AndroidLogger() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
