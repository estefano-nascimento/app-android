package io.ktor.util;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\t\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/util/DigestImpl;", "Lio/ktor/util/Digest;", "Ljava/security/MessageDigest;", "delegate", "constructor-impl", "(Ljava/security/MessageDigest;)Ljava/security/MessageDigest;", "", "build-impl", "(Ljava/security/MessageDigest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "", "other", "", "equals-impl", "(Ljava/security/MessageDigest;Ljava/lang/Object;)Z", "equals", "", "hashCode-impl", "(Ljava/security/MessageDigest;)I", "hashCode", "bytes", "", "plusAssign-impl", "(Ljava/security/MessageDigest;[B)V", "plusAssign", "reset-impl", "(Ljava/security/MessageDigest;)V", "reset", "", "toString-impl", "(Ljava/security/MessageDigest;)Ljava/lang/String;", "toString", "Ljava/security/MessageDigest;", "getDelegate", "()Ljava/security/MessageDigest;"}, k = 1, mv = {1, 4, 1})
final class DigestImpl implements Digest {
    private final MessageDigest delegate;

    @Override // io.ktor.util.Digest
    public final Object build(Continuation<? super byte[]> continuation) {
        return m1530buildimpl(this.delegate, continuation);
    }

    public final boolean equals(Object obj) {
        return m1532equalsimpl(this.delegate, obj);
    }

    public final int hashCode() {
        return m1534hashCodeimpl(this.delegate);
    }

    @Override // io.ktor.util.Digest
    public final void plusAssign(byte[] bArr) {
        m1535plusAssignimpl(this.delegate, bArr);
    }

    @Override // io.ktor.util.Digest
    public final void reset() {
        m1536resetimpl(this.delegate);
    }

    public final String toString() {
        return m1537toStringimpl(this.delegate);
    }

    private /* synthetic */ DigestImpl(MessageDigest messageDigest) {
        Intrinsics.checkNotNullParameter(messageDigest, "");
        this.delegate = messageDigest;
    }

    /* JADX INFO: renamed from: plusAssign-impl, reason: not valid java name */
    public static void m1535plusAssignimpl(MessageDigest messageDigest, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        messageDigest.update(bArr);
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static void m1536resetimpl(MessageDigest messageDigest) {
        messageDigest.reset();
    }

    /* JADX INFO: renamed from: build-impl, reason: not valid java name */
    public static Object m1530buildimpl(MessageDigest messageDigest, Continuation<? super byte[]> continuation) {
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
        return bArrDigest;
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ MessageDigest m1538unboximpl() {
        return this.delegate;
    }

    public final MessageDigest getDelegate() {
        return this.delegate;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1537toStringimpl(MessageDigest messageDigest) {
        StringBuilder sb = new StringBuilder("DigestImpl(delegate=");
        sb.append(messageDigest);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1534hashCodeimpl(MessageDigest messageDigest) {
        if (messageDigest != null) {
            return messageDigest.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1533equalsimpl0(MessageDigest messageDigest, MessageDigest messageDigest2) {
        return Intrinsics.areEqual(messageDigest, messageDigest2);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1532equalsimpl(MessageDigest messageDigest, Object obj) {
        return (obj instanceof DigestImpl) && Intrinsics.areEqual(messageDigest, ((DigestImpl) obj).m1538unboximpl());
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static MessageDigest m1531constructorimpl(MessageDigest messageDigest) {
        Intrinsics.checkNotNullParameter(messageDigest, "");
        return messageDigest;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ DigestImpl m1529boximpl(MessageDigest messageDigest) {
        Intrinsics.checkNotNullParameter(messageDigest, "");
        return new DigestImpl(messageDigest);
    }
}
