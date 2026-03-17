package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.ChannelLogger;
import io.grpc.InternalChannelz;
import io.grpc.InternalLogId;
import java.text.MessageFormat;
import java.util.Collection;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
final class ChannelLoggerImpl extends ChannelLogger {
    private final TimeProvider FlutterError;
    private final ChannelTracer IsEnabledMessageCompanion;

    ChannelLoggerImpl(ChannelTracer channelTracer, TimeProvider timeProvider) {
        this.IsEnabledMessageCompanion = (ChannelTracer) Preconditions.checkNotNull(channelTracer, "tracer");
        this.FlutterError = (TimeProvider) Preconditions.checkNotNull(timeProvider, "time");
    }

    @Override // io.grpc.ChannelLogger
    public final void IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel channelLogLevel, String str, Object... objArr) {
        IsEnabledMessageCompanion(channelLogLevel, ((channelLogLevel == ChannelLogger.ChannelLogLevel.DEBUG || !this.IsEnabledMessageCompanion.IsEnabledMessageCompanion()) && !ChannelTracer.FlutterError.isLoggable(IsEnabledMessage(channelLogLevel))) ? null : MessageFormat.format(str, objArr));
    }

    static void IsEnabledMessageCompanion(InternalLogId internalLogId, ChannelLogger.ChannelLogLevel channelLogLevel, String str) {
        Level levelIsEnabledMessage = IsEnabledMessage(channelLogLevel);
        if (ChannelTracer.FlutterError.isLoggable(levelIsEnabledMessage)) {
            ChannelTracer.IsEnabledMessage(internalLogId, levelIsEnabledMessage, str);
        }
    }

    static void ColorUtils(InternalLogId internalLogId, ChannelLogger.ChannelLogLevel channelLogLevel, String str, Object... objArr) {
        Level levelIsEnabledMessage = IsEnabledMessage(channelLogLevel);
        if (ChannelTracer.FlutterError.isLoggable(levelIsEnabledMessage)) {
            ChannelTracer.IsEnabledMessage(internalLogId, levelIsEnabledMessage, MessageFormat.format(str, objArr));
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.ChannelLoggerImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[ChannelLogger.ChannelLogLevel.values().length];
            ColorUtils = iArr;
            try {
                iArr[ChannelLogger.ChannelLogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[ChannelLogger.ChannelLogLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtils[ChannelLogger.ChannelLogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static Level IsEnabledMessage(ChannelLogger.ChannelLogLevel channelLogLevel) {
        int i = AnonymousClass1.ColorUtils[channelLogLevel.ordinal()];
        if (i == 1 || i == 2) {
            return Level.FINE;
        }
        if (i == 3) {
            return Level.FINER;
        }
        return Level.FINEST;
    }

    @Override // io.grpc.ChannelLogger
    public final void IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel channelLogLevel, String str) {
        InternalChannelz.ChannelTrace.Event.Severity severity;
        InternalLogId internalLogId = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Level levelIsEnabledMessage = IsEnabledMessage(channelLogLevel);
        if (ChannelTracer.FlutterError.isLoggable(levelIsEnabledMessage)) {
            ChannelTracer.IsEnabledMessage(internalLogId, levelIsEnabledMessage, str);
        }
        if (channelLogLevel == ChannelLogger.ChannelLogLevel.DEBUG || !this.IsEnabledMessageCompanion.IsEnabledMessageCompanion() || channelLogLevel == ChannelLogger.ChannelLogLevel.DEBUG) {
            return;
        }
        ChannelTracer channelTracer = this.IsEnabledMessageCompanion;
        InternalChannelz.ChannelTrace.Event.Builder builder = new InternalChannelz.ChannelTrace.Event.Builder();
        builder.FlutterError = str;
        int i = AnonymousClass1.ColorUtils[channelLogLevel.ordinal()];
        if (i == 1) {
            severity = InternalChannelz.ChannelTrace.Event.Severity.CT_ERROR;
        } else if (i == 2) {
            severity = InternalChannelz.ChannelTrace.Event.Severity.CT_WARNING;
        } else {
            severity = InternalChannelz.ChannelTrace.Event.Severity.CT_INFO;
        }
        builder.IsEnabledMessage = severity;
        builder.ColorUtils = Long.valueOf(this.FlutterError.ColorUtils());
        InternalChannelz.ChannelTrace.Event eventColorUtils = builder.ColorUtils();
        synchronized (channelTracer.ColorUtilsCompanion) {
            Collection<InternalChannelz.ChannelTrace.Event> collection = channelTracer.IsEnabledMessageCompanion;
            if (collection != null) {
                collection.add(eventColorUtils);
            }
        }
    }
}
