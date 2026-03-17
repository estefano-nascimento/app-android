package io.grpc;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ChannelLogger {

    public enum ChannelLogLevel {
        DEBUG,
        INFO,
        WARNING,
        ERROR
    }

    public abstract void IsEnabledMessageCompanion(ChannelLogLevel channelLogLevel, String str);

    public abstract void IsEnabledMessageCompanion(ChannelLogLevel channelLogLevel, String str, Object... objArr);
}
