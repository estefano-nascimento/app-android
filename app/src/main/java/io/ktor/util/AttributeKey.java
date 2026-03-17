package io.ktor.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\b"}, d2 = {"Lio/ktor/util/AttributeKey;", "T", "", "", "name", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getName"}, k = 1, mv = {1, 4, 1})
public final class AttributeKey<T> {
    private final String name;

    public AttributeKey(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.name = str;
    }

    public final String toString() {
        if (this.name.length() == 0) {
            return super.toString();
        }
        StringBuilder sb = new StringBuilder("AttributeKey: ");
        sb.append(this.name);
        return sb.toString();
    }

    public final String getName() {
        return this.name;
    }
}
