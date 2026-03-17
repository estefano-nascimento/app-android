package io.ktor.util;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\n\u001a\u00020\t2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H¦\u0002¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u000e\u0010\rJ/\u0010\u0011\u001a\u00020\u0010\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u0010\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\rJ)\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\rR\u001e\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00178'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lio/ktor/util/Attributes;", "", "T", "Lio/ktor/util/AttributeKey;", Constants.KEY, "Lkotlin/Function0;", "block", "computeIfAbsent", "(Lio/ktor/util/AttributeKey;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "contains", "(Lio/ktor/util/AttributeKey;)Z", "get", "(Lio/ktor/util/AttributeKey;)Ljava/lang/Object;", "getOrNull", "value", "", "put", "(Lio/ktor/util/AttributeKey;Ljava/lang/Object;)V", ProductAction.ACTION_REMOVE, "(Lio/ktor/util/AttributeKey;)V", "take", "takeOrNull", "", "getAllKeys", "()Ljava/util/List;", "allKeys"}, k = 1, mv = {1, 4, 1})
public interface Attributes {
    <T> T computeIfAbsent(AttributeKey<T> key, Function0<? extends T> block);

    boolean contains(AttributeKey<?> key);

    <T> T get(AttributeKey<T> key);

    List<AttributeKey<?>> getAllKeys();

    <T> T getOrNull(AttributeKey<T> key);

    <T> void put(AttributeKey<T> key, T value);

    <T> void remove(AttributeKey<T> key);

    <T> T take(AttributeKey<T> key);

    <T> T takeOrNull(AttributeKey<T> key);

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class DefaultImpls {
        public static <T> T get(Attributes attributes, AttributeKey<T> attributeKey) {
            Intrinsics.checkNotNullParameter(attributeKey, "");
            T t = (T) attributes.getOrNull(attributeKey);
            if (t != null) {
                return t;
            }
            StringBuilder sb = new StringBuilder("No instance for key ");
            sb.append(attributeKey);
            throw new IllegalStateException(sb.toString());
        }

        public static <T> T take(Attributes attributes, AttributeKey<T> attributeKey) {
            Intrinsics.checkNotNullParameter(attributeKey, "");
            T t = (T) attributes.get(attributeKey);
            attributes.remove(attributeKey);
            return t;
        }

        public static <T> T takeOrNull(Attributes attributes, AttributeKey<T> attributeKey) {
            Intrinsics.checkNotNullParameter(attributeKey, "");
            T t = (T) attributes.getOrNull(attributeKey);
            attributes.remove(attributeKey);
            return t;
        }
    }
}
