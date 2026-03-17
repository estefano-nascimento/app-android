package io.grpc.util;

import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.Attributes;
import io.grpc.ForwardingServerCall;
import io.grpc.ForwardingServerCallListener;
import io.grpc.Metadata;
import io.grpc.ServerCall;
import io.grpc.ServerCallHandler;
import io.grpc.ServerInterceptor;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.internal.SerializingExecutor;
import java.util.concurrent.ExecutionException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TransmitStatusRuntimeExceptionInterceptor implements ServerInterceptor {
    private TransmitStatusRuntimeExceptionInterceptor() {
    }

    @Override // io.grpc.ServerInterceptor
    public final <ReqT, RespT> ServerCall.Listener<ReqT> ColorUtils(ServerCall<ReqT, RespT> serverCall, Metadata metadata, ServerCallHandler<ReqT, RespT> serverCallHandler) {
        final SerializingServerCall serializingServerCall = new SerializingServerCall(serverCall);
        return new ForwardingServerCallListener.SimpleForwardingServerCallListener<ReqT>(serverCallHandler.IsEnabledMessageCompanion(serializingServerCall, metadata)) { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.1
            @Override // io.grpc.ForwardingServerCallListener, io.grpc.ServerCall.Listener
            public final void FlutterError(ReqT reqt) {
                try {
                    super.FlutterError(reqt);
                } catch (StatusRuntimeException e) {
                    Metadata metadata2 = e.ColorUtils;
                    if (metadata2 == null) {
                        metadata2 = new Metadata();
                    }
                    serializingServerCall.ColorUtils(e.ColorUtilsCompanion, metadata2);
                }
            }

            @Override // io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener, io.grpc.ForwardingServerCallListener, io.grpc.PartialForwardingServerCallListener, io.grpc.ServerCall.Listener
            public final void IsEnabledMessageCompanion() {
                try {
                    super.IsEnabledMessageCompanion();
                } catch (StatusRuntimeException e) {
                    Metadata metadata2 = e.ColorUtils;
                    if (metadata2 == null) {
                        metadata2 = new Metadata();
                    }
                    serializingServerCall.ColorUtils(e.ColorUtilsCompanion, metadata2);
                }
            }

            @Override // io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener, io.grpc.ForwardingServerCallListener, io.grpc.PartialForwardingServerCallListener, io.grpc.ServerCall.Listener
            public final void ColorUtilsCompanion() {
                try {
                    super.ColorUtilsCompanion();
                } catch (StatusRuntimeException e) {
                    Metadata metadata2 = e.ColorUtils;
                    if (metadata2 == null) {
                        metadata2 = new Metadata();
                    }
                    serializingServerCall.ColorUtils(e.ColorUtilsCompanion, metadata2);
                }
            }

            @Override // io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener, io.grpc.ForwardingServerCallListener, io.grpc.PartialForwardingServerCallListener, io.grpc.ServerCall.Listener
            public final void ColorUtils() {
                try {
                    super.ColorUtils();
                } catch (StatusRuntimeException e) {
                    Metadata metadata2 = e.ColorUtils;
                    if (metadata2 == null) {
                        metadata2 = new Metadata();
                    }
                    serializingServerCall.ColorUtils(e.ColorUtilsCompanion, metadata2);
                }
            }

            @Override // io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener, io.grpc.ForwardingServerCallListener, io.grpc.PartialForwardingServerCallListener, io.grpc.ServerCall.Listener
            public final void FlutterError() {
                try {
                    super.FlutterError();
                } catch (StatusRuntimeException e) {
                    Metadata metadata2 = e.ColorUtils;
                    if (metadata2 == null) {
                        metadata2 = new Metadata();
                    }
                    serializingServerCall.ColorUtils(e.ColorUtilsCompanion, metadata2);
                }
            }
        };
    }

    static class SerializingServerCall<ReqT, RespT> extends ForwardingServerCall.SimpleForwardingServerCall<ReqT, RespT> {
        private final SerializingExecutor ColorUtils;
        private boolean ColorUtilsCompanion;

        static /* synthetic */ boolean IsEnabledMessage(SerializingServerCall serializingServerCall) {
            serializingServerCall.ColorUtilsCompanion = true;
            return true;
        }

        SerializingServerCall(ServerCall<ReqT, RespT> serverCall) {
            super(serverCall);
            this.ColorUtils = new SerializingExecutor(MoreExecutors.directExecutor());
            this.ColorUtilsCompanion = false;
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.ServerCall
        public final void IsEnabledMessageCompanion(final RespT respt) {
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.1
                @Override // java.lang.Runnable
                public void run() {
                    SerializingServerCall.super.IsEnabledMessageCompanion(respt);
                }
            });
        }

        @Override // io.grpc.ForwardingServerCall.SimpleForwardingServerCall, io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final void ColorUtils(final int i) {
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.2
                @Override // java.lang.Runnable
                public void run() {
                    SerializingServerCall.super.ColorUtils(i);
                }
            });
        }

        @Override // io.grpc.ForwardingServerCall.SimpleForwardingServerCall, io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final void ColorUtilsCompanion(final Metadata metadata) {
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.3
                @Override // java.lang.Runnable
                public void run() {
                    SerializingServerCall.super.ColorUtilsCompanion(metadata);
                }
            });
        }

        @Override // io.grpc.ForwardingServerCall.SimpleForwardingServerCall, io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final void ColorUtils(final Status status, final Metadata metadata) {
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.4
                @Override // java.lang.Runnable
                public void run() {
                    if (SerializingServerCall.this.ColorUtilsCompanion) {
                        return;
                    }
                    SerializingServerCall.IsEnabledMessage(SerializingServerCall.this);
                    SerializingServerCall.super.ColorUtils(status, metadata);
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.ForwardingServerCall.SimpleForwardingServerCall, io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final boolean FlutterError() {
            final SettableFuture settableFutureCreate = SettableFuture.create();
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.5
                @Override // java.lang.Runnable
                public void run() {
                    settableFutureCreate.set(Boolean.valueOf(SerializingServerCall.super.FlutterError()));
                }
            });
            try {
                return ((Boolean) settableFutureCreate.get()).booleanValue();
            } catch (InterruptedException e) {
                throw new RuntimeException("Encountered error during serialized access", e);
            } catch (ExecutionException e2) {
                throw new RuntimeException("Encountered error during serialized access", e2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.ForwardingServerCall.SimpleForwardingServerCall, io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final boolean IsEnabledMessage() {
            final SettableFuture settableFutureCreate = SettableFuture.create();
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.6
                @Override // java.lang.Runnable
                public void run() {
                    settableFutureCreate.set(Boolean.valueOf(SerializingServerCall.super.IsEnabledMessage()));
                }
            });
            try {
                return ((Boolean) settableFutureCreate.get()).booleanValue();
            } catch (InterruptedException e) {
                throw new RuntimeException("Encountered error during serialized access", e);
            } catch (ExecutionException e2) {
                throw new RuntimeException("Encountered error during serialized access", e2);
            }
        }

        @Override // io.grpc.ForwardingServerCall.SimpleForwardingServerCall, io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final void ColorUtilsCompanion(final boolean z) {
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.7
                @Override // java.lang.Runnable
                public void run() {
                    SerializingServerCall.super.ColorUtilsCompanion(z);
                }
            });
        }

        @Override // io.grpc.ForwardingServerCall.SimpleForwardingServerCall, io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final void FlutterError(final String str) {
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.8
                @Override // java.lang.Runnable
                public void run() {
                    SerializingServerCall.super.FlutterError(str);
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.ForwardingServerCall.SimpleForwardingServerCall, io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final Attributes ColorUtils() {
            final SettableFuture settableFutureCreate = SettableFuture.create();
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.9
                @Override // java.lang.Runnable
                public void run() {
                    settableFutureCreate.set(SerializingServerCall.super.ColorUtils());
                }
            });
            try {
                return (Attributes) settableFutureCreate.get();
            } catch (InterruptedException e) {
                throw new RuntimeException("Encountered error during serialized access", e);
            } catch (ExecutionException e2) {
                throw new RuntimeException("Encountered error during serialized access", e2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.ForwardingServerCall.SimpleForwardingServerCall, io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        @Nullable
        public final String IsEnabledMessageCompanion() {
            final SettableFuture settableFutureCreate = SettableFuture.create();
            this.ColorUtils.execute(new Runnable() { // from class: io.grpc.util.TransmitStatusRuntimeExceptionInterceptor.SerializingServerCall.10
                @Override // java.lang.Runnable
                public void run() {
                    settableFutureCreate.set(SerializingServerCall.super.IsEnabledMessageCompanion());
                }
            });
            try {
                return (String) settableFutureCreate.get();
            } catch (InterruptedException e) {
                throw new RuntimeException("Encountered error during serialized access", e);
            } catch (ExecutionException e2) {
                throw new RuntimeException("Encountered error during serialized access", e2);
            }
        }
    }
}
