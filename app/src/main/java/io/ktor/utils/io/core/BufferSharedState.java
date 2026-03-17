package io.ktor.utils.io.core;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005R\"\u0010\u0010\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0005R\"\u0010\u0013\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0005R\"\u0010\u0016\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0005"}, d2 = {"Lio/ktor/utils/io/core/BufferSharedState;", "", "", "limit", "<init>", "(I)V", "attachment", "Ljava/lang/Object;", "getAttachment", "()Ljava/lang/Object;", "setAttachment", "(Ljava/lang/Object;)V", "I", "getLimit", "()I", "setLimit", "readPosition", "getReadPosition", "setReadPosition", "startGap", "getStartGap", "setStartGap", "writePosition", "getWritePosition", "setWritePosition"}, k = 1, mv = {1, 4, 1})
public final class BufferSharedState {
    private Object attachment;
    private int limit;
    private int readPosition;
    private int startGap;
    private int writePosition;

    public BufferSharedState(int i) {
        this.limit = i;
    }

    public final void setWritePosition(int i) {
        this.writePosition = i;
    }

    public final void setStartGap(int i) {
        this.startGap = i;
    }

    public final void setReadPosition(int i) {
        this.readPosition = i;
    }

    public final void setLimit(int i) {
        this.limit = i;
    }

    public final void setAttachment(Object obj) {
        this.attachment = obj;
    }

    public final int getWritePosition() {
        return this.writePosition;
    }

    public final int getStartGap() {
        return this.startGap;
    }

    public final int getReadPosition() {
        return this.readPosition;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final Object getAttachment() {
        return this.attachment;
    }
}
