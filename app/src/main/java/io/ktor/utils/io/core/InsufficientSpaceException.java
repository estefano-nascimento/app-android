package io.ktor.utils.io.core;

import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalIoApi
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u000b\u0012\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\fB\u0011\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\u000e"}, d2 = {"Lio/ktor/utils/io/core/InsufficientSpaceException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", ContentDisposition.Parameters.Size, "availableSpace", "<init>", "(II)V", "", "name", "(Ljava/lang/String;II)V", "", "(JJ)V", "message", "(Ljava/lang/String;)V"}, k = 1, mv = {1, 4, 1})
public final class InsufficientSpaceException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsufficientSpaceException(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "");
    }

    public /* synthetic */ InsufficientSpaceException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Not enough free space" : str);
    }

    public InsufficientSpaceException(int i, int i2) {
        StringBuilder sb = new StringBuilder("Not enough free space to write ");
        sb.append(i);
        sb.append(" bytes, available ");
        sb.append(i2);
        sb.append(" bytes.");
        this(sb.toString());
    }

    public InsufficientSpaceException(String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder("Not enough free space to write ");
        sb.append(str);
        sb.append(" of ");
        sb.append(i);
        sb.append(" bytes, available ");
        sb.append(i2);
        sb.append(" bytes.");
        this(sb.toString());
    }

    public InsufficientSpaceException(long j, long j2) {
        StringBuilder sb = new StringBuilder("Not enough free space to write ");
        sb.append(j);
        sb.append(" bytes, available ");
        sb.append(j2);
        sb.append(" bytes.");
        this(sb.toString());
    }

    public InsufficientSpaceException() {
        this((String) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }
}
