package com.squareup.moshi;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes5.dex */
final class JsonValueSource implements Source {
    private final Buffer buffer;
    private boolean closed;
    private long limit;
    private final Buffer prefix;
    private final BufferedSource source;
    private int stackSize;
    private ByteString state;
    static final ByteString STATE_JSON = ByteString.ColorUtilsCompanion("[]{}\"'/#");
    static final ByteString STATE_SINGLE_QUOTED = ByteString.ColorUtilsCompanion("'\\");
    static final ByteString STATE_DOUBLE_QUOTED = ByteString.ColorUtilsCompanion("\"\\");
    static final ByteString STATE_END_OF_LINE_COMMENT = ByteString.ColorUtilsCompanion("\r\n");
    static final ByteString STATE_C_STYLE_COMMENT = ByteString.ColorUtilsCompanion("*");
    static final ByteString STATE_END_OF_JSON = ByteString.EMPTY;

    JsonValueSource(BufferedSource bufferedSource) {
        this(bufferedSource, new Buffer(), STATE_JSON, 0);
    }

    JsonValueSource(BufferedSource bufferedSource, Buffer buffer, ByteString byteString, int i) {
        this.limit = 0L;
        this.closed = false;
        this.source = bufferedSource;
        this.buffer = bufferedSource.getIsEnabledMessage();
        this.prefix = buffer;
        this.state = byteString;
        this.stackSize = i;
    }

    public final void discard() throws IOException {
        this.closed = true;
        while (this.state != STATE_END_OF_JSON) {
            advanceLimit(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            this.source.WakelockPlusApiCompanion(this.limit);
        }
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public final Timeout getIsEnabledMessageCompanion() {
        return this.source.getIsEnabledMessageCompanion();
    }

    private void advanceLimit(long j) throws IOException {
        ByteString byteString;
        long j2;
        ByteString byteString2;
        long j3;
        while (true) {
            long j4 = this.limit;
            if (j4 >= j) {
                return;
            }
            ByteString byteString3 = this.state;
            ByteString byteString4 = STATE_END_OF_JSON;
            if (byteString3 == byteString4) {
                return;
            }
            if (j4 == this.buffer.size) {
                if (this.limit > 0) {
                    return;
                } else {
                    this.source.Messages_gKt(1L);
                }
            }
            long jIsEnabledMessage = this.buffer.IsEnabledMessage(this.state, this.limit);
            if (jIsEnabledMessage == -1) {
                this.limit = this.buffer.size;
            } else {
                byte bIsEnabledMessageCompanion = this.buffer.IsEnabledMessageCompanion(jIsEnabledMessage);
                ByteString byteString5 = this.state;
                ByteString byteString6 = STATE_JSON;
                if (byteString5 == byteString6) {
                    if (bIsEnabledMessageCompanion == 34) {
                        byteString = STATE_DOUBLE_QUOTED;
                    } else if (bIsEnabledMessageCompanion == 35) {
                        byteString = STATE_END_OF_LINE_COMMENT;
                    } else if (bIsEnabledMessageCompanion == 39) {
                        byteString = STATE_SINGLE_QUOTED;
                    } else if (bIsEnabledMessageCompanion != 47) {
                        if (bIsEnabledMessageCompanion != 91) {
                            if (bIsEnabledMessageCompanion != 93) {
                                if (bIsEnabledMessageCompanion != 123) {
                                    if (bIsEnabledMessageCompanion == 125) {
                                    }
                                }
                            }
                            int i = this.stackSize - 1;
                            this.stackSize = i;
                            if (i == 0) {
                                this.state = byteString4;
                            }
                            this.limit = jIsEnabledMessage + 1;
                        }
                        this.stackSize++;
                        this.limit = jIsEnabledMessage + 1;
                    } else {
                        long j5 = 2 + jIsEnabledMessage;
                        this.source.Messages_gKt(j5);
                        j2 = jIsEnabledMessage + 1;
                        byte bIsEnabledMessageCompanion2 = this.buffer.IsEnabledMessageCompanion(j2);
                        if (bIsEnabledMessageCompanion2 == 47) {
                            byteString2 = STATE_END_OF_LINE_COMMENT;
                        } else if (bIsEnabledMessageCompanion2 == 42) {
                            byteString2 = STATE_C_STYLE_COMMENT;
                        } else {
                            this.limit = j2;
                        }
                        this.state = byteString2;
                        this.limit = j5;
                    }
                    this.state = byteString;
                    j2 = jIsEnabledMessage + 1;
                    this.limit = j2;
                } else if (byteString5 == STATE_SINGLE_QUOTED || byteString5 == STATE_DOUBLE_QUOTED) {
                    if (bIsEnabledMessageCompanion == 92) {
                        j3 = jIsEnabledMessage + 2;
                        this.source.Messages_gKt(j3);
                    } else {
                        if (this.stackSize > 0) {
                            byteString4 = byteString6;
                        }
                        this.state = byteString4;
                        j3 = jIsEnabledMessage + 1;
                    }
                    this.limit = j3;
                } else {
                    if (byteString5 == STATE_C_STYLE_COMMENT) {
                        long j6 = 2 + jIsEnabledMessage;
                        this.source.Messages_gKt(j6);
                        long j7 = jIsEnabledMessage + 1;
                        if (this.buffer.IsEnabledMessageCompanion(j7) == 47) {
                            this.limit = j6;
                        } else {
                            this.limit = j7;
                        }
                    } else {
                        if (byteString5 != STATE_END_OF_LINE_COMMENT) {
                            throw new AssertionError();
                        }
                        this.limit = jIsEnabledMessage + 1;
                    }
                    this.state = byteString6;
                }
            }
        }
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        if (this.prefix.size != 0) {
            long j2 = this.prefix.read(buffer, j);
            if (this.buffer.size == 0) {
                return j2;
            }
            long j3 = read(buffer, j - j2);
            return j3 != -1 ? j2 + j3 : j2;
        }
        advanceLimit(j);
        long j4 = this.limit;
        if (j4 == 0) {
            if (this.state == STATE_END_OF_JSON) {
                return -1L;
            }
            throw new AssertionError();
        }
        long jMin = Math.min(j, j4);
        buffer.write(this.buffer, jMin);
        this.limit -= jMin;
        return jMin;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.closed = true;
    }
}
