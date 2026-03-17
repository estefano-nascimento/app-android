package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractManagedChannelImplBuilder<T extends ManagedChannelBuilder<T>> extends ManagedChannelBuilder<T> {
    protected int IsEnabledMessage = ErrorCode.YT_SDK_VERIFY_ERROR;

    protected abstract ManagedChannelBuilder<?> IsEnabledMessage();

    @Override // io.grpc.ManagedChannelBuilder
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public T ColorUtils() {
        IsEnabledMessage().ColorUtils();
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public T ColorUtils(long j, TimeUnit timeUnit) {
        IsEnabledMessage().ColorUtils(j, timeUnit);
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public final ManagedChannel ColorUtilsCompanion() {
        return IsEnabledMessage().ColorUtilsCompanion();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", IsEnabledMessage()).toString();
    }
}
