package org.koin.core.context;

import kotlin.Metadata;
import org.koin.core.Koin;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lorg/koin/core/context/KoinContextHandler;", "", "<init>", "()V", "Lorg/koin/core/Koin;", "ColorUtilsCompanion", "()Lorg/koin/core/Koin;", "Lorg/koin/core/context/KoinContext;", "FlutterError", "()Lorg/koin/core/context/KoinContext;", "Lorg/koin/core/context/KoinContext;"}, k = 1, mv = {2, 2, 0})
public final class KoinContextHandler {
    static KoinContext FlutterError;
    public static final KoinContextHandler INSTANCE = new KoinContextHandler();

    private KoinContextHandler() {
    }

    public static KoinContext FlutterError() {
        KoinContext koinContext = FlutterError;
        if (koinContext != null) {
            return koinContext;
        }
        throw new IllegalStateException("No Koin Context configured. Please use startKoin or koinApplication DSL. ".toString());
    }

    public static Koin ColorUtilsCompanion() {
        KoinContext koinContext = FlutterError;
        if (koinContext != null) {
            return koinContext.ColorUtils();
        }
        throw new IllegalStateException("No Koin Context configured. Please use startKoin or koinApplication DSL. ".toString());
    }
}
