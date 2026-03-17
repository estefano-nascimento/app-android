package io.ktor.utils.io.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KMutableProperty1;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
final /* synthetic */ class RingBufferCapacity$Companion$PendingToFlush$1 extends MutablePropertyReference1Impl {
    public static final KMutableProperty1 INSTANCE = new RingBufferCapacity$Companion$PendingToFlush$1();

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
    public final Object get(Object obj) {
        return Integer.valueOf(((RingBufferCapacity) obj).pendingToFlush);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
    public final void set(Object obj, Object obj2) {
        ((RingBufferCapacity) obj).pendingToFlush = ((Number) obj2).intValue();
    }

    RingBufferCapacity$Companion$PendingToFlush$1() {
        super(RingBufferCapacity.class, "pendingToFlush", "getPendingToFlush()I", 0);
    }
}
