package kotlinx.serialization.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J<\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t0\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "T", "", "Lkotlin/reflect/KClass;", "p0", "", "Lkotlin/reflect/KType;", "p1", "Lkotlin/Result;", "Lkotlinx/serialization/KSerializer;", "ColorUtils", "(Lkotlin/reflect/KClass;Ljava/util/List;)Ljava/lang/Object;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ParametrizedSerializerCache<T> {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
    }

    Object ColorUtils(KClass<Object> p0, List<? extends KType> p1);
}
