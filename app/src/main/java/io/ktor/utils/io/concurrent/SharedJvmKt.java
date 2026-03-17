package io.ktor.utils.io.concurrent;

import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006\"\b\b\u0000\u0010\u0000*\u00020\u00032\u0006\u0010\u0001\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"T", "value", "Lkotlin/properties/ReadWriteProperty;", "", "shared", "(Ljava/lang/Object;)Lkotlin/properties/ReadWriteProperty;", "Lkotlin/properties/ReadOnlyProperty;", "threadLocal", "(Ljava/lang/Object;)Lkotlin/properties/ReadOnlyProperty;"}, k = 2, mv = {1, 4, 1})
public final class SharedJvmKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: io.ktor.utils.io.concurrent.SharedJvmKt$shared$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\b\u001a\u00028\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\f"}, d2 = {"Lio/ktor/utils/io/concurrent/SharedJvmKt$shared$1;", "Lkotlin/properties/ReadWriteProperty;", "", "thisRef", "Lkotlin/reflect/KProperty;", "property", "getValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "", "setValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "Ljava/lang/Object;"}, k = 1, mv = {1, 4, 1})
    public static final class AnonymousClass1<T> implements ReadWriteProperty<Object, T> {
        final /* synthetic */ Object $value;
        private T value;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Object obj) {
            this.$value = obj;
            this.value = obj;
        }

        @Override // kotlin.properties.ReadWriteProperty
        public final void setValue(Object thisRef, KProperty<?> property, T value) {
            Intrinsics.checkNotNullParameter(thisRef, "");
            Intrinsics.checkNotNullParameter(property, "");
            this.value = value;
        }

        @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
        public final T getValue(Object thisRef, KProperty<?> property) {
            Intrinsics.checkNotNullParameter(thisRef, "");
            Intrinsics.checkNotNullParameter(property, "");
            return this.value;
        }
    }

    @DangerousInternalIoApi
    public static final <T> ReadWriteProperty<Object, T> shared(T t) {
        return new AnonymousClass1(t);
    }

    @DangerousInternalIoApi
    public static final <T> ReadOnlyProperty<Object, T> threadLocal(final T t) {
        Intrinsics.checkNotNullParameter(t, "");
        return new ReadOnlyProperty<Object, T>() { // from class: io.ktor.utils.io.concurrent.SharedJvmKt.threadLocal.1
            @Override // kotlin.properties.ReadOnlyProperty
            public final T getValue(Object obj, KProperty<?> kProperty) {
                Intrinsics.checkNotNullParameter(obj, "");
                Intrinsics.checkNotNullParameter(kProperty, "");
                return (T) t;
            }
        };
    }
}
