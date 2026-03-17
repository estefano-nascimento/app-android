package okio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010\u0015\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\n\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010!R\u0014\u0010\u001e\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#"}, d2 = {"Lokio/GzipSource;", "Lokio/Source;", "p0", "<init>", "(Lokio/Source;)V", "", "", "p1", "p2", "", "FlutterError", "(Ljava/lang/String;II)V", "close", "()V", "Lokio/Buffer;", "", "read", "(Lokio/Buffer;J)J", "Lokio/Timeout;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "()Lokio/Timeout;", "IsEnabledMessageCompanion", "(Lokio/Buffer;JJ)V", "Ljava/util/zip/CRC32;", "Ljava/util/zip/CRC32;", "IsEnabledMessage", "Ljava/util/zip/Inflater;", "Ljava/util/zip/Inflater;", "ColorUtils", "Lokio/InflaterSource;", "ColorUtilsCompanion", "Lokio/InflaterSource;", "", "B", "Lokio/RealBufferedSource;", "Lokio/RealBufferedSource;"}, k = 1, mv = {1, 4, 1})
public final class GzipSource implements Source {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private byte FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final InflaterSource IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CRC32 IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Inflater ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RealBufferedSource ColorUtilsCompanion;

    public GzipSource(Source source) {
        Intrinsics.checkNotNullParameter(source, "");
        RealBufferedSource realBufferedSource = new RealBufferedSource(source);
        this.ColorUtilsCompanion = realBufferedSource;
        Inflater inflater = new Inflater(true);
        this.ColorUtils = inflater;
        this.IsEnabledMessageCompanion = new InflaterSource(realBufferedSource, inflater);
        this.IsEnabledMessage = new CRC32();
    }

    @Override // okio.Source
    public final long read(Buffer p0, long p1) throws IOException {
        long j;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(p1);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (p1 == 0) {
            return 0L;
        }
        if (this.FlutterError == 0) {
            if (this.ColorUtilsCompanion.ToggleMessage(10L)) {
                byte bIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessage.IsEnabledMessageCompanion(3L);
                boolean z = ((bIsEnabledMessageCompanion >> 1) & 1) == 1;
                if (z) {
                    IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage, 0L, 10L);
                }
                RealBufferedSource realBufferedSource = this.ColorUtilsCompanion;
                if (realBufferedSource.ToggleMessage(2L)) {
                    FlutterError("ID1ID2", 8075, realBufferedSource.IsEnabledMessage.CoroutineDebuggingKt());
                    this.ColorUtilsCompanion.WakelockPlusApiCompanion(8L);
                    if (((bIsEnabledMessageCompanion >> 2) & 1) == 1) {
                        if (!this.ColorUtilsCompanion.ToggleMessage(2L)) {
                            throw new EOFException();
                        }
                        if (z) {
                            IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage, 0L, 2L);
                        }
                        long jColorUtilsCompanion = Util.ColorUtilsCompanion(this.ColorUtilsCompanion.IsEnabledMessage.CoroutineDebuggingKt());
                        if (this.ColorUtilsCompanion.ToggleMessage(jColorUtilsCompanion)) {
                            if (z) {
                                j = jColorUtilsCompanion;
                                IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage, 0L, jColorUtilsCompanion);
                            } else {
                                j = jColorUtilsCompanion;
                            }
                            this.ColorUtilsCompanion.WakelockPlusApiCompanion(j);
                        } else {
                            throw new EOFException();
                        }
                    }
                    if (((bIsEnabledMessageCompanion >> 3) & 1) == 1) {
                        long jColorUtilsCompanion2 = this.ColorUtilsCompanion.ColorUtilsCompanion((byte) 0, 0L, Long.MAX_VALUE);
                        if (jColorUtilsCompanion2 == -1) {
                            throw new EOFException();
                        }
                        if (z) {
                            IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage, 0L, jColorUtilsCompanion2 + 1);
                        }
                        this.ColorUtilsCompanion.WakelockPlusApiCompanion(jColorUtilsCompanion2 + 1);
                    }
                    if (((bIsEnabledMessageCompanion >> 4) & 1) == 1) {
                        long jColorUtilsCompanion3 = this.ColorUtilsCompanion.ColorUtilsCompanion((byte) 0, 0L, Long.MAX_VALUE);
                        if (jColorUtilsCompanion3 == -1) {
                            throw new EOFException();
                        }
                        if (z) {
                            IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage, 0L, jColorUtilsCompanion3 + 1);
                        }
                        this.ColorUtilsCompanion.WakelockPlusApiCompanion(jColorUtilsCompanion3 + 1);
                    }
                    if (z) {
                        RealBufferedSource realBufferedSource2 = this.ColorUtilsCompanion;
                        if (realBufferedSource2.ToggleMessage(2L)) {
                            FlutterError("FHCRC", Util.ColorUtilsCompanion(realBufferedSource2.IsEnabledMessage.CoroutineDebuggingKt()), (short) this.IsEnabledMessage.getValue());
                            this.IsEnabledMessage.reset();
                        } else {
                            throw new EOFException();
                        }
                    }
                    this.FlutterError = (byte) 1;
                } else {
                    throw new EOFException();
                }
            } else {
                throw new EOFException();
            }
        }
        if (this.FlutterError == 1) {
            long j2 = p0.size;
            long j3 = this.IsEnabledMessageCompanion.read(p0, p1);
            if (j3 != -1) {
                IsEnabledMessageCompanion(p0, j2, j3);
                return j3;
            }
            this.FlutterError = (byte) 2;
        }
        if (this.FlutterError == 2) {
            RealBufferedSource realBufferedSource3 = this.ColorUtilsCompanion;
            if (realBufferedSource3.ToggleMessage(4L)) {
                FlutterError("CRC", Util.ColorUtilsCompanion(realBufferedSource3.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0()), (int) this.IsEnabledMessage.getValue());
                RealBufferedSource realBufferedSource4 = this.ColorUtilsCompanion;
                if (realBufferedSource4.ToggleMessage(4L)) {
                    FlutterError("ISIZE", Util.ColorUtilsCompanion(realBufferedSource4.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0()), (int) this.ColorUtils.getBytesWritten());
                    this.FlutterError = (byte) 3;
                    if (!this.ColorUtilsCompanion.WakelockPlusApiCompanion()) {
                        throw new IOException("gzip finished without exhausting source");
                    }
                } else {
                    throw new EOFException();
                }
            } else {
                throw new EOFException();
            }
        }
        return -1L;
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: timeout */
    public final Timeout getIsEnabledMessage() {
        return this.ColorUtilsCompanion.getIsEnabledMessage();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.IsEnabledMessageCompanion.close();
    }

    private final void IsEnabledMessageCompanion(Buffer p0, long p1, long p2) {
        Segment segment = p0.head;
        Intrinsics.checkNotNull(segment);
        while (p1 >= segment.limit - segment.pos) {
            p1 -= (long) (segment.limit - segment.pos);
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
        }
        while (p2 > 0) {
            int i = (int) (((long) segment.pos) + p1);
            int iMin = (int) Math.min(segment.limit - i, p2);
            this.IsEnabledMessage.update(segment.data, i, iMin);
            p2 -= (long) iMin;
            segment = segment.next;
            Intrinsics.checkNotNull(segment);
            p1 = 0;
        }
    }

    private static void FlutterError(String p0, int p1, int p2) throws IOException {
        if (p2 == p1) {
            return;
        }
        String str = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{p0, Integer.valueOf(p2), Integer.valueOf(p1)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "");
        throw new IOException(str);
    }
}
