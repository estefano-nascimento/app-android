package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.ChannelLogger;
import io.grpc.InternalChannelz;
import io.grpc.InternalLogId;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class ChannelTracer {
    static final Logger FlutterError = Logger.getLogger(ChannelLogger.class.getName());
    private final long ColorUtils;
    final Object ColorUtilsCompanion = new Object();
    final InternalLogId IsEnabledMessage;

    @Nullable
    final Collection<InternalChannelz.ChannelTrace.Event> IsEnabledMessageCompanion;
    private int WakelockPlusApi;

    static /* synthetic */ int FlutterError(ChannelTracer channelTracer) {
        int i = channelTracer.WakelockPlusApi;
        channelTracer.WakelockPlusApi = i + 1;
        return i;
    }

    ChannelTracer(InternalLogId internalLogId, final int i, long j, String str) {
        Preconditions.checkNotNull(str, "description");
        this.IsEnabledMessage = (InternalLogId) Preconditions.checkNotNull(internalLogId, "logId");
        this.IsEnabledMessageCompanion = i > 0 ? new ArrayDeque<InternalChannelz.ChannelTrace.Event>() { // from class: io.grpc.internal.ChannelTracer.1
            @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
            public /* synthetic */ boolean add(Object obj) {
                InternalChannelz.ChannelTrace.Event event = (InternalChannelz.ChannelTrace.Event) obj;
                if (size() == i) {
                    removeFirst();
                }
                ChannelTracer.FlutterError(ChannelTracer.this);
                return super.add(event);
            }
        } : null;
        this.ColorUtils = j;
        InternalChannelz.ChannelTrace.Event.Builder builder = new InternalChannelz.ChannelTrace.Event.Builder();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" created");
        builder.FlutterError = sb.toString();
        builder.IsEnabledMessage = InternalChannelz.ChannelTrace.Event.Severity.CT_INFO;
        builder.ColorUtils = Long.valueOf(j);
        ColorUtilsCompanion(builder.ColorUtils());
    }

    /* JADX INFO: renamed from: io.grpc.internal.ChannelTracer$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[InternalChannelz.ChannelTrace.Event.Severity.values().length];
            ColorUtils = iArr;
            try {
                iArr[InternalChannelz.ChannelTrace.Event.Severity.CT_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[InternalChannelz.ChannelTrace.Event.Severity.CT_WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    final void ColorUtilsCompanion(InternalChannelz.ChannelTrace.Event event) {
        Level level;
        int i = AnonymousClass2.ColorUtils[event.ColorUtilsCompanion.ordinal()];
        if (i == 1) {
            level = Level.FINE;
        } else if (i == 2) {
            level = Level.FINER;
        } else {
            level = Level.FINEST;
        }
        synchronized (this.ColorUtilsCompanion) {
            Collection<InternalChannelz.ChannelTrace.Event> collection = this.IsEnabledMessageCompanion;
            if (collection != null) {
                collection.add(event);
            }
        }
        IsEnabledMessage(this.IsEnabledMessage, level, event.IsEnabledMessageCompanion);
    }

    final boolean IsEnabledMessageCompanion() {
        boolean z;
        synchronized (this.ColorUtilsCompanion) {
            z = this.IsEnabledMessageCompanion != null;
        }
        return z;
    }

    static void IsEnabledMessage(InternalLogId internalLogId, Level level, String str) {
        Logger logger = FlutterError;
        if (logger.isLoggable(level)) {
            StringBuilder sb = new StringBuilder("[");
            sb.append(internalLogId);
            sb.append("] ");
            sb.append(str);
            LogRecord logRecord = new LogRecord(level, sb.toString());
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    final void FlutterError(InternalChannelz.ChannelStats.Builder builder) {
        synchronized (this.ColorUtilsCompanion) {
            if (this.IsEnabledMessageCompanion == null) {
                return;
            }
            int i = this.WakelockPlusApi;
            ArrayList arrayList = new ArrayList(this.IsEnabledMessageCompanion);
            InternalChannelz.ChannelTrace.Builder builder2 = new InternalChannelz.ChannelTrace.Builder();
            builder2.ColorUtils = Long.valueOf(i);
            builder2.IsEnabledMessageCompanion = Long.valueOf(this.ColorUtils);
            builder2.ColorUtilsCompanion = Collections.unmodifiableList(new ArrayList(arrayList));
            Preconditions.checkNotNull(builder2.ColorUtils, "numEventsLogged");
            Preconditions.checkNotNull(builder2.IsEnabledMessageCompanion, "creationTimeNanos");
            builder.IsEnabledMessageCompanion = new InternalChannelz.ChannelTrace(builder2.ColorUtils.longValue(), builder2.IsEnabledMessageCompanion.longValue(), builder2.ColorUtilsCompanion, (byte) 0);
        }
    }
}
