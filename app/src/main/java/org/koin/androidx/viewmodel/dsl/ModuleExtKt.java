package org.koin.androidx.viewmodel.dsl;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Properties;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lorg/koin/core/definition/BeanDefinition;", "", "FlutterError", "(Lorg/koin/core/definition/BeanDefinition;)V"}, k = 2, mv = {2, 2, 0})
public final class ModuleExtKt {
    public static final void FlutterError(BeanDefinition<?> beanDefinition) {
        Properties properties = beanDefinition.ToggleMessage;
        Boolean bool = Boolean.TRUE;
        Map<String, Object> map = properties.ColorUtils;
        if (bool == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Any");
        }
        map.put("isViewModel", bool);
    }
}
