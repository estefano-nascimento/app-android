package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.grpc.ClientStreamTracer;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
public final class CallOptions {
    public static final CallOptions FlutterError;

    @Nullable
    public final String ColorUtils;

    @Nullable
    public final Deadline ColorUtilsCompanion;

    @Nullable
    public final String IsEnabledMessage;

    @Nullable
    public final CallCredentials IsEnabledMessageCompanion;

    @Nullable
    public final Executor Messages_gKt;

    @Nullable
    public final Boolean ToggleMessage;

    @Nullable
    public final Integer ToggleMessageCompanion;
    public final List<ClientStreamTracer.Factory> WakelockPlusApi;

    @Nullable
    public final Integer WakelockPlusApiCompanion;
    private final Object[][] WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* synthetic */ CallOptions(Builder builder, byte b) {
        this(builder);
    }

    static {
        Builder builder = new Builder();
        builder.ColorUtils = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        builder.WakelockPlusApi = Collections.emptyList();
        FlutterError = Builder.ColorUtilsCompanion(builder);
    }

    private CallOptions(Builder builder) {
        this.ColorUtilsCompanion = builder.FlutterError;
        this.Messages_gKt = builder.ToggleMessage;
        this.IsEnabledMessage = builder.IsEnabledMessage;
        this.IsEnabledMessageCompanion = builder.IsEnabledMessageCompanion;
        this.ColorUtils = builder.ColorUtilsCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = builder.ColorUtils;
        this.WakelockPlusApi = builder.WakelockPlusApi;
        this.ToggleMessage = builder.ToggleMessageCompanion;
        this.ToggleMessageCompanion = builder.WakelockPlusApiCompanion;
        this.WakelockPlusApiCompanion = builder.Messages_gKt;
    }

    public static class Builder {
        Object[][] ColorUtils;
        public String ColorUtilsCompanion;
        public Deadline FlutterError;
        String IsEnabledMessage;
        public CallCredentials IsEnabledMessageCompanion;
        Integer Messages_gKt;
        public Executor ToggleMessage;
        public Boolean ToggleMessageCompanion;
        public List<ClientStreamTracer.Factory> WakelockPlusApi;
        Integer WakelockPlusApiCompanion;

        Builder() {
        }

        public static /* synthetic */ CallOptions ColorUtilsCompanion(Builder builder) {
            return new CallOptions(builder, (byte) 0);
        }
    }

    public static final class Key<T> {
        private final T ColorUtils = null;
        private final String IsEnabledMessage;

        private Key(String str) {
            this.IsEnabledMessage = str;
        }

        public static <T> Key<T> IsEnabledMessage(String str) {
            Preconditions.checkNotNull(str, "debugString");
            return new Key<>(str);
        }

        public final String toString() {
            return this.IsEnabledMessage;
        }
    }

    public final <T> CallOptions FlutterError(Key<T> key, T t) {
        Preconditions.checkNotNull(key, Constants.KEY);
        Preconditions.checkNotNull(t, "value");
        Builder builderColorUtilsCompanion = ColorUtilsCompanion(this);
        int i = 0;
        while (true) {
            Object[][] objArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (i >= objArr.length) {
                i = -1;
                break;
            }
            if (key.equals(objArr[i][0])) {
                break;
            }
            i++;
        }
        builderColorUtilsCompanion.ColorUtils = (Object[][]) Array.newInstance((Class<?>) Object.class, this.WakelockPlusApiCompanionExternalSyntheticLambda0.length + (i == -1 ? 1 : 0), 2);
        System.arraycopy(this.WakelockPlusApiCompanionExternalSyntheticLambda0, 0, builderColorUtilsCompanion.ColorUtils, 0, this.WakelockPlusApiCompanionExternalSyntheticLambda0.length);
        if (i == -1) {
            builderColorUtilsCompanion.ColorUtils[this.WakelockPlusApiCompanionExternalSyntheticLambda0.length] = new Object[]{key, t};
        } else {
            builderColorUtilsCompanion.ColorUtils[i] = new Object[]{key, t};
        }
        return Builder.ColorUtilsCompanion(builderColorUtilsCompanion);
    }

    public final <T> T IsEnabledMessageCompanion(Key<T> key) {
        Preconditions.checkNotNull(key, Constants.KEY);
        int i = 0;
        while (true) {
            Object[][] objArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (i >= objArr.length) {
                return (T) ((Key) key).ColorUtils;
            }
            if (key.equals(objArr[i][0])) {
                return (T) this.WakelockPlusApiCompanionExternalSyntheticLambda0[i][1];
            }
            i++;
        }
    }

    public final CallOptions ColorUtilsCompanion(int i) {
        Preconditions.checkArgument(i >= 0, "invalid maxsize %s", i);
        Builder builderColorUtilsCompanion = ColorUtilsCompanion(this);
        builderColorUtilsCompanion.WakelockPlusApiCompanion = Integer.valueOf(i);
        return Builder.ColorUtilsCompanion(builderColorUtilsCompanion);
    }

    public final CallOptions IsEnabledMessage(int i) {
        Preconditions.checkArgument(i >= 0, "invalid maxsize %s", i);
        Builder builderColorUtilsCompanion = ColorUtilsCompanion(this);
        builderColorUtilsCompanion.Messages_gKt = Integer.valueOf(i);
        return Builder.ColorUtilsCompanion(builderColorUtilsCompanion);
    }

    public static Builder ColorUtilsCompanion(CallOptions callOptions) {
        Builder builder = new Builder();
        builder.FlutterError = callOptions.ColorUtilsCompanion;
        builder.ToggleMessage = callOptions.Messages_gKt;
        builder.IsEnabledMessage = callOptions.IsEnabledMessage;
        builder.IsEnabledMessageCompanion = callOptions.IsEnabledMessageCompanion;
        builder.ColorUtilsCompanion = callOptions.ColorUtils;
        builder.ColorUtils = callOptions.WakelockPlusApiCompanionExternalSyntheticLambda0;
        builder.WakelockPlusApi = callOptions.WakelockPlusApi;
        builder.ToggleMessageCompanion = callOptions.ToggleMessage;
        builder.WakelockPlusApiCompanion = callOptions.ToggleMessageCompanion;
        builder.Messages_gKt = callOptions.WakelockPlusApiCompanion;
        return builder;
    }

    public final String toString() {
        MoreObjects.ToStringHelper toStringHelperAdd = MoreObjects.toStringHelper(this).add("deadline", this.ColorUtilsCompanion).add("authority", this.IsEnabledMessage).add("callCredentials", this.IsEnabledMessageCompanion);
        Executor executor = this.Messages_gKt;
        return toStringHelperAdd.add("executor", executor != null ? executor.getClass() : null).add("compressorName", this.ColorUtils).add("customOptions", Arrays.deepToString(this.WakelockPlusApiCompanionExternalSyntheticLambda0)).add("waitForReady", Boolean.TRUE.equals(this.ToggleMessage)).add("maxInboundMessageSize", this.ToggleMessageCompanion).add("maxOutboundMessageSize", this.WakelockPlusApiCompanion).add("streamTracerFactories", this.WakelockPlusApi).toString();
    }
}
