package io.grpc.stub;

import com.appsflyer.AppsFlyerProperties;
import com.google.common.base.Preconditions;
import io.grpc.CallCredentials;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ClientInterceptor;
import io.grpc.ClientInterceptors;
import io.grpc.Deadline;
import io.grpc.stub.AbstractStub;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
public abstract class AbstractStub<S extends AbstractStub<S>> {
    private final CallOptions callOptions;
    private final Channel channel;

    public interface StubFactory<T extends AbstractStub<T>> {
        T newStub(Channel channel, CallOptions callOptions);
    }

    protected abstract S build(Channel channel, CallOptions callOptions);

    protected AbstractStub(Channel channel) {
        this(channel, CallOptions.FlutterError);
    }

    protected AbstractStub(Channel channel, CallOptions callOptions) {
        this.channel = (Channel) Preconditions.checkNotNull(channel, AppsFlyerProperties.CHANNEL);
        this.callOptions = (CallOptions) Preconditions.checkNotNull(callOptions, "callOptions");
    }

    public static <T extends AbstractStub<T>> T newStub(StubFactory<T> stubFactory, Channel channel) {
        return (T) newStub(stubFactory, channel, CallOptions.FlutterError);
    }

    public static <T extends AbstractStub<T>> T newStub(StubFactory<T> stubFactory, Channel channel, CallOptions callOptions) {
        return (T) stubFactory.newStub(channel, callOptions);
    }

    @Deprecated
    public final S withChannel(Channel channel) {
        return (S) build(channel, this.callOptions);
    }

    public final <T> S withOption(CallOptions.Key<T> key, T t) {
        return (S) build(this.channel, this.callOptions.FlutterError(key, t));
    }

    public final S withInterceptors(ClientInterceptor... clientInterceptorArr) {
        return (S) build(ClientInterceptors.IsEnabledMessageCompanion(this.channel, clientInterceptorArr), this.callOptions);
    }

    public final S withMaxInboundMessageSize(int i) {
        return (S) build(this.channel, this.callOptions.ColorUtilsCompanion(i));
    }

    public final S withMaxOutboundMessageSize(int i) {
        return (S) build(this.channel, this.callOptions.IsEnabledMessage(i));
    }

    public final S withCallCredentials(CallCredentials callCredentials) {
        Channel channel = this.channel;
        CallOptions.Builder builderColorUtilsCompanion = CallOptions.ColorUtilsCompanion(this.callOptions);
        builderColorUtilsCompanion.IsEnabledMessageCompanion = callCredentials;
        return (S) build(channel, CallOptions.Builder.ColorUtilsCompanion(builderColorUtilsCompanion));
    }

    public final S withCompression(String str) {
        Channel channel = this.channel;
        CallOptions.Builder builderColorUtilsCompanion = CallOptions.ColorUtilsCompanion(this.callOptions);
        builderColorUtilsCompanion.ColorUtilsCompanion = str;
        return (S) build(channel, CallOptions.Builder.ColorUtilsCompanion(builderColorUtilsCompanion));
    }

    public final S withDeadline(@Nullable Deadline deadline) {
        Channel channel = this.channel;
        CallOptions.Builder builderColorUtilsCompanion = CallOptions.ColorUtilsCompanion(this.callOptions);
        builderColorUtilsCompanion.FlutterError = deadline;
        return (S) build(channel, CallOptions.Builder.ColorUtilsCompanion(builderColorUtilsCompanion));
    }

    public final S withDeadlineAfter(long j, TimeUnit timeUnit) {
        Channel channel = this.channel;
        CallOptions callOptions = this.callOptions;
        Deadline deadlineIsEnabledMessageCompanion = Deadline.IsEnabledMessageCompanion(j, timeUnit);
        CallOptions.Builder builderColorUtilsCompanion = CallOptions.ColorUtilsCompanion(callOptions);
        builderColorUtilsCompanion.FlutterError = deadlineIsEnabledMessageCompanion;
        return (S) build(channel, CallOptions.Builder.ColorUtilsCompanion(builderColorUtilsCompanion));
    }

    public final S withExecutor(Executor executor) {
        Channel channel = this.channel;
        CallOptions.Builder builderColorUtilsCompanion = CallOptions.ColorUtilsCompanion(this.callOptions);
        builderColorUtilsCompanion.ToggleMessage = executor;
        return (S) build(channel, CallOptions.Builder.ColorUtilsCompanion(builderColorUtilsCompanion));
    }

    public final S withWaitForReady() {
        Channel channel = this.channel;
        CallOptions.Builder builderColorUtilsCompanion = CallOptions.ColorUtilsCompanion(this.callOptions);
        builderColorUtilsCompanion.ToggleMessageCompanion = Boolean.TRUE;
        return (S) build(channel, CallOptions.Builder.ColorUtilsCompanion(builderColorUtilsCompanion));
    }

    public final Channel getChannel() {
        return this.channel;
    }

    public final CallOptions getCallOptions() {
        return this.callOptions;
    }
}
