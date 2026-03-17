package io.grpc;

import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerServiceDefinition {
    public final Map<String, ServerMethodDefinition<?, ?>> ColorUtils;
    private final ServiceDescriptor ColorUtilsCompanion;

    public /* synthetic */ ServerServiceDefinition(ServiceDescriptor serviceDescriptor, Map map, byte b) {
        this(serviceDescriptor, map);
    }

    public static Builder IsEnabledMessageCompanion(ServiceDescriptor serviceDescriptor) {
        return new Builder(serviceDescriptor, (byte) 0);
    }

    private ServerServiceDefinition(ServiceDescriptor serviceDescriptor, Map<String, ServerMethodDefinition<?, ?>> map) {
        this.ColorUtilsCompanion = (ServiceDescriptor) Preconditions.checkNotNull(serviceDescriptor, "serviceDescriptor");
        this.ColorUtils = Collections.unmodifiableMap(new HashMap(map));
    }

    public static final class Builder {
        public final Map<String, ServerMethodDefinition<?, ?>> ColorUtilsCompanion;
        public final ServiceDescriptor FlutterError;
        public final String IsEnabledMessage;

        /* synthetic */ Builder(ServiceDescriptor serviceDescriptor, byte b) {
            this(serviceDescriptor);
        }

        private Builder(ServiceDescriptor serviceDescriptor) {
            this.ColorUtilsCompanion = new HashMap();
            this.FlutterError = (ServiceDescriptor) Preconditions.checkNotNull(serviceDescriptor, "serviceDescriptor");
            this.IsEnabledMessage = serviceDescriptor.FlutterError;
        }

        public final <ReqT, RespT> Builder ColorUtilsCompanion(ServerMethodDefinition<ReqT, RespT> serverMethodDefinition) {
            MethodDescriptor<ReqT, RespT> methodDescriptor = serverMethodDefinition.ColorUtilsCompanion;
            Preconditions.checkArgument(this.IsEnabledMessage.equals(methodDescriptor.WakelockPlusApiCompanion), "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", this.IsEnabledMessage, methodDescriptor.ColorUtils);
            String str = methodDescriptor.ColorUtils;
            Preconditions.checkState(!this.ColorUtilsCompanion.containsKey(str), "Method by same name already registered: %s", str);
            this.ColorUtilsCompanion.put(str, serverMethodDefinition);
            return this;
        }
    }
}
