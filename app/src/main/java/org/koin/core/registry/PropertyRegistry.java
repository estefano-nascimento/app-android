package org.koin.core.registry;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.koin.core.Koin;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lorg/koin/core/registry/PropertyRegistry;", "", "Lorg/koin/core/Koin;", "p0", "<init>", "(Lorg/koin/core/Koin;)V", "FlutterError", "Lorg/koin/core/Koin;", "IsEnabledMessageCompanion", "", "", "IsEnabledMessage", "Ljava/util/Map;"}, k = 1, mv = {2, 2, 0})
public final class PropertyRegistry {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Koin IsEnabledMessageCompanion;
    public final Map<String, String> IsEnabledMessage = new ConcurrentHashMap();

    public PropertyRegistry(Koin koin) {
        this.IsEnabledMessageCompanion = koin;
    }
}
