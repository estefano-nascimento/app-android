package okhttp3.internal.sse;

import java.io.IOException;
import javax.annotation.Nullable;
import kotlin.text.Charsets;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerSentEventReader {
    private final Callback callback;
    private String lastId = null;
    private final BufferedSource source;
    private static final ByteString CRLF = ByteString.ColorUtilsCompanion("\r\n");
    private static final ByteString DATA = ByteString.ColorUtilsCompanion("data");
    private static final ByteString ID = ByteString.ColorUtilsCompanion("id");
    private static final ByteString EVENT = ByteString.ColorUtilsCompanion("event");
    private static final ByteString RETRY = ByteString.ColorUtilsCompanion("retry");

    public interface Callback {
        void onEvent(@Nullable String str, @Nullable String str2, String str3);

        void onRetryChange(long j);
    }

    public ServerSentEventReader(BufferedSource bufferedSource, Callback callback) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        if (callback == null) {
            throw new NullPointerException("callback == null");
        }
        this.source = bufferedSource;
        this.callback = callback;
    }

    final boolean processNextEvent() throws IOException {
        String id = this.lastId;
        Buffer buffer = new Buffer();
        String event = null;
        while (true) {
            long jIsEnabledMessage = this.source.IsEnabledMessage(CRLF);
            if (jIsEnabledMessage == -1) {
                return false;
            }
            byte bIsEnabledMessageCompanion = this.source.getIsEnabledMessage().IsEnabledMessageCompanion(0L);
            if (bIsEnabledMessageCompanion == 10 || bIsEnabledMessageCompanion == 13) {
                break;
            }
            if (bIsEnabledMessageCompanion != 105) {
                if (bIsEnabledMessageCompanion != 114) {
                    if (bIsEnabledMessageCompanion == 100) {
                        if (isKey(DATA)) {
                            parseData(buffer, jIsEnabledMessage);
                        } else {
                            this.source.WakelockPlusApiCompanion(jIsEnabledMessage);
                            skipCrAndOrLf();
                        }
                    } else if (bIsEnabledMessageCompanion == 101 && isKey(EVENT)) {
                        event = parseEvent(jIsEnabledMessage);
                    } else {
                        this.source.WakelockPlusApiCompanion(jIsEnabledMessage);
                        skipCrAndOrLf();
                    }
                } else if (isKey(RETRY)) {
                    parseRetry(jIsEnabledMessage);
                } else {
                    this.source.WakelockPlusApiCompanion(jIsEnabledMessage);
                    skipCrAndOrLf();
                }
            } else if (isKey(ID)) {
                id = parseId(jIsEnabledMessage);
            } else {
                this.source.WakelockPlusApiCompanion(jIsEnabledMessage);
                skipCrAndOrLf();
            }
        }
        completeEvent(id, event, buffer);
        return true;
    }

    private void completeEvent(String str, String str2, Buffer buffer) throws IOException {
        skipCrAndOrLf();
        if (buffer.size != 0) {
            this.lastId = str;
            buffer.WakelockPlusApiCompanion(1L);
            this.callback.onEvent(str, str2, buffer.IsEnabledMessageCompanion(buffer.size, Charsets.UTF_8));
        }
    }

    private void parseData(Buffer buffer, long j) throws IOException {
        buffer.FlutterError(10);
        this.source.IsEnabledMessage(buffer, j - skipNameAndDivider(4L));
        skipCrAndOrLf();
    }

    private String parseEvent(long j) throws IOException {
        long jSkipNameAndDivider = j - skipNameAndDivider(5L);
        String strColorUtilsCompanion = jSkipNameAndDivider != 0 ? this.source.ColorUtilsCompanion(jSkipNameAndDivider) : null;
        skipCrAndOrLf();
        return strColorUtilsCompanion;
    }

    private String parseId(long j) throws IOException {
        long jSkipNameAndDivider = j - skipNameAndDivider(2L);
        String strColorUtilsCompanion = jSkipNameAndDivider != 0 ? this.source.ColorUtilsCompanion(jSkipNameAndDivider) : null;
        skipCrAndOrLf();
        return strColorUtilsCompanion;
    }

    private void parseRetry(long j) throws IOException {
        long j2;
        try {
            j2 = Long.parseLong(this.source.ColorUtilsCompanion(j - skipNameAndDivider(5L)));
        } catch (NumberFormatException unused) {
            j2 = -1;
        }
        if (j2 != -1) {
            this.callback.onRetryChange(j2);
        }
        skipCrAndOrLf();
    }

    private boolean isKey(ByteString byteString) throws IOException {
        if (!this.source.IsEnabledMessageCompanion(0L, byteString)) {
            return false;
        }
        byte bIsEnabledMessageCompanion = this.source.getIsEnabledMessage().IsEnabledMessageCompanion(byteString.ColorUtilsCompanion());
        return bIsEnabledMessageCompanion == 58 || bIsEnabledMessageCompanion == 13 || bIsEnabledMessageCompanion == 10;
    }

    private void skipCrAndOrLf() throws IOException {
        if ((this.source.Messages_gKt() & 255) == 13 && this.source.ToggleMessage(1L) && this.source.getIsEnabledMessage().IsEnabledMessageCompanion(0L) == 10) {
            this.source.WakelockPlusApiCompanion(1L);
        }
    }

    private long skipNameAndDivider(long j) throws IOException {
        this.source.WakelockPlusApiCompanion(j);
        if (this.source.getIsEnabledMessage().IsEnabledMessageCompanion(0L) != 58) {
            return j;
        }
        this.source.WakelockPlusApiCompanion(1L);
        if (this.source.getIsEnabledMessage().IsEnabledMessageCompanion(0L) != 32) {
            return j + 1;
        }
        this.source.WakelockPlusApiCompanion(1L);
        return j + 2;
    }
}
