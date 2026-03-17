package org.koin.ext;

import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.context.KoinContextHandler;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.qualifier.TypeQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001f\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00008G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "", "ColorUtilsCompanion", "(Ljava/lang/Object;)Ljava/lang/String;", "Lorg/koin/core/scope/Scope;", "ColorUtils", "(Ljava/lang/Object;)Lorg/koin/core/scope/Scope;", "IsEnabledMessageCompanion"}, k = 2, mv = {2, 2, 0})
public final class InstanceScopeExtKt {
    private static <T> String ColorUtilsCompanion(T t) {
        StringBuilder sb = new StringBuilder();
        sb.append(KClassExtKt.FlutterError(Reflection.getOrCreateKotlinClass(t.getClass())));
        sb.append("@");
        sb.append(System.identityHashCode(t));
        return sb.toString();
    }

    public static final <T> Scope ColorUtils(T t) {
        KoinContextHandler koinContextHandler = KoinContextHandler.INSTANCE;
        Koin koinColorUtilsCompanion = KoinContextHandler.ColorUtilsCompanion();
        Scope scope = koinColorUtilsCompanion.IsEnabledMessage.FlutterError.get(ColorUtilsCompanion(t));
        if (scope != null) {
            return scope;
        }
        String strColorUtilsCompanion = ColorUtilsCompanion(t);
        TypeQualifier typeQualifier = new TypeQualifier(Reflection.getOrCreateKotlinClass(t.getClass()));
        Logger logger = koinColorUtilsCompanion.ColorUtils;
        if (logger.IsEnabledMessageCompanion.compareTo(Level.DEBUG) <= 0) {
            Logger logger2 = koinColorUtilsCompanion.ColorUtils;
            StringBuilder sb = new StringBuilder("!- create scope - id:'");
            sb.append(strColorUtilsCompanion);
            sb.append("' q:");
            sb.append(typeQualifier);
            logger2.FlutterError(Level.DEBUG, sb.toString());
        }
        return koinColorUtilsCompanion.IsEnabledMessage.ColorUtils(strColorUtilsCompanion, typeQualifier, t);
    }
}
