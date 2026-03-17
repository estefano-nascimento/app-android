package org.koin.android.ext.android;

import android.content.ComponentCallbacks;
import kotlin.Metadata;
import org.koin.core.Koin;
import org.koin.core.KoinComponent;
import org.koin.core.context.KoinContextHandler;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/content/ComponentCallbacks;", "Lorg/koin/core/Koin;", "ColorUtils", "(Landroid/content/ComponentCallbacks;)Lorg/koin/core/Koin;"}, k = 2, mv = {2, 2, 0})
public final class ComponentCallbackExtKt {
    public static final Koin ColorUtils(ComponentCallbacks componentCallbacks) {
        if (componentCallbacks instanceof KoinComponent) {
            return ((KoinComponent) componentCallbacks).FlutterError();
        }
        KoinContextHandler koinContextHandler = KoinContextHandler.INSTANCE;
        return KoinContextHandler.FlutterError().ColorUtils();
    }
}
