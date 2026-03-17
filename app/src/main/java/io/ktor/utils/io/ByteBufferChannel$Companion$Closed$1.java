package io.ktor.utils.io;

import io.ktor.utils.io.ByteBufferChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KMutableProperty1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
final /* synthetic */ class ByteBufferChannel$Companion$Closed$1 extends MutablePropertyReference1Impl {
    public static final KMutableProperty1 INSTANCE = new ByteBufferChannel$Companion$Closed$1();

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
    public final Object get(Object obj) {
        return ((ByteBufferChannel) obj).closed;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
    public final void set(Object obj, Object obj2) {
        ((ByteBufferChannel) obj).closed = (ByteBufferChannel.ClosedElement) obj2;
    }

    ByteBufferChannel$Companion$Closed$1() {
        super(ByteBufferChannel.class, "closed", "getClosed()Lio/ktor/utils/io/ByteBufferChannel$ClosedElement;", 0);
    }
}
