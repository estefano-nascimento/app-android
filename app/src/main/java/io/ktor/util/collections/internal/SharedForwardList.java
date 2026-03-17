package io.ktor.util.collections.internal;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.utils.io.NativeUtilsJvmKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMutableIterable;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001d\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010)\n\u0002\b\u000e\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\fR;\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078A@AX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016R;\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0016"}, d2 = {"Lio/ktor/util/collections/internal/SharedForwardList;", "", "T", "", "<init>", "()V", "value", "Lio/ktor/util/collections/internal/ForwardListNode;", "appendFirst", "(Ljava/lang/Object;)Lio/ktor/util/collections/internal/ForwardListNode;", "appendLast", "first", "()Lio/ktor/util/collections/internal/ForwardListNode;", "", "iterator", "()Ljava/util/Iterator;", "last", "<set-?>", "head$delegate", "Lkotlin/properties/ReadWriteProperty;", "getHead$ktor_utils", "setHead$ktor_utils", "(Lio/ktor/util/collections/internal/ForwardListNode;)V", TtmlNode.TAG_HEAD, "tail$delegate", "getTail$ktor_utils", "setTail$ktor_utils", "tail"}, k = 1, mv = {1, 4, 1})
public final class SharedForwardList<T> implements Iterable<T>, KMutableIterable {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SharedForwardList.class, TtmlNode.TAG_HEAD, "getHead$ktor_utils()Lio/ktor/util/collections/internal/ForwardListNode;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SharedForwardList.class, "tail", "getTail$ktor_utils()Lio/ktor/util/collections/internal/ForwardListNode;", 0))};

    /* JADX INFO: renamed from: head$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty head;

    /* JADX INFO: renamed from: tail$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty tail;

    public SharedForwardList() {
        final Object obj = null;
        this.head = new ReadWriteProperty<Object, ForwardListNode<T>>(obj) { // from class: io.ktor.util.collections.internal.SharedForwardList$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private ForwardListNode<T> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = obj;
                this.value = obj;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, ForwardListNode<T> value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final ForwardListNode<T> getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        final ForwardListNode<T> head$ktor_utils = getHead$ktor_utils();
        this.tail = new ReadWriteProperty<Object, ForwardListNode<T>>(head$ktor_utils) { // from class: io.ktor.util.collections.internal.SharedForwardList$$special$$inlined$shared$2
            final /* synthetic */ Object $value;
            private ForwardListNode<T> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = head$ktor_utils;
                this.value = head$ktor_utils;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, ForwardListNode<T> value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final ForwardListNode<T> getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        NativeUtilsJvmKt.makeShared(this);
        setHead$ktor_utils(new ForwardListNode<>(this, null, null, null));
        setTail$ktor_utils(getHead$ktor_utils());
    }

    public final ForwardListNode<T> first() {
        ForwardListNode<T> head$ktor_utils = getHead$ktor_utils();
        Intrinsics.checkNotNull(head$ktor_utils);
        return head$ktor_utils.getNext();
    }

    public final ForwardListNode<T> last() {
        if (Intrinsics.areEqual(getHead$ktor_utils(), getTail$ktor_utils())) {
            return null;
        }
        return getTail$ktor_utils();
    }

    public final ForwardListNode<T> appendFirst(T value) {
        Intrinsics.checkNotNullParameter(value, "");
        ForwardListNode<T> head$ktor_utils = getHead$ktor_utils();
        Intrinsics.checkNotNull(head$ktor_utils);
        ForwardListNode<T> forwardListNodeInsertAfter = head$ktor_utils.insertAfter(value);
        if (Intrinsics.areEqual(getHead$ktor_utils(), getTail$ktor_utils())) {
            setTail$ktor_utils(forwardListNodeInsertAfter);
        }
        return forwardListNodeInsertAfter;
    }

    public final ForwardListNode<T> appendLast(T value) {
        Intrinsics.checkNotNullParameter(value, "");
        ForwardListNode<T> tail$ktor_utils = getTail$ktor_utils();
        Intrinsics.checkNotNull(tail$ktor_utils);
        setTail$ktor_utils(tail$ktor_utils.insertAfter(value));
        ForwardListNode<T> tail$ktor_utils2 = getTail$ktor_utils();
        Intrinsics.checkNotNull(tail$ktor_utils2);
        return tail$ktor_utils2;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        ForwardListNode<T> head$ktor_utils = getHead$ktor_utils();
        Intrinsics.checkNotNull(head$ktor_utils);
        return new ForwardListIterator(head$ktor_utils);
    }

    public final void setTail$ktor_utils(ForwardListNode<T> forwardListNode) {
        this.tail.setValue(this, $$delegatedProperties[1], forwardListNode);
    }

    public final void setHead$ktor_utils(ForwardListNode<T> forwardListNode) {
        this.head.setValue(this, $$delegatedProperties[0], forwardListNode);
    }

    public final ForwardListNode<T> getTail$ktor_utils() {
        return (ForwardListNode) this.tail.getValue(this, $$delegatedProperties[1]);
    }

    public final ForwardListNode<T> getHead$ktor_utils() {
        return (ForwardListNode) this.head.getValue(this, $$delegatedProperties[0]);
    }
}
