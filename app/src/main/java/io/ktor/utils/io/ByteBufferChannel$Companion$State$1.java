package io.ktor.utils.io;

import io.ktor.utils.io.internal.ReadWriteBufferState;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KMutableProperty1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
final /* synthetic */ class ByteBufferChannel$Companion$State$1 extends MutablePropertyReference1Impl {
    public static final KMutableProperty1 INSTANCE = new ByteBufferChannel$Companion$State$1();

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
    public final Object get(Object obj) {
        return ((ByteBufferChannel) obj).state;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
    public final void set(Object obj, Object obj2) {
        ((ByteBufferChannel) obj).state = (ReadWriteBufferState) obj2;
    }

    ByteBufferChannel$Companion$State$1() {
        super(ByteBufferChannel.class, "state", "getState()Lio/ktor/utils/io/internal/ReadWriteBufferState;", 0);
    }
}
