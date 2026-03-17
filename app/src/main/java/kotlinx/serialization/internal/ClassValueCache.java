package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR,\u0010\u0011\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lkotlinx/serialization/internal/ClassValueCache;", "T", "Lkotlinx/serialization/internal/SerializerCache;", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/KSerializer;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "ColorUtilsCompanion", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/internal/ClassValueCache$initClassValue$1;", "ColorUtils", "Lkotlinx/serialization/internal/ClassValueCache$initClassValue$1;", "FlutterError", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class ClassValueCache<T> implements SerializerCache<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ClassValueCache$initClassValue$1 FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<KClass<?>, KSerializer<T>> IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public ClassValueCache(Function1<? super KClass<?>, ? extends KSerializer<T>> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
        this.FlutterError = new ClassValue<CacheEntry<T>>(this) { // from class: kotlinx.serialization.internal.ClassValueCache$initClassValue$1
            final /* synthetic */ ClassValueCache<T> ColorUtils;

            ClassValueCache$initClassValue$1(ClassValueCache<T> this) {
                this.ColorUtils = this;
            }

            @Override // java.lang.ClassValue
            public final /* synthetic */ Object computeValue(Class cls) {
                Intrinsics.checkNotNullParameter(cls, "");
                return new CacheEntry((KSerializer) ((ClassValueCache) this.ColorUtils).IsEnabledMessageCompanion.invoke(JvmClassMappingKt.getKotlinClass(cls)));
            }
        };
    }

    @Override // kotlinx.serialization.internal.SerializerCache
    public final KSerializer<T> ColorUtilsCompanion(KClass<Object> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ((CacheEntry) this.FlutterError.get(JvmClassMappingKt.getJavaClass((KClass) p0))).ColorUtils;
    }
}
