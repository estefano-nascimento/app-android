package io.ktor.util.collections.internal;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.NativeUtilsJvmKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R;\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00002\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00008G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR;\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00002\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00008G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b"}, d2 = {"Lio/ktor/util/collections/internal/ForwardListNode;", "", "T", "Lio/ktor/util/collections/internal/SharedForwardList;", "list", LinkHeader.Rel.Next, "item", "previous", "<init>", "(Lio/ktor/util/collections/internal/SharedForwardList;Lio/ktor/util/collections/internal/ForwardListNode;Ljava/lang/Object;Lio/ktor/util/collections/internal/ForwardListNode;)V", "value", "insertAfter", "(Ljava/lang/Object;)Lio/ktor/util/collections/internal/ForwardListNode;", "", ProductAction.ACTION_REMOVE, "()V", "removeNext", "Ljava/lang/Object;", "getItem", "()Ljava/lang/Object;", "Lio/ktor/util/collections/internal/SharedForwardList;", "<set-?>", "next$delegate", "Lkotlin/properties/ReadWriteProperty;", "getNext", "()Lio/ktor/util/collections/internal/ForwardListNode;", "setNext", "(Lio/ktor/util/collections/internal/ForwardListNode;)V", "previous$delegate", "getPrevious", "setPrevious"}, k = 1, mv = {1, 4, 1})
public final class ForwardListNode<T> {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ForwardListNode.class, LinkHeader.Rel.Next, "getNext()Lio/ktor/util/collections/internal/ForwardListNode;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ForwardListNode.class, "previous", "getPrevious()Lio/ktor/util/collections/internal/ForwardListNode;", 0))};
    private final T item;
    private final SharedForwardList<T> list;

    /* JADX INFO: renamed from: next$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty next;

    /* JADX INFO: renamed from: previous$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty previous;

    public ForwardListNode(SharedForwardList<T> sharedForwardList, final ForwardListNode<T> forwardListNode, T t, final ForwardListNode<T> forwardListNode2) {
        Intrinsics.checkNotNullParameter(sharedForwardList, "");
        this.list = sharedForwardList;
        this.item = t;
        this.next = new ReadWriteProperty<Object, ForwardListNode<T>>(forwardListNode) { // from class: io.ktor.util.collections.internal.ForwardListNode$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private ForwardListNode<T> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = forwardListNode;
                this.value = forwardListNode;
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
        this.previous = new ReadWriteProperty<Object, ForwardListNode<T>>(forwardListNode2) { // from class: io.ktor.util.collections.internal.ForwardListNode$$special$$inlined$shared$2
            final /* synthetic */ Object $value;
            private ForwardListNode<T> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = forwardListNode2;
                this.value = forwardListNode2;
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
    }

    public final ForwardListNode<T> insertAfter(T value) {
        Intrinsics.checkNotNullParameter(value, "");
        ForwardListNode<T> forwardListNode = new ForwardListNode<>(this.list, getNext(), value, this);
        setNext(forwardListNode);
        return forwardListNode;
    }

    public final void removeNext() {
        if (Intrinsics.areEqual(getNext(), this.list.getTail$ktor_utils())) {
            this.list.setTail$ktor_utils(this);
        }
        ForwardListNode<T> next = getNext();
        setNext(next != null ? next.getNext() : null);
        ForwardListNode<T> next2 = getNext();
        if (next2 != null) {
            next2.setPrevious(this);
        }
    }

    public final void remove() {
        ForwardListNode<T> previous = getPrevious();
        Intrinsics.checkNotNull(previous);
        previous.removeNext();
    }

    public final void setPrevious(ForwardListNode<T> forwardListNode) {
        this.previous.setValue(this, $$delegatedProperties[1], forwardListNode);
    }

    public final void setNext(ForwardListNode<T> forwardListNode) {
        this.next.setValue(this, $$delegatedProperties[0], forwardListNode);
    }

    public final ForwardListNode<T> getPrevious() {
        return (ForwardListNode) this.previous.getValue(this, $$delegatedProperties[1]);
    }

    public final ForwardListNode<T> getNext() {
        return (ForwardListNode) this.next.getValue(this, $$delegatedProperties[0]);
    }

    public final T getItem() {
        return this.item;
    }
}
