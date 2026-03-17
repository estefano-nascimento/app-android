package org.koin.ext;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"$\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/reflect/KClass;", "", "FlutterError", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "", "ColorUtilsCompanion", "Ljava/util/Map;"}, k = 2, mv = {2, 2, 0})
public final class KClassExtKt {
    private static final Map<KClass<?>, String> ColorUtilsCompanion = new ConcurrentHashMap();

    public static final String FlutterError(KClass<?> kClass) {
        Map<KClass<?>, String> map = ColorUtilsCompanion;
        String str = map.get(kClass);
        if (str != null) {
            return str;
        }
        String name = JvmClassMappingKt.getJavaClass((KClass) kClass).getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "");
        map.put(kClass, name);
        return name;
    }
}
