package org.koin.java;

import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import org.koin.core.context.KoinContextHandler;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lorg/koin/java/KoinJavaComponent;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "p0", "Lorg/koin/core/qualifier/Qualifier;", "p1", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "p2", "IsEnabledMessageCompanion", "(Ljava/lang/Class;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;"}, k = 1, mv = {2, 2, 0})
public final class KoinJavaComponent {
    public static final KoinJavaComponent INSTANCE = new KoinJavaComponent();

    private KoinJavaComponent() {
    }

    @JvmStatic
    public static final <T> T IsEnabledMessageCompanion(Class<T> p0, Qualifier p1, Function0<DefinitionParameters> p2) {
        KClass<?> kotlinClass = JvmClassMappingKt.getKotlinClass(p0);
        KoinContextHandler koinContextHandler = KoinContextHandler.INSTANCE;
        T t = (T) KoinContextHandler.ColorUtilsCompanion().FlutterError(kotlinClass, p1, p2);
        if (t != null) {
            return t;
        }
        KoinContextHandler koinContextHandler2 = KoinContextHandler.INSTANCE;
        return (T) KoinContextHandler.ColorUtilsCompanion().FlutterError(kotlinClass, p1, p2);
    }
}
