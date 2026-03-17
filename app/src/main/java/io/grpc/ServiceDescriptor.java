package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class ServiceDescriptor {
    public final Collection<MethodDescriptor<?, ?>> ColorUtilsCompanion;
    final String FlutterError;
    private final Object IsEnabledMessage;

    public /* synthetic */ ServiceDescriptor(Builder builder, byte b) {
        this(builder);
    }

    private ServiceDescriptor(Builder builder) {
        String str = builder.FlutterError;
        this.FlutterError = str;
        List<MethodDescriptor> list = builder.IsEnabledMessage;
        HashSet hashSet = new HashSet(list.size());
        for (MethodDescriptor methodDescriptor : list) {
            Preconditions.checkNotNull(methodDescriptor, "method");
            String str2 = methodDescriptor.WakelockPlusApiCompanion;
            Preconditions.checkArgument(str.equals(str2), "service names %s != %s", str2, str);
            Preconditions.checkArgument(hashSet.add(methodDescriptor.ColorUtils), "duplicate name %s", methodDescriptor.ColorUtils);
        }
        this.ColorUtilsCompanion = Collections.unmodifiableList(new ArrayList(builder.IsEnabledMessage));
        this.IsEnabledMessage = builder.ColorUtilsCompanion;
    }

    public static Builder ColorUtils(String str) {
        return new Builder(str, (byte) 0);
    }

    public static final class Builder {
        private Object ColorUtilsCompanion;
        private String FlutterError;
        public List<MethodDescriptor<?, ?>> IsEnabledMessage;

        /* synthetic */ Builder(String str, byte b) {
            this(str);
        }

        static /* synthetic */ Builder IsEnabledMessage(Builder builder, Collection collection) {
            builder.IsEnabledMessage.addAll(collection);
            return builder;
        }

        private Builder(String str) {
            this.IsEnabledMessage = new ArrayList();
            this.FlutterError = (String) Preconditions.checkNotNull(str, "name");
        }
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("name", this.FlutterError).add("schemaDescriptor", this.IsEnabledMessage).add("methods", this.ColorUtilsCompanion).omitNullValues().toString();
    }

    public ServiceDescriptor(String str, Collection<MethodDescriptor<?, ?>> collection) {
        this(Builder.IsEnabledMessage(new Builder(str, (byte) 0), (Collection) Preconditions.checkNotNull(collection, "methods")));
    }
}
