package org.koin.experimental.builder;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "", "p0", "Ljava/lang/reflect/Constructor;", "p1", "IsEnabledMessage", "([Ljava/lang/Object;Ljava/lang/reflect/Constructor;)Ljava/lang/Object;", "Lorg/koin/core/scope/Scope;", "IsEnabledMessageCompanion", "(Ljava/lang/reflect/Constructor;Lorg/koin/core/scope/Scope;)[Ljava/lang/Object;"}, k = 2, mv = {2, 2, 0})
public final class InstanceBuilderKt {
    public static final Object IsEnabledMessage(Object[] objArr, Constructor<? extends Object> constructor) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        if (objArr.length == 0) {
            objNewInstance = constructor.newInstance(new Object[0]);
        } else {
            objNewInstance = constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        }
        Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "");
        return objNewInstance;
    }

    public static final Object[] IsEnabledMessageCompanion(Constructor<?> constructor, Scope scope) {
        int length = constructor.getParameterTypes().length;
        if (length == 0) {
            return new Object[0];
        }
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            objArr[i] = Unit.INSTANCE;
        }
        for (int i2 = 0; i2 < length; i2++) {
            Class<?> cls = constructor.getParameterTypes()[i2];
            Intrinsics.checkExpressionValueIsNotNull(cls, "");
            objArr[i2] = scope.ColorUtils(JvmClassMappingKt.getKotlinClass(cls), null, null);
        }
        return objArr;
    }
}
