package io.ktor.http.cio;

import io.ktor.http.ContentDisposition;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.util.InternalAPI;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\"\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R$\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b8\u0007@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+"}, d2 = {"Lio/ktor/http/cio/HttpHeadersMap;", "", "Lio/ktor/http/cio/internals/CharArrayBuilder;", "builder", "<init>", "(Lio/ktor/http/cio/internals/CharArrayBuilder;)V", "", "name", "", "fromIndex", "find", "(Ljava/lang/String;I)I", "", "get", "(Ljava/lang/String;)Ljava/lang/CharSequence;", "Lkotlin/sequences/Sequence;", "getAll", "(Ljava/lang/String;)Lkotlin/sequences/Sequence;", "idx", "nameAt", "(I)Ljava/lang/CharSequence;", "nameHash", "valueHash", "nameStartIndex", "nameEndIndex", "valueStartIndex", "valueEndIndex", "", "put", "(IIIIII)V", "release", "()V", "toString", "()Ljava/lang/String;", "valueAt", "Lio/ktor/http/cio/internals/CharArrayBuilder;", "", "indexes", "[I", "p0", ContentDisposition.Parameters.Size, "I", "getSize", "()I"}, k = 1, mv = {1, 4, 1})
public final class HttpHeadersMap {
    private final CharArrayBuilder builder;
    private int[] indexes;
    private int size;

    public HttpHeadersMap(CharArrayBuilder charArrayBuilder) {
        Intrinsics.checkNotNullParameter(charArrayBuilder, "");
        this.builder = charArrayBuilder;
        this.indexes = (int[]) HttpHeadersMapKt.IntArrayPool.borrow();
    }

    public final void put(int nameHash, int valueHash, int nameStartIndex, int nameEndIndex, int valueStartIndex, int valueEndIndex) {
        int i = this.size;
        int i2 = i * 8;
        int[] iArr = this.indexes;
        if (i2 >= iArr.length) {
            throw new NotImplementedError("An operation is not implemented: Implement headers overflow");
        }
        iArr[i2] = nameHash;
        iArr[i2 + 1] = valueHash;
        iArr[i2 + 2] = nameStartIndex;
        iArr[i2 + 3] = nameEndIndex;
        iArr[i2 + 4] = valueStartIndex;
        iArr[i2 + 5] = valueEndIndex;
        iArr[i2 + 6] = -1;
        iArr[i2 + 7] = -1;
        this.size = i + 1;
    }

    public static /* synthetic */ int find$default(HttpHeadersMap httpHeadersMap, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return httpHeadersMap.find(str, i);
    }

    public final int find(String name, int fromIndex) {
        Intrinsics.checkNotNullParameter(name, "");
        int iHashCodeLowerCase$default = CharsKt.hashCodeLowerCase$default(name, 0, 0, 3, null);
        int i = this.size;
        while (fromIndex < i) {
            if (this.indexes[fromIndex * 8] == iHashCodeLowerCase$default) {
                return fromIndex;
            }
            fromIndex++;
        }
        return -1;
    }

    public final CharSequence get(String name) {
        Intrinsics.checkNotNullParameter(name, "");
        int iHashCodeLowerCase$default = CharsKt.hashCodeLowerCase$default(name, 0, 0, 3, null);
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 8;
            int[] iArr = this.indexes;
            if (iArr[i3] == iHashCodeLowerCase$default) {
                return this.builder.subSequence(iArr[i3 + 4], iArr[i3 + 5]);
            }
        }
        return null;
    }

    public final Sequence<CharSequence> getAll(String name) {
        Intrinsics.checkNotNullParameter(name, "");
        final int iHashCodeLowerCase$default = CharsKt.hashCodeLowerCase$default(name, 0, 0, 3, null);
        return SequencesKt.map(SequencesKt.filter(SequencesKt.map(SequencesKt.generateSequence(0, new Function1<Integer, Integer>() { // from class: io.ktor.http.cio.HttpHeadersMap.getAll.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Integer invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Integer invoke(int i) {
                int i2 = i + 1;
                if (i2 >= HttpHeadersMap.this.getSize()) {
                    return null;
                }
                return Integer.valueOf(i2);
            }

            {
                super(1);
            }
        }), new Function1<Integer, Integer>() { // from class: io.ktor.http.cio.HttpHeadersMap.getAll.2
            public final int invoke(int i) {
                return i * 8;
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Integer invoke(Integer num) {
                return Integer.valueOf(invoke(num.intValue()));
            }
        }), new Function1<Integer, Boolean>() { // from class: io.ktor.http.cio.HttpHeadersMap.getAll.3
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(invoke(num.intValue()));
            }

            public final boolean invoke(int i) {
                return HttpHeadersMap.this.indexes[i] == iHashCodeLowerCase$default;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }), new Function1<Integer, CharSequence>() { // from class: io.ktor.http.cio.HttpHeadersMap.getAll.4
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ CharSequence invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final CharSequence invoke(int i) {
                return HttpHeadersMap.this.builder.subSequence(HttpHeadersMap.this.indexes[i + 4], HttpHeadersMap.this.indexes[i + 5]);
            }

            {
                super(1);
            }
        });
    }

    public final CharSequence nameAt(int idx) {
        if (idx < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (idx >= this.size) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = idx * 8;
        int[] iArr = this.indexes;
        return this.builder.subSequence(iArr[i + 2], iArr[i + 3]);
    }

    public final CharSequence valueAt(int idx) {
        if (idx < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (idx >= this.size) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = idx * 8;
        int[] iArr = this.indexes;
        return this.builder.subSequence(iArr[i + 4], iArr[i + 5]);
    }

    public final void release() {
        this.size = 0;
        int[] iArr = this.indexes;
        this.indexes = HttpHeadersMapKt.EMPTY_INT_ARRAY;
        if (iArr != HttpHeadersMapKt.EMPTY_INT_ARRAY) {
            HttpHeadersMapKt.IntArrayPool.recycle(iArr);
        }
    }

    public final String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        HttpHeadersMapKt.dumpTo(this, "", sb);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public final int getSize() {
        return this.size;
    }
}
