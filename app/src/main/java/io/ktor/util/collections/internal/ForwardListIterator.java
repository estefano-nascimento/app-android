package io.ktor.util.collections.internal;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R;\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0007"}, d2 = {"Lio/ktor/util/collections/internal/ForwardListIterator;", "", "T", "", "Lio/ktor/util/collections/internal/ForwardListNode;", TtmlNode.TAG_HEAD, "<init>", "(Lio/ktor/util/collections/internal/ForwardListNode;)V", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", ProductAction.ACTION_REMOVE, "()V", "getCurrent", "()Lio/ktor/util/collections/internal/ForwardListNode;", "current", "<set-?>", "previous$delegate", "Lkotlin/properties/ReadWriteProperty;", "getPrevious", "setPrevious", "previous"}, k = 1, mv = {1, 4, 1})
public final class ForwardListIterator<T> implements Iterator<T>, KMutableIterator {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ForwardListIterator.class, "previous", "getPrevious()Lio/ktor/util/collections/internal/ForwardListNode;", 0))};

    /* JADX INFO: renamed from: previous$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty previous;

    public ForwardListIterator(final ForwardListNode<T> forwardListNode) {
        Intrinsics.checkNotNullParameter(forwardListNode, "");
        this.previous = new ReadWriteProperty<Object, ForwardListNode<T>>(forwardListNode) { // from class: io.ktor.util.collections.internal.ForwardListIterator$$special$$inlined$shared$1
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
    }

    public final ForwardListNode<T> getCurrent() {
        ForwardListNode<T> previous = getPrevious();
        if (previous != null) {
            return previous.getNext();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        ForwardListNode<T> current = getCurrent();
        return (current != null ? current.getItem() : null) != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T item;
        setPrevious(getCurrent());
        ForwardListNode<T> previous = getPrevious();
        if (previous == null || (item = previous.getItem()) == null) {
            throw new NoSuchElementException();
        }
        return item;
    }

    @Override // java.util.Iterator
    public final void remove() {
        ForwardListNode<T> previous = getPrevious();
        if (previous == null) {
            throw new IllegalStateException("Fail to remove element before iteration".toString());
        }
        previous.remove();
    }

    public final void setPrevious(ForwardListNode<T> forwardListNode) {
        this.previous.setValue(this, $$delegatedProperties[0], forwardListNode);
    }

    public final ForwardListNode<T> getPrevious() {
        return (ForwardListNode) this.previous.getValue(this, $$delegatedProperties[0]);
    }
}
