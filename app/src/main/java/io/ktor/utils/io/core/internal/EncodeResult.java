package io.ktor.utils.io.core.internal;

import kotlin.Metadata;
import kotlin.UShort;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080@\u0018\u00002\u00020\u0001B\u001c\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u0013\u0010\f\u001a\u00020\u0002H\u0086\nø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\u0002H\u0086\nø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000bJ\u001a\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tJ\u0010\u0010\u0019\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0004\u001a\u00020\u00028Ç\u0002ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000bR\u0015\u0010\u0003\u001a\u00020\u00028Ç\u0002ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lio/ktor/utils/io/core/internal/EncodeResult;", "", "Lkotlin/UShort;", "characters", "bytes", "constructor-impl", "(SS)I", "", "value", "(I)I", "component1-Mh2AYeg", "(I)S", "component1", "component2-Mh2AYeg", "component2", "other", "", "equals-impl", "(ILjava/lang/Object;)Z", "equals", "hashCode-impl", "hashCode", "", "toString-impl", "(I)Ljava/lang/String;", "toString", "getBytes-Mh2AYeg", "getCharacters-Mh2AYeg", "I", "getValue", "()I"}, k = 1, mv = {1, 4, 1})
public final class EncodeResult {
    private final int value;

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1850constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1853equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1856hashCodeimpl(int i) {
        return i;
    }

    public final boolean equals(Object obj) {
        return m1852equalsimpl(this.value, obj);
    }

    public final int hashCode() {
        return m1856hashCodeimpl(this.value);
    }

    public final String toString() {
        return m1857toStringimpl(this.value);
    }

    private /* synthetic */ EncodeResult(int i) {
        this.value = i;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1851constructorimpl(short s, short s2) {
        return m1850constructorimpl(((s & UShort.MAX_VALUE) << 16) | (s2 & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: getCharacters-Mh2AYeg, reason: not valid java name */
    public static final short m1855getCharactersMh2AYeg(int i) {
        return UShort.m2157constructorimpl((short) (i >>> 16));
    }

    /* JADX INFO: renamed from: getBytes-Mh2AYeg, reason: not valid java name */
    public static final short m1854getBytesMh2AYeg(int i) {
        return UShort.m2157constructorimpl((short) (i & 65535));
    }

    /* JADX INFO: renamed from: component1-Mh2AYeg, reason: not valid java name */
    public static final short m1848component1Mh2AYeg(int i) {
        return UShort.m2157constructorimpl((short) (i >>> 16));
    }

    /* JADX INFO: renamed from: component2-Mh2AYeg, reason: not valid java name */
    public static final short m1849component2Mh2AYeg(int i) {
        return UShort.m2157constructorimpl((short) (i & 65535));
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1858unboximpl() {
        return this.value;
    }

    public final int getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1857toStringimpl(int i) {
        StringBuilder sb = new StringBuilder("EncodeResult(value=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1852equalsimpl(int i, Object obj) {
        return (obj instanceof EncodeResult) && i == ((EncodeResult) obj).m1858unboximpl();
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ EncodeResult m1847boximpl(int i) {
        return new EncodeResult(i);
    }
}
