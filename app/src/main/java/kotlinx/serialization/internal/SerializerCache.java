package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J%\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/serialization/internal/SerializerCache;", "T", "", "Lkotlin/reflect/KClass;", "p0", "Lkotlinx/serialization/KSerializer;", "ColorUtilsCompanion", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/KSerializer;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface SerializerCache<T> {
    KSerializer<T> ColorUtilsCompanion(KClass<Object> p0);
}
