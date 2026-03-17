package org.koin.core.definition;

import kotlin.Metadata;
import kotlin.reflect.KClass;
import org.koin.core.qualifier.Qualifier;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0005\u001a\u00020\u00042\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006*>\u0010\f\u001a\u0004\b\u0000\u0010\u0007\"\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\b\u000b2\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\b\u000b*\n\u0010\r\"\u00020\u00042\u00020\u0004"}, d2 = {"Lkotlin/reflect/KClass;", "p0", "Lorg/koin/core/qualifier/Qualifier;", "p1", "", "IsEnabledMessageCompanion", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;)Ljava/lang/String;", "T", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lkotlin/ExtensionFunctionType;", "Definition", "IndexKey"}, k = 2, mv = {2, 2, 0})
public final class BeanDefinitionKt {
    public static final String IsEnabledMessageCompanion(KClass<?> kClass, Qualifier qualifier) {
        if ((qualifier != null ? qualifier.getColorUtilsCompanion() : null) != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(KClassExtKt.FlutterError(kClass));
            sb.append("::");
            sb.append(qualifier.getColorUtilsCompanion());
            return sb.toString();
        }
        return KClassExtKt.FlutterError(kClass);
    }
}
