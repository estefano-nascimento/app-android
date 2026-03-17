package io.ktor.http.cio.internals;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.util.ui.blur.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugin.editing.SpellCheckPlugin;
import io.ktor.util.InternalAPI;
import io.ktor.utils.io.pool.ObjectPool;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@InternalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001HB\u0017\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000b\u001a\u00060\u0002j\u0002`\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\u000eJ-\u0010\u000b\u001a\u00060\u0002j\u0002`\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u000b\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010\u001dJ\u001f\u0010'\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0014J/\u0010,\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u0010\u001bJ\u0017\u00103\u001a\u0002022\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107R\u001e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010+\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u000f8\u0017@RX\u0096\u000e¢\u0006\f\n\u0004\b+\u0010>\u001a\u0004\b?\u0010\u001dR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010@\u001a\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020 8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bE\u0010>R\u0018\u0010F\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bF\u0010G"}, d2 = {"Lio/ktor/http/cio/internals/CharArrayBuilder;", "", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "Lio/ktor/utils/io/pool/ObjectPool;", "", "pool", "<init>", "(Lio/ktor/utils/io/pool/ObjectPool;)V", "", c.c, "append", "(C)Ljava/lang/Appendable;", "csq", "(Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "", "start", TtmlNode.END, "(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;", "appendNewArray", "()[C", FirebaseAnalytics.Param.INDEX, "bufferForIndex", "(I)[C", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, "copy", "(II)Ljava/lang/CharSequence;", "currentPosition", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "get", "(I)C", "getImpl", "hashCode", "hashCodeImpl", "(II)I", "nonFullBuffer", "otherStart", "length", "rangeEqualsImpl", "(ILjava/lang/CharSequence;II)Z", "", "release", "()V", "subSequence", "", "throwSingleBuffer", "(I)Ljava/lang/Void;", "", "toString", "()Ljava/lang/String;", "", "buffers", "Ljava/util/List;", "current", "[C", "p0", "I", "getLength", "Lio/ktor/utils/io/pool/ObjectPool;", "getPool", "()Lio/ktor/utils/io/pool/ObjectPool;", "released", "Z", "remaining", "stringified", "Ljava/lang/String;", "SubSequenceImpl"}, k = 1, mv = {1, 4, 1})
public final class CharArrayBuilder implements CharSequence, Appendable {
    private List<char[]> buffers;
    private char[] current;
    private int length;
    private final ObjectPool<char[]> pool;
    private boolean released;
    private int remaining;
    private String stringified;

    public CharArrayBuilder(ObjectPool<char[]> objectPool) {
        Intrinsics.checkNotNullParameter(objectPool, "");
        this.pool = objectPool;
    }

