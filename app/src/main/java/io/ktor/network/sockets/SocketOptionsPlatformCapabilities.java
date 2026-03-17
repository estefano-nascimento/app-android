package io.ktor.network.sockets;

import com.appsflyer.AppsFlyerProperties;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.channels.DatagramChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\nJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lio/ktor/network/sockets/SocketOptionsPlatformCapabilities;", "", "<init>", "()V", "Ljava/nio/channels/DatagramChannel;", AppsFlyerProperties.CHANNEL, "", "setReusePort", "(Ljava/nio/channels/DatagramChannel;)V", "Ljava/nio/channels/ServerSocketChannel;", "(Ljava/nio/channels/ServerSocketChannel;)V", "Ljava/nio/channels/SocketChannel;", "(Ljava/nio/channels/SocketChannel;)V", "", "name", "socketOption", "(Ljava/lang/String;)Ljava/lang/Object;", "Ljava/lang/reflect/Method;", "channelSetOption", "Ljava/lang/reflect/Method;", "datagramSetOption", "serverChannelSetOption", "", "Ljava/lang/reflect/Field;", "standardSocketOptions", "Ljava/util/Map;"}, k = 1, mv = {1, 4, 1})
public final class SocketOptionsPlatformCapabilities {
    public static final SocketOptionsPlatformCapabilities INSTANCE = new SocketOptionsPlatformCapabilities();
    private static final Method channelSetOption;
    private static final Method datagramSetOption;
    private static final Method serverChannelSetOption;
    private static final Map<String, Field> standardSocketOptions;

    static {
        Map mapEmptyMap;
        Method method;
        Method method2;
        Field[] fields;
        try {
            Class<?> cls = Class.forName("java.net.StandardSocketOptions");
            if (cls == null || (fields = cls.getFields()) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            } else {
                ArrayList arrayList = new ArrayList();
                for (Field field : fields) {
                    Intrinsics.checkNotNullExpressionValue(field, "");
                    int modifiers = field.getModifiers();
                    if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers) && Modifier.isPublic(modifiers)) {
                        arrayList.add(field);
                    }
                }
                ArrayList arrayList2 = arrayList;
                mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
                for (Object obj : arrayList2) {
                    Field field2 = (Field) obj;
                    Intrinsics.checkNotNullExpressionValue(field2, "");
                    String name = field2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "");
                    mapEmptyMap.put(name, obj);
                }
            }
        } catch (Throwable unused) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        standardSocketOptions = mapEmptyMap;
        Method method3 = null;
        try {
            Class<?> cls2 = Class.forName("java.net.SocketOption");
            Intrinsics.checkNotNull(cls2);
            Class<?> cls3 = Class.forName("java.nio.channels.SocketChannel");
            Intrinsics.checkNotNullExpressionValue(cls3, "");
            Method[] methods = cls3.getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "");
            int length = methods.length;
            for (int i = 0; i < length; i++) {
                method = methods[i];
                Intrinsics.checkNotNullExpressionValue(method, "");
                int modifiers2 = method.getModifiers();
                if (Modifier.isPublic(modifiers2) && !Modifier.isStatic(modifiers2) && Intrinsics.areEqual(method.getName(), "setOption") && method.getParameterTypes().length == 2 && Intrinsics.areEqual(method.getReturnType(), cls3) && Intrinsics.areEqual(method.getParameterTypes()[0], cls2) && Intrinsics.areEqual(method.getParameterTypes()[1], Object.class)) {
                    break;
                }
            }
        } catch (Throwable unused2) {
        }
        method = null;
        channelSetOption = method;
        try {
            Class<?> cls4 = Class.forName("java.net.SocketOption");
            Intrinsics.checkNotNull(cls4);
            Class<?> cls5 = Class.forName("java.nio.channels.ServerSocketChannel");
            Intrinsics.checkNotNullExpressionValue(cls5, "");
            Method[] methods2 = cls5.getMethods();
            Intrinsics.checkNotNullExpressionValue(methods2, "");
            int length2 = methods2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                method2 = methods2[i2];
                Intrinsics.checkNotNullExpressionValue(method2, "");
                int modifiers3 = method2.getModifiers();
                if (Modifier.isPublic(modifiers3) && !Modifier.isStatic(modifiers3) && Intrinsics.areEqual(method2.getName(), "setOption") && method2.getParameterTypes().length == 2 && Intrinsics.areEqual(method2.getReturnType(), cls5) && Intrinsics.areEqual(method2.getParameterTypes()[0], cls4) && Intrinsics.areEqual(method2.getParameterTypes()[1], Object.class)) {
                    break;
                }
            }
        } catch (Throwable unused3) {
        }
        method2 = null;
        serverChannelSetOption = method2;
        try {
            Class<?> cls6 = Class.forName("java.net.SocketOption");
            Intrinsics.checkNotNull(cls6);
            Class<?> cls7 = Class.forName("java.nio.channels.DatagramChannel");
            Intrinsics.checkNotNullExpressionValue(cls7, "");
            Method[] methods3 = cls7.getMethods();
            Intrinsics.checkNotNullExpressionValue(methods3, "");
            int length3 = methods3.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length3) {
                    break;
                }
                Method method4 = methods3[i3];
                Intrinsics.checkNotNullExpressionValue(method4, "");
                int modifiers4 = method4.getModifiers();
                if (Modifier.isPublic(modifiers4) && !Modifier.isStatic(modifiers4) && Intrinsics.areEqual(method4.getName(), "setOption") && method4.getParameterTypes().length == 2 && Intrinsics.areEqual(method4.getReturnType(), cls7) && Intrinsics.areEqual(method4.getParameterTypes()[0], cls6) && Intrinsics.areEqual(method4.getParameterTypes()[1], Object.class)) {
                    method3 = method4;
                    break;
                }
                i3++;
            }
        } catch (Throwable unused4) {
        }
        datagramSetOption = method3;
    }

    private SocketOptionsPlatformCapabilities() {
    }

    public final void setReusePort(SocketChannel channel) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(channel, "");
        Object objSocketOption = socketOption("SO_REUSEPORT");
        Method method = channelSetOption;
        Intrinsics.checkNotNull(method);
        method.invoke(channel, objSocketOption, Boolean.TRUE);
    }

    public final void setReusePort(ServerSocketChannel channel) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(channel, "");
        Object objSocketOption = socketOption("SO_REUSEPORT");
        Method method = serverChannelSetOption;
        Intrinsics.checkNotNull(method);
        method.invoke(channel, objSocketOption, Boolean.TRUE);
    }

    public final void setReusePort(DatagramChannel channel) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(channel, "");
        Object objSocketOption = socketOption("SO_REUSEPORT");
        Method method = datagramSetOption;
        Intrinsics.checkNotNull(method);
        method.invoke(channel, objSocketOption, Boolean.TRUE);
    }

    private final Object socketOption(String name) throws IOException {
        Object obj;
        Field field = standardSocketOptions.get(name);
        if (field != null && (obj = field.get(null)) != null) {
            return obj;
        }
        StringBuilder sb = new StringBuilder("Socket option ");
        sb.append(name);
        sb.append(" is not supported");
        throw new IOException(sb.toString());
    }
}
