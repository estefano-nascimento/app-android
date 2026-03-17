package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Throwables;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import io.grpc.Attributes;
import io.grpc.EquivalentAddressGroup;
import io.grpc.NameResolver;
import io.grpc.ProxiedSocketAddress;
import io.grpc.ProxyDetector;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import io.grpc.internal.SharedResourceHolder;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class DnsNameResolver extends NameResolver {
    static boolean ColorUtils;
    static boolean ColorUtilsCompanion;
    protected static boolean IsEnabledMessage;
    private static final String ToggleMessage;
    private static final String ToggleMessageCompanion;
    private static final String WakelockPlusApiCompanion;
    private static String WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final ResourceResolverFactory WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final long ArtificialStackFrames;
    private final String CoroutineDebuggingKt;
    final ProxyDetector FlutterError;
    private NameResolver.Listener2 ICustomTabsCallback;
    private final SharedResourceHolder.Resource<Executor> ICustomTabsCallbackDefault;
    private boolean ICustomTabsCallbackStub;
    private final NameResolver.ServiceConfigParser ICustomTabsCallbackStubProxy;
    private boolean ICustomTabsServiceDefault;
    private final SynchronizationContext ICustomTabsService_Parcel;
    private final boolean IEngagementSignalsCallback;
    private final Stopwatch IEngagementSignalsCallbackDefault;
    protected boolean WakelockPlusApi;
    private final String WakelockPlusApiCompanioncodec2;
    private Executor _BOUNDARY;
    private final int _CREATION;
    private static final Logger WakelockPlusApiCodec = Logger.getLogger(DnsNameResolver.class.getName());
    private static final Set<String> Messages_gKt = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
    private final Random ICustomTabsService = new Random();
    protected volatile AddressResolver IsEnabledMessageCompanion = JdkAddressResolver.INSTANCE;
    private final AtomicReference<ResourceResolver> ICustomTabsCallback_Parcel = new AtomicReference<>();

    public interface AddressResolver {
        List<InetAddress> FlutterError(String str) throws Exception;
    }

    public interface ResourceResolver {
        List<String> IsEnabledMessageCompanion(String str) throws Exception;
    }

    interface ResourceResolverFactory {
        @Nullable
        ResourceResolver newResourceResolver();

        @Nullable
        Throwable unavailabilityCause();
    }

    static /* synthetic */ EquivalentAddressGroup IsEnabledMessage(DnsNameResolver dnsNameResolver) throws IOException {
        ProxiedSocketAddress proxiedSocketAddressColorUtils = dnsNameResolver.FlutterError.ColorUtils(InetSocketAddress.createUnresolved(dnsNameResolver.CoroutineDebuggingKt, dnsNameResolver._CREATION));
        if (proxiedSocketAddressColorUtils != null) {
            return new EquivalentAddressGroup(proxiedSocketAddressColorUtils);
        }
        return null;
    }

    static /* synthetic */ boolean ToggleMessage(DnsNameResolver dnsNameResolver) {
        dnsNameResolver.ICustomTabsCallbackStub = false;
        return false;
    }

    static {
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        WakelockPlusApiCompanion = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        ToggleMessage = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        ToggleMessageCompanion = property3;
        ColorUtilsCompanion = Boolean.parseBoolean(property);
        ColorUtils = Boolean.parseBoolean(property2);
        IsEnabledMessage = Boolean.parseBoolean(property3);
        WakelockPlusApiCompanionExternalSyntheticLambda1 = ColorUtilsCompanion(DnsNameResolver.class.getClassLoader());
    }

    protected DnsNameResolver(String str, NameResolver.Args args, SharedResourceHolder.Resource<Executor> resource, Stopwatch stopwatch, boolean z) {
        Preconditions.checkNotNull(args, "args");
        this.ICustomTabsCallbackDefault = resource;
        StringBuilder sb = new StringBuilder("//");
        sb.append((String) Preconditions.checkNotNull(str, "name"));
        URI uriCreate = URI.create(sb.toString());
        Preconditions.checkArgument(uriCreate.getHost() != null, "Invalid DNS name: %s", str);
        this.WakelockPlusApiCompanioncodec2 = (String) Preconditions.checkNotNull(uriCreate.getAuthority(), "nameUri (%s) doesn't have an authority", uriCreate);
        this.CoroutineDebuggingKt = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this._CREATION = args.FlutterError;
        } else {
            this._CREATION = uriCreate.getPort();
        }
        this.FlutterError = (ProxyDetector) Preconditions.checkNotNull(args.ColorUtilsCompanion, "proxyDetector");
        this.ArtificialStackFrames = ColorUtilsCompanion(z);
        this.IEngagementSignalsCallbackDefault = (Stopwatch) Preconditions.checkNotNull(stopwatch, "stopwatch");
        this.ICustomTabsService_Parcel = (SynchronizationContext) Preconditions.checkNotNull(args.IsEnabledMessage, "syncContext");
        Executor executor = args.ColorUtils;
        this._BOUNDARY = executor;
        this.IEngagementSignalsCallback = executor == null;
        this.ICustomTabsCallbackStubProxy = (NameResolver.ServiceConfigParser) Preconditions.checkNotNull(args.IsEnabledMessageCompanion, "serviceConfigParser");
    }

    @Override // io.grpc.NameResolver
    public final void IsEnabledMessageCompanion(NameResolver.Listener2 listener2) {
        Preconditions.checkState(this.ICustomTabsCallback == null, "already started");
        if (this.IEngagementSignalsCallback) {
            this._BOUNDARY = (Executor) SharedResourceHolder.IsEnabledMessageCompanion(this.ICustomTabsCallbackDefault);
        }
        this.ICustomTabsCallback = (NameResolver.Listener2) Preconditions.checkNotNull(listener2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        WakelockPlusApiCompanion();
    }

    @Override // io.grpc.NameResolver
    public final void FlutterError() {
        Preconditions.checkState(this.ICustomTabsCallback != null, "not started");
        WakelockPlusApiCompanion();
    }

    private List<EquivalentAddressGroup> ToggleMessageCompanion() {
        Exception e = null;
        try {
            try {
                List<InetAddress> listFlutterError = this.IsEnabledMessageCompanion.FlutterError(this.CoroutineDebuggingKt);
                ArrayList arrayList = new ArrayList(listFlutterError.size());
                Iterator<InetAddress> it = listFlutterError.iterator();
                while (it.hasNext()) {
                    arrayList.add(new EquivalentAddressGroup(new InetSocketAddress(it.next(), this._CREATION)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e2) {
                e = e2;
                Throwables.throwIfUnchecked(e);
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            if (e != null) {
                WakelockPlusApiCodec.log(Level.FINE, "Address resolution failure", (Throwable) e);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private io.grpc.NameResolver.ConfigOrError Messages_gKt() {
        /*
            r9 = this;
            java.util.List r0 = java.util.Collections.emptyList()
            boolean r1 = io.grpc.internal.DnsNameResolver.ColorUtilsCompanion
            boolean r2 = io.grpc.internal.DnsNameResolver.ColorUtils
            java.lang.String r3 = r9.CoroutineDebuggingKt
            r4 = 0
            r5 = 0
            r6 = 1
            if (r1 != 0) goto L10
            goto L44
        L10:
            java.lang.String r1 = "localhost"
            boolean r1 = r1.equalsIgnoreCase(r3)
            if (r1 == 0) goto L19
            goto L42
        L19:
            java.lang.String r1 = ":"
            boolean r1 = r3.contains(r1)
            if (r1 == 0) goto L22
            goto L44
        L22:
            r1 = r5
            r2 = r6
        L24:
            int r7 = r3.length()
            if (r1 >= r7) goto L41
            char r7 = r3.charAt(r1)
            r8 = 46
            if (r7 == r8) goto L3e
            r8 = 48
            if (r7 < r8) goto L3c
            r8 = 57
            if (r7 > r8) goto L3c
            r7 = r6
            goto L3d
        L3c:
            r7 = r5
        L3d:
            r2 = r2 & r7
        L3e:
            int r1 = r1 + 1
            goto L24
        L41:
            r2 = r2 ^ r6
        L42:
            if (r2 != 0) goto L46
        L44:
            r1 = r4
            goto L58
        L46:
            java.util.concurrent.atomic.AtomicReference<io.grpc.internal.DnsNameResolver$ResourceResolver> r1 = r9.ICustomTabsCallback_Parcel
            java.lang.Object r1 = r1.get()
            io.grpc.internal.DnsNameResolver$ResourceResolver r1 = (io.grpc.internal.DnsNameResolver.ResourceResolver) r1
            if (r1 != 0) goto L58
            io.grpc.internal.DnsNameResolver$ResourceResolverFactory r2 = io.grpc.internal.DnsNameResolver.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r2 == 0) goto L58
            io.grpc.internal.DnsNameResolver$ResourceResolver r1 = r2.newResourceResolver()
        L58:
            if (r1 == 0) goto L79
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6f
            java.lang.String r3 = "_grpc_config."
            r2.<init>(r3)     // Catch: java.lang.Exception -> L6f
            java.lang.String r3 = r9.CoroutineDebuggingKt     // Catch: java.lang.Exception -> L6f
            r2.append(r3)     // Catch: java.lang.Exception -> L6f
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L6f
            java.util.List r0 = r1.IsEnabledMessageCompanion(r2)     // Catch: java.lang.Exception -> L6f
            goto L79
        L6f:
            r1 = move-exception
            java.util.logging.Logger r2 = io.grpc.internal.DnsNameResolver.WakelockPlusApiCodec
            java.util.logging.Level r3 = java.util.logging.Level.FINE
            java.lang.String r7 = "ServiceConfig resolution failure"
            r2.log(r3, r7, r1)
        L79:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto La1
            java.util.Random r1 = r9.ICustomTabsService
            java.lang.String r2 = ToggleMessage()
            io.grpc.NameResolver$ConfigOrError r0 = IsEnabledMessage(r0, r1, r2)
            if (r0 == 0) goto Lb0
            io.grpc.Status r1 = r0.ColorUtils
            if (r1 == 0) goto L96
            io.grpc.Status r0 = r0.ColorUtils
            io.grpc.NameResolver$ConfigOrError r0 = io.grpc.NameResolver.ConfigOrError.IsEnabledMessageCompanion(r0)
            return r0
        L96:
            java.lang.Object r0 = r0.IsEnabledMessage
            java.util.Map r0 = (java.util.Map) r0
            io.grpc.NameResolver$ServiceConfigParser r1 = r9.ICustomTabsCallbackStubProxy
            io.grpc.NameResolver$ConfigOrError r0 = r1.IsEnabledMessageCompanion(r0)
            return r0
        La1:
            java.util.logging.Logger r0 = io.grpc.internal.DnsNameResolver.WakelockPlusApiCodec
            java.util.logging.Level r1 = java.util.logging.Level.FINE
            java.lang.String r2 = r9.CoroutineDebuggingKt
            java.lang.Object[] r3 = new java.lang.Object[r6]
            r3[r5] = r2
            java.lang.String r2 = "No TXT records found for {0}"
            r0.log(r1, r2, r3)
        Lb0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.DnsNameResolver.Messages_gKt():io.grpc.NameResolver$ConfigOrError");
    }

    protected final InternalResolutionResult ColorUtils() {
        InternalResolutionResult internalResolutionResult = new InternalResolutionResult((byte) 0);
        try {
            internalResolutionResult.IsEnabledMessage = ToggleMessageCompanion();
            if (IsEnabledMessage) {
                internalResolutionResult.ColorUtilsCompanion = Messages_gKt();
            }
            return internalResolutionResult;
        } catch (Exception e) {
            Status status = Status.CoroutineDebuggingKt;
            StringBuilder sb = new StringBuilder("Unable to resolve host ");
            sb.append(this.CoroutineDebuggingKt);
            String string = sb.toString();
            if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
                status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
            }
            if (!Objects.equal(status.ICustomTabsCallback, e)) {
                status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, e);
            }
            internalResolutionResult.IsEnabledMessageCompanion = status;
            return internalResolutionResult;
        }
    }

    final class Resolve implements Runnable {
        private final NameResolver.Listener2 IsEnabledMessage;

        Resolve(NameResolver.Listener2 listener2) {
            this.IsEnabledMessage = (NameResolver.Listener2) Preconditions.checkNotNull(listener2, "savedListener");
        }

        @Override // java.lang.Runnable
        public final void run() {
            SynchronizationContext synchronizationContext;
            Runnable runnable;
            if (DnsNameResolver.WakelockPlusApiCodec.isLoggable(Level.FINER)) {
                Logger logger = DnsNameResolver.WakelockPlusApiCodec;
                StringBuilder sb = new StringBuilder("Attempting DNS resolution of ");
                sb.append(DnsNameResolver.this.CoroutineDebuggingKt);
                logger.finer(sb.toString());
            }
            InternalResolutionResult internalResolutionResultColorUtils = null;
            try {
                try {
                    EquivalentAddressGroup equivalentAddressGroupIsEnabledMessage = DnsNameResolver.IsEnabledMessage(DnsNameResolver.this);
                    NameResolver.ResolutionResult.Builder builderIsEnabledMessageCompanion = NameResolver.ResolutionResult.IsEnabledMessageCompanion();
                    if (equivalentAddressGroupIsEnabledMessage != null) {
                        if (DnsNameResolver.WakelockPlusApiCodec.isLoggable(Level.FINER)) {
                            Logger logger2 = DnsNameResolver.WakelockPlusApiCodec;
                            StringBuilder sb2 = new StringBuilder("Using proxy address ");
                            sb2.append(equivalentAddressGroupIsEnabledMessage);
                            logger2.finer(sb2.toString());
                        }
                        builderIsEnabledMessageCompanion.ColorUtilsCompanion = Collections.singletonList(equivalentAddressGroupIsEnabledMessage);
                    } else {
                        internalResolutionResultColorUtils = DnsNameResolver.this.ColorUtils();
                        if (internalResolutionResultColorUtils.IsEnabledMessageCompanion != null) {
                            this.IsEnabledMessage.IsEnabledMessage(internalResolutionResultColorUtils.IsEnabledMessageCompanion);
                            z = internalResolutionResultColorUtils.IsEnabledMessageCompanion == null;
                            DnsNameResolver.this.ICustomTabsService_Parcel.execute(new Runnable() { // from class: io.grpc.internal.DnsNameResolver.Resolve.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (z) {
                                        DnsNameResolver.this.WakelockPlusApi = true;
                                        if (DnsNameResolver.this.ArtificialStackFrames > 0) {
                                            DnsNameResolver.this.IEngagementSignalsCallbackDefault.reset().start();
                                        }
                                    }
                                    DnsNameResolver.ToggleMessage(DnsNameResolver.this);
                                }
                            });
                            return;
                        } else {
                            if (internalResolutionResultColorUtils.IsEnabledMessage != null) {
                                builderIsEnabledMessageCompanion.ColorUtilsCompanion = internalResolutionResultColorUtils.IsEnabledMessage;
                            }
                            if (internalResolutionResultColorUtils.ColorUtilsCompanion != null) {
                                builderIsEnabledMessageCompanion.IsEnabledMessageCompanion = internalResolutionResultColorUtils.ColorUtilsCompanion;
                            }
                            if (internalResolutionResultColorUtils.FlutterError != null) {
                                builderIsEnabledMessageCompanion.IsEnabledMessage = internalResolutionResultColorUtils.FlutterError;
                            }
                        }
                    }
                    this.IsEnabledMessage.FlutterError(new NameResolver.ResolutionResult(builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessage, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion));
                    if (internalResolutionResultColorUtils != null && internalResolutionResultColorUtils.IsEnabledMessageCompanion == null) {
                        z = true;
                    }
                    synchronizationContext = DnsNameResolver.this.ICustomTabsService_Parcel;
                    runnable = new Runnable() { // from class: io.grpc.internal.DnsNameResolver.Resolve.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (z) {
                                DnsNameResolver.this.WakelockPlusApi = true;
                                if (DnsNameResolver.this.ArtificialStackFrames > 0) {
                                    DnsNameResolver.this.IEngagementSignalsCallbackDefault.reset().start();
                                }
                            }
                            DnsNameResolver.ToggleMessage(DnsNameResolver.this);
                        }
                    };
                } catch (IOException e) {
                    NameResolver.Listener2 listener2 = this.IsEnabledMessage;
                    Status status = Status.CoroutineDebuggingKt;
                    StringBuilder sb3 = new StringBuilder("Unable to resolve host ");
                    sb3.append(DnsNameResolver.this.CoroutineDebuggingKt);
                    String string = sb3.toString();
                    if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
                        status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
                    }
                    if (!Objects.equal(status.ICustomTabsCallback, e)) {
                        status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, e);
                    }
                    listener2.IsEnabledMessage(status);
                    if (0 != 0 && null.IsEnabledMessageCompanion == null) {
                        z = true;
                    }
                    synchronizationContext = DnsNameResolver.this.ICustomTabsService_Parcel;
                    runnable = new Runnable() { // from class: io.grpc.internal.DnsNameResolver.Resolve.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (z) {
                                DnsNameResolver.this.WakelockPlusApi = true;
                                if (DnsNameResolver.this.ArtificialStackFrames > 0) {
                                    DnsNameResolver.this.IEngagementSignalsCallbackDefault.reset().start();
                                }
                            }
                            DnsNameResolver.ToggleMessage(DnsNameResolver.this);
                        }
                    };
                }
                synchronizationContext.execute(runnable);
            } catch (Throwable th) {
                if (0 != 0 && null.IsEnabledMessageCompanion == null) {
                    z = true;
                }
                DnsNameResolver.this.ICustomTabsService_Parcel.execute(new Runnable() { // from class: io.grpc.internal.DnsNameResolver.Resolve.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (z) {
                            DnsNameResolver.this.WakelockPlusApi = true;
                            if (DnsNameResolver.this.ArtificialStackFrames > 0) {
                                DnsNameResolver.this.IEngagementSignalsCallbackDefault.reset().start();
                            }
                        }
                        DnsNameResolver.ToggleMessage(DnsNameResolver.this);
                    }
                });
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[LOOP:1: B:19:0x0067->B:104:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8 A[Catch: RuntimeException -> 0x0122, TryCatch #0 {RuntimeException -> 0x0122, blocks: (B:22:0x0073, B:23:0x007b, B:25:0x0081, B:26:0x0097, B:28:0x009f, B:30:0x00a5, B:31:0x00a9, B:33:0x00af, B:37:0x00c0, B:39:0x00c8, B:44:0x00d5, B:47:0x00e1, B:49:0x00e9, B:51:0x00ef, B:52:0x00f3, B:54:0x00f9, B:56:0x0105, B:61:0x010f, B:62:0x0121), top: B:88:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1 A[Catch: RuntimeException -> 0x0122, TryCatch #0 {RuntimeException -> 0x0122, blocks: (B:22:0x0073, B:23:0x007b, B:25:0x0081, B:26:0x0097, B:28:0x009f, B:30:0x00a5, B:31:0x00a9, B:33:0x00af, B:37:0x00c0, B:39:0x00c8, B:44:0x00d5, B:47:0x00e1, B:49:0x00e9, B:51:0x00ef, B:52:0x00f3, B:54:0x00f9, B:56:0x0105, B:61:0x010f, B:62:0x0121), top: B:88:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017a  */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static io.grpc.NameResolver.ConfigOrError IsEnabledMessage(java.util.List<java.lang.String> r10, java.util.Random r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.DnsNameResolver.IsEnabledMessage(java.util.List, java.util.Random, java.lang.String):io.grpc.NameResolver$ConfigOrError");
    }

    private void WakelockPlusApiCompanion() {
        if (this.ICustomTabsCallbackStub || this.ICustomTabsServiceDefault) {
            return;
        }
        if (this.WakelockPlusApi) {
            long j = this.ArtificialStackFrames;
            if (j != 0 && (j <= 0 || this.IEngagementSignalsCallbackDefault.elapsed(TimeUnit.NANOSECONDS) <= this.ArtificialStackFrames)) {
                return;
            }
        }
        this.ICustomTabsCallbackStub = true;
        this._BOUNDARY.execute(new Resolve(this.ICustomTabsCallback));
    }

    @Override // io.grpc.NameResolver
    public final void IsEnabledMessage() {
        if (this.ICustomTabsServiceDefault) {
            return;
        }
        this.ICustomTabsServiceDefault = true;
        Executor executor = this._BOUNDARY;
        if (executor == null || !this.IEngagementSignalsCallback) {
            return;
        }
        this._BOUNDARY = (Executor) SharedResourceHolder.ColorUtils(this.ICustomTabsCallbackDefault, executor);
    }

    private static long ColorUtilsCompanion(boolean z) {
        if (z) {
            return 0L;
        }
        String property = System.getProperty("networkaddress.cache.ttl");
        long j = 30;
        if (property != null) {
            try {
                j = Long.parseLong(property);
            } catch (NumberFormatException unused) {
                WakelockPlusApiCodec.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
            }
        }
        return j > 0 ? TimeUnit.SECONDS.toNanos(j) : j;
    }

    protected static final class InternalResolutionResult {
        private NameResolver.ConfigOrError ColorUtilsCompanion;
        public Attributes FlutterError;
        private List<EquivalentAddressGroup> IsEnabledMessage;
        private Status IsEnabledMessageCompanion;

        /* synthetic */ InternalResolutionResult(byte b) {
            this();
        }

        private InternalResolutionResult() {
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class SrvRecord {
        public final String ColorUtilsCompanion;
        public final int IsEnabledMessageCompanion;

        public final int hashCode() {
            return Objects.hashCode(this.ColorUtilsCompanion, Integer.valueOf(this.IsEnabledMessageCompanion));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            SrvRecord srvRecord = (SrvRecord) obj;
            return this.IsEnabledMessageCompanion == srvRecord.IsEnabledMessageCompanion && this.ColorUtilsCompanion.equals(srvRecord.ColorUtilsCompanion);
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, this.ColorUtilsCompanion).add(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, this.IsEnabledMessageCompanion).toString();
        }
    }

    enum JdkAddressResolver implements AddressResolver {
        INSTANCE;

        @Override // io.grpc.internal.DnsNameResolver.AddressResolver
        public final List<InetAddress> FlutterError(String str) throws UnknownHostException {
            return Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
        }
    }

    @Nullable
    private static ResourceResolverFactory ColorUtilsCompanion(ClassLoader classLoader) {
        try {
            try {
                try {
                    ResourceResolverFactory resourceResolverFactory = (ResourceResolverFactory) Class.forName("io.grpc.internal.JndiResourceResolverFactory", true, classLoader).asSubclass(ResourceResolverFactory.class).getConstructor(new Class[0]).newInstance(new Object[0]);
                    if (resourceResolverFactory.unavailabilityCause() == null) {
                        return resourceResolverFactory;
                    }
                    WakelockPlusApiCodec.log(Level.FINE, "JndiResourceResolverFactory not available, skipping.", resourceResolverFactory.unavailabilityCause());
                    return null;
                } catch (Exception e) {
                    WakelockPlusApiCodec.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e);
                    return null;
                }
            } catch (Exception e2) {
                WakelockPlusApiCodec.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e2);
                return null;
            }
        } catch (ClassCastException e3) {
            WakelockPlusApiCodec.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e3);
            return null;
        } catch (ClassNotFoundException e4) {
            WakelockPlusApiCodec.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e4);
            return null;
        }
    }

    private static String ToggleMessage() {
        if (WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
            try {
                WakelockPlusApiCompanionExternalSyntheticLambda0 = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e) {
                throw new RuntimeException(e);
            }
        }
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // io.grpc.NameResolver
    public final String ColorUtilsCompanion() {
        return this.WakelockPlusApiCompanioncodec2;
    }
}