    public /* synthetic */ CharArrayBuilder(ObjectPool objectPool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CharArrayPoolKt.getCharArrayPool() : objectPool);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return get(i);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return getLength();
    }

    public final char get(int index) {
        if (index < 0) {
            StringBuilder sb = new StringBuilder("index is negative: ");
            sb.append(index);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (index >= length()) {
            StringBuilder sb2 = new StringBuilder("index ");
            sb2.append(index);
            sb2.append(" is not in range [0, ");
            sb2.append(length());
            sb2.append(')');
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        return getImpl(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final char getImpl(int index) {
        char[] cArrBufferForIndex = bufferForIndex(index);
        char[] cArr = this.current;
        Intrinsics.checkNotNull(cArr);
        return cArrBufferForIndex[index % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int startIndex, int endIndex) {
        if (startIndex > endIndex) {
            StringBuilder sb = new StringBuilder("startIndex (");
            sb.append(startIndex);
            sb.append(") should be less or equal to endIndex (");
            sb.append(endIndex);
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (startIndex < 0) {
            StringBuilder sb2 = new StringBuilder("startIndex is negative: ");
            sb2.append(startIndex);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        if (endIndex > length()) {
            StringBuilder sb3 = new StringBuilder("endIndex (");
            sb3.append(endIndex);
            sb3.append(") is greater than length (");
            sb3.append(length());
            sb3.append(')');
            throw new IllegalArgumentException(sb3.toString().toString());
        }
        return new SubSequenceImpl(startIndex, endIndex);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.stringified;
        if (str != null) {
            return str;
        }
        String string = copy(0, length()).toString();
        this.stringified = string;
        return string;
    }

    public final boolean equals(Object other) {
        if (!(other instanceof CharSequence)) {
            return false;
        }
        CharSequence charSequence = (CharSequence) other;
        if (length() != charSequence.length()) {
            return false;
        }
        return rangeEqualsImpl(0, charSequence, 0, length());
    }

    public final int hashCode() {
        String str = this.stringified;
        return str != null ? str.hashCode() : hashCodeImpl(0, length());
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        char[] cArrNonFullBuffer = nonFullBuffer();
        char[] cArr = this.current;
        Intrinsics.checkNotNull(cArr);
        int length = cArr.length;
        int i = this.remaining;
        cArrNonFullBuffer[length - i] = c;
        this.stringified = null;
        this.remaining = i - 1;
        this.length = length() + 1;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence csq, int start, int end) {
        if (csq == null) {
            return this;
        }
        int i = start;
        while (i < end) {
            char[] cArrNonFullBuffer = nonFullBuffer();
            int length = cArrNonFullBuffer.length;
            int i2 = this.remaining;
            int iMin = Math.min(end - i, i2);
            for (int i3 = 0; i3 < iMin; i3++) {
                cArrNonFullBuffer[(length - i2) + i3] = csq.charAt(i + i3);
            }
            i += iMin;
            this.remaining -= iMin;
        }
        this.stringified = null;
        this.length = length() + (end - start);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence csq) {
        if (csq == null) {
            return this;
        }
        return append(csq, 0, csq.length());
    }

    public final void release() {
        List<char[]> list = this.buffers;
        if (list != null) {
            this.current = null;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.pool.recycle(list.get(i));
            }
        } else {
            char[] cArr = this.current;
            if (cArr != null) {
                this.pool.recycle(cArr);
            }
            this.current = null;
        }
        this.released = true;
        this.buffers = null;
        this.stringified = null;
        this.length = 0;
        this.remaining = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence copy(int startIndex, int endIndex) {
        if (startIndex == endIndex) {
            return "";
        }
        StringBuilder sb = new StringBuilder(endIndex - startIndex);
        for (int i = startIndex - (startIndex % 2048); i < endIndex; i += 2048) {
            char[] cArrBufferForIndex = bufferForIndex(i);
            int iMin = Math.min(endIndex - i, 2048);
            for (int iMax = Math.max(0, startIndex - i); iMax < iMin; iMax++) {
                sb.append(cArrBufferForIndex[iMax]);
            }
        }
        return sb;
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lio/ktor/http/cio/internals/CharArrayBuilder$SubSequenceImpl;", "", "", "start", TtmlNode.END, "<init>", "(Lio/ktor/http/cio/internals/CharArrayBuilder;II)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", FirebaseAnalytics.Param.INDEX, "", "get", "(I)C", "hashCode", "()I", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, "subSequence", "(II)Ljava/lang/CharSequence;", "", "toString", "()Ljava/lang/String;", "I", "getEnd", "getLength", "length", "getStart", "stringified", "Ljava/lang/String;"}, k = 1, mv = {1, 4, 1})
    final class SubSequenceImpl implements CharSequence {
        private final int end;
        private final int start;
        private String stringified;

        public SubSequenceImpl(int i, int i2) {
            this.start = i;
            this.end = i2;
        }

        @Override // java.lang.CharSequence
        public final char charAt(int i) {
            return get(i);
        }

        @Override // java.lang.CharSequence
        public final int length() {
            return getLength();
        }

        public final char get(int index) {
            int i = this.start + index;
            if (index < 0) {
                StringBuilder sb = new StringBuilder("index is negative: ");
                sb.append(index);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            if (i < this.end) {
                return CharArrayBuilder.this.getImpl(i);
            }
            StringBuilder sb2 = new StringBuilder("index (");
            sb2.append(index);
            sb2.append(") should be less than length (");
            sb2.append(length());
            sb2.append(')');
            throw new IllegalArgumentException(sb2.toString().toString());
        }

        @Override // java.lang.CharSequence
        public final CharSequence subSequence(int startIndex, int endIndex) {
            if (startIndex < 0) {
                StringBuilder sb = new StringBuilder("start is negative: ");
                sb.append(startIndex);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            if (startIndex > endIndex) {
                StringBuilder sb2 = new StringBuilder("start (");
                sb2.append(startIndex);
                sb2.append(") should be less or equal to end (");
                sb2.append(endIndex);
                sb2.append(')');
                throw new IllegalArgumentException(sb2.toString().toString());
            }
            int i = this.end;
            int i2 = this.start;
            if (endIndex <= i - i2) {
                if (startIndex == endIndex) {
                    return "";
                }
                return CharArrayBuilder.this.new SubSequenceImpl(startIndex + i2, i2 + endIndex);
            }
            StringBuilder sb3 = new StringBuilder("end should be less than length (");
            sb3.append(length());
            sb3.append(')');
            throw new IllegalArgumentException(sb3.toString().toString());
        }

        @Override // java.lang.CharSequence
        public final String toString() {
            String str = this.stringified;
            if (str != null) {
                return str;
            }
            String string = CharArrayBuilder.this.copy(this.start, this.end).toString();
            this.stringified = string;
            return string;
        }

        public final boolean equals(Object other) {
            if (!(other instanceof CharSequence)) {
                return false;
            }
            CharSequence charSequence = (CharSequence) other;
            if (charSequence.length() != length()) {
                return false;
            }
            return CharArrayBuilder.this.rangeEqualsImpl(this.start, charSequence, 0, length());
        }

        public final int hashCode() {
            String str = this.stringified;
            if (str == null) {
                return CharArrayBuilder.this.hashCodeImpl(this.start, this.end);
            }
            return str.hashCode();
        }

        public final int getStart() {
            return this.start;
        }

        public final int getLength() {
            return this.end - this.start;
        }

        public final int getEnd() {
            return this.end;
        }
    }

    private final char[] bufferForIndex(int index) {
        List<char[]> list = this.buffers;
        if (list != null) {
            char[] cArr = this.current;
            Intrinsics.checkNotNull(cArr);
            return list.get(index / cArr.length);
        }
        if (index >= 2048) {
            throwSingleBuffer(index);
            throw new KotlinNothingValueException();
        }
        char[] cArr2 = this.current;
        if (cArr2 != null) {
            return cArr2;
        }
        throwSingleBuffer(index);
        throw new KotlinNothingValueException();
    }

    private final Void throwSingleBuffer(int index) {
        if (this.released) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(index);
        sb.append(" is not in range [0; ");
        sb.append(currentPosition());
        sb.append(')');
        throw new IndexOutOfBoundsException(sb.toString());
    }

    private final char[] nonFullBuffer() {
        if (this.remaining == 0) {
            return appendNewArray();
        }
        char[] cArr = this.current;
        Intrinsics.checkNotNull(cArr);
        return cArr;
    }

    private final char[] appendNewArray() {
        char[] cArrBorrow = this.pool.borrow();
        char[] cArr = this.current;
        this.current = cArrBorrow;
        this.remaining = cArrBorrow.length;
        this.released = false;
        if (cArr != null) {
            List<char[]> list = this.buffers;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = arrayList;
                this.buffers = arrayList2;
                arrayList.add(cArr);
                list = arrayList2;
            }
            list.add(cArrBorrow);
        }
        return cArrBorrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean rangeEqualsImpl(int start, CharSequence other, int otherStart, int length) {
        for (int i = 0; i < length; i++) {
            if (getImpl(start + i) != other.charAt(otherStart + i)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int hashCodeImpl(int start, int end) {
        int impl = 0;
        while (start < end) {
            impl = (impl * 31) + getImpl(start);
            start++;
        }
        return impl;
    }

    private final int currentPosition() {
        char[] cArr = this.current;
        Intrinsics.checkNotNull(cArr);
        return cArr.length - this.remaining;
    }

    public final ObjectPool<char[]> getPool() {
        return this.pool;
    }

    public final int getLength() {
        return this.length;
    }

    public CharArrayBuilder() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
