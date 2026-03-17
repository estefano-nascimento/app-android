package io.ktor.utils.io.bits;

import io.flutter.embedding.android.KeyboardMap;
import io.ktor.utils.io.core.ExperimentalIoApi;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0013\u001a\u0014\u0010\u0003\u001a\u00020\u0000*\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0014\u0010\u0003\u001a\u00020\u0007*\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u001f\u0010\u0010\u001a\u00020\u000b*\u00020\n8Ç\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r\"\u001f\u0010\u0017\u001a\u00020\u0012*\u00020\u00118Ç\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u001f\u0010\u001c\u001a\u00020\n*\u00020\u00128Ç\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019\"\u001f\u0010\u001f\u001a\u00020\u000b*\u00020\n8Ç\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001d\u0010\r\"\u001f\u0010\"\u001a\u00020\u0012*\u00020\u00118Ç\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0016\u001a\u0004\b \u0010\u0014\"\u001f\u0010%\u001a\u00020\n*\u00020\u00128Ç\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010\u001b\u001a\u0004\b#\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlin/UInt;", "reverseByteOrder-WZ4Q5Ns", "(I)I", "reverseByteOrder", "Lkotlin/ULong;", "reverseByteOrder-VKZWuLQ", "(J)J", "Lkotlin/UShort;", "reverseByteOrder-xj2QHRw", "(S)S", "", "", "getHighByte", "(S)B", "getHighByte$annotations", "(S)V", "highByte", "", "", "getHighInt", "(J)I", "getHighInt$annotations", "(J)V", "highInt", "getHighShort", "(I)S", "getHighShort$annotations", "(I)V", "highShort", "getLowByte", "getLowByte$annotations", "lowByte", "getLowInt", "getLowInt$annotations", "lowInt", "getLowShort", "getLowShort$annotations", "lowShort"}, k = 2, mv = {1, 4, 1})
public final class ByteOrderKt {
    public static final byte getHighByte(short s) {
        return (byte) (s >>> 8);
    }

    @ExperimentalIoApi
    public static /* synthetic */ void getHighByte$annotations(short s) {
    }

    public static final int getHighInt(long j) {
        return (int) (j >>> 32);
    }

    @ExperimentalIoApi
    public static /* synthetic */ void getHighInt$annotations(long j) {
    }

    public static final short getHighShort(int i) {
        return (short) (i >>> 16);
    }

    @ExperimentalIoApi
    public static /* synthetic */ void getHighShort$annotations(int i) {
    }

    public static final byte getLowByte(short s) {
        return (byte) (s & 255);
    }

    @ExperimentalIoApi
    public static /* synthetic */ void getLowByte$annotations(short s) {
    }

    public static final int getLowInt(long j) {
        return (int) (j & KeyboardMap.kValueMask);
    }

    @ExperimentalIoApi
    public static /* synthetic */ void getLowInt$annotations(long j) {
    }

    public static final short getLowShort(int i) {
        return (short) (i & 65535);
    }

    @ExperimentalIoApi
    public static /* synthetic */ void getLowShort$annotations(int i) {
    }

    /* JADX INFO: renamed from: reverseByteOrder-xj2QHRw, reason: not valid java name */
    public static final short m1590reverseByteOrderxj2QHRw(short s) {
        return UShort.m2157constructorimpl(Short.reverseBytes(s));
    }

    /* JADX INFO: renamed from: reverseByteOrder-WZ4Q5Ns, reason: not valid java name */
    public static final int m1589reverseByteOrderWZ4Q5Ns(int i) {
        return UInt.m1971constructorimpl(Integer.reverseBytes(i));
    }

    /* JADX INFO: renamed from: reverseByteOrder-VKZWuLQ, reason: not valid java name */
    public static final long m1588reverseByteOrderVKZWuLQ(long j) {
        return ULong.m2050constructorimpl(Long.reverseBytes(j));
    }
}
