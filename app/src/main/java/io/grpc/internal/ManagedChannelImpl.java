package io.grpc.internal;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Supplier;
import com.google.common.primitives.SignedBytes;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ChannelCredentials;
import io.grpc.ChannelLogger;
import io.grpc.ClientCall;
import io.grpc.ClientInterceptor;
import io.grpc.ClientInterceptors;
import io.grpc.ClientStreamTracer;
import io.grpc.CompressorRegistry;
import io.grpc.ConnectivityState;
import io.grpc.ConnectivityStateInfo;
import io.grpc.Context;
import io.grpc.DecompressorRegistry;
import io.grpc.EquivalentAddressGroup;
import io.grpc.ForwardingChannelBuilder;
import io.grpc.ForwardingClientCall;
import io.grpc.InternalChannelz;
import io.grpc.InternalConfigSelector;
import io.grpc.InternalInstrumented;
import io.grpc.InternalLogId;
import io.grpc.LoadBalancer;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.NameResolver;
import io.grpc.NameResolverRegistry;
import io.grpc.ProxyDetector;
import io.grpc.Status;
import io.grpc.SynchronizationContext;
import io.grpc.internal.AutoConfiguredLoadBalancerFactory;
import io.grpc.internal.AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer;
import io.grpc.internal.BackoffPolicy;
import io.grpc.internal.CallTracer;
import io.grpc.internal.ClientCallImpl;
import io.grpc.internal.ConnectivityStateManager;
import io.grpc.internal.InternalSubchannel;
import io.grpc.internal.InternalSubchannel.AnonymousClass2;
import io.grpc.internal.InternalSubchannel.AnonymousClass5;
import io.grpc.internal.ManagedChannelImplBuilder;
import io.grpc.internal.ManagedChannelServiceConfig;
import io.grpc.internal.ManagedClientTransport;
import io.grpc.internal.OobChannel;
import io.grpc.internal.RetriableStream;
import java.lang.Thread;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public final class ManagedChannelImpl extends ManagedChannel implements InternalInstrumented<InternalChannelz.ChannelStats> {
    static final Status ColorUtilsCompanion;
    static final Status FlutterError;
    private static final InternalConfigSelector ICustomTabsCallback;
    static final Status IsEnabledMessageCompanion;
    private static final ManagedChannelServiceConfig WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final ClientCall<Object, Object> _CREATION;
    final SynchronizationContext ArtificialStackFrames;
    private final RestrictedScheduledExecutor AudioAttributesCompatParcelizer;
    private final long AudioAttributesImplApi21Parcelizer;
    private final boolean AudioAttributesImplApi26Parcelizer;
    private final AtomicBoolean AudioAttributesImplBaseParcelizer;

    @Nullable
    private final String CoroutineDebuggingKt;
    private final BackoffPolicy.Provider ICustomTabsCallbackDefault;
    private final ObjectPool<? extends Executor> ICustomTabsCallbackStub;
    private final CallTracer.Factory ICustomTabsCallbackStubProxy;
    private final long ICustomTabsCallback_Parcel;
    private final CallTracer ICustomTabsService;
    private final RetriableStream.ChannelBufferMeter ICustomTabsServiceDefault;
    private final ChannelTracer ICustomTabsServiceStub;

    @Nullable
    private final ManagedChannelServiceConfig ICustomTabsServiceStubProxy;
    private final InternalChannelz ICustomTabsService_Parcel;
    private final DecompressorRegistry IEngagementSignalsCallback;
    private final CompressorRegistry IEngagementSignalsCallbackDefault;
    private final long IEngagementSignalsCallbackStub;
    private final ObjectPool<? extends Executor> IEngagementSignalsCallbackStubProxy;
    private boolean IEngagementSignalsCallback_Parcel;
    private final NameResolverRegistry INotificationSideChannel;
    private boolean INotificationSideChannelDefault;
    private final ClientTransportFactory INotificationSideChannelStub;

    @Nullable
    private final ChannelCredentials INotificationSideChannelStubProxy;

    @Nullable
    private Collection<RealChannel.PendingCall<?, ?>> INotificationSideChannel_Parcel;
    private final ManagedClientTransport.Listener IPostMessageService;
    private final Executor IPostMessageServiceDefault;
    private ManagedChannelServiceConfig IPostMessageServiceStub;
    private final AutoConfiguredLoadBalancerFactory IPostMessageServiceStubProxy;

    @Nullable
    private LbHelperImpl IPostMessageService_Parcel;
    private final Rescheduler ITrustedWebActivityCallback;
    private ResolutionState ITrustedWebActivityCallbackDefault;
    private final InternalLogId ITrustedWebActivityCallbackStub;
    private final int ITrustedWebActivityCallbackStubProxy;
    private final boolean ITrustedWebActivityCallback_Parcel;
    private NameResolver ITrustedWebActivityService;
    private final NameResolver.Args ITrustedWebActivityServiceDefault;
    private final ExecutorHolder ITrustedWebActivityServiceStub;
    private final NameResolver.Factory ITrustedWebActivityServiceStubProxy;

    @Nullable
    private BackoffPolicy ITrustedWebActivityService_Parcel;

    @Nullable
    private SynchronizationContext.ScheduledHandle IconCompatParcelizer;
    private boolean MediaBrowserCompat;
    private final Set<InternalSubchannel> MediaBrowserCompatApi21Impl;
    private final Supplier<Stopwatch> MediaBrowserCompatCallbackHandler;
    private boolean MediaBrowserCompatConnectionCallback;
    private final CountDownLatch MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
    private final TimeProvider MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
    private volatile boolean MediaBrowserCompatCustomActionCallback;
    private final String MediaBrowserCompatCustomActionResultReceiver;
    private boolean MediaBrowserCompatItemCallback;
    private final ClientTransportFactory MediaBrowserCompatItemCallbackItemCallbackApi23;

    @Nullable
    private final String MediaBrowserCompatMediaBrowserImpl;
    private final ClientCallImpl.ClientStreamProvider MediaBrowserCompatMediaBrowserImplApi21;
    private final UncommittedRetriableStreamsRegistry MediaBrowserCompatMediaBrowserImplApi211;
    final InUseStateAggregator<Object> Messages_gKt;
    private final ClientTransportFactory RemoteActionCompatParcelizer;
    final Channel ToggleMessage;
    final ChannelLogger ToggleMessageCompanion;
    final DelayedClientTransport WakelockPlusApi;

    @Nullable
    volatile LoadBalancer.SubchannelPicker WakelockPlusApiCodec;
    final ConnectivityStateManager WakelockPlusApiCompanion;
    final RealChannel WakelockPlusApiCompanionExternalSyntheticLambda0;
    boolean WakelockPlusApiCompanioncodec2;
    private final ExecutorHolder _BOUNDARY;
    private final Set<OobChannel> read;
    private final Object write;
    static final Logger IsEnabledMessage = Logger.getLogger(ManagedChannelImpl.class.getName());
    static final Pattern ColorUtils = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    enum ResolutionState {
        NO_RESOLUTION,
        SUCCESS,
        ERROR
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public class RealChannel extends Channel {
        private final Channel ColorUtils;
        private final String FlutterError;
        final AtomicReference<InternalConfigSelector> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: io.grpc.internal.ManagedChannelImpl$RealChannel$1, reason: invalid class name */
        public class AnonymousClass1 extends Channel {
            private static short[] WakelockPlusApi;
            private static final byte[] $$c = {51, 59, 75, -124};
            private static final int $$d = 65;
            private static int $10 = 0;
            private static int $11 = 1;
            private static final byte[] $$a = {44, ByteSourceJsonBootstrapper.UTF8_BOM_1, -39, -107, -18, -9, -2, Ascii.DC2, -10};
            private static final int $$b = 58;
            private static int ToggleMessage = 0;
            private static int ToggleMessageCompanion = 1;
            private static char[] IsEnabledMessageCompanion = {13148, 59003, 39284, 19688, 26535, 6526, 52246, 59343, 39583, 19542, 26383, 13148, 58997, 39220, 19683, 26542, 6521, 17448, 37135, 60928, 15236, 4288, 28183, 47970, 37049, 60905, 15140, 4144, 27977, 47747, 38854, 60675, 14938, 6043, 27875, 47674, 38753, 60576, 14845, 5844, 13148, 59003, 39284, 19684, 26531, 6510, 52231, 59359, 39577, 19525, 26376, 6716, 52723, 13135, 58982, 39210, 19689, 26536, 6507, 63032, 8971, 23645, 35201, 41681, 56332, 2404, 22041, 33568, 64616, 10659, 755, 31790, 43348, 33421, 65500, 24305, 35782, 62592, 8533, 2588, 29907, 59679, 15420, 17255, 38570, 48632, 50023, 13122, 59003, 39229, 19700, 26535, 6507, 52246, 59286, 39564, 19527, 59342, 13046, 19877, 39027, 45860, 52733, 6284, 13123, 15085, 61397, 36998, 17749, 28182, 4304, 50605, 61031, 37672, 17908, 28333, 4992, 50257, 59651, 48282, 27063, 5873, 49961, 59509, 38564, 17344, 13149, 58981, 39222, 19689, 26546, 6505, 52289, 13149, 58983, 13149, 58976, 39227, 19698, 26546, 6483, 52229, 59345, 39562, 19532, 26421, 6716, 52729, 57535, 39529, 19753, 24809, 7057, 52564, 57364, 854, 54891, 43299, 31978, 22446, 10594, 13149, 58977, 40623, 19335, 13510, 57627, 51776, 46231, 25082, 18991, 14206, 57851, 51947, 47062, 24581, 19802, 14213, 57545, 42357, 28745, 3860, 56012, 61836, 36691, 23100, 29155, 3257, 52366, 6578, 26351, 45879, 39031, 59048, 13255, 6168, 25922, 46022, 60553, 14773, 18152, 37680, 47216, 50861, 5070, 14366, 17753, 37778, 47247, 17757, 36923, 61311, 15023, 4533, 28470, 47709, 37323, 60625, 14877, 4442, 27749, 48036, 38645, 60454, 15163, 5815, 28102, 47872, 38483, 60808, 14547, 6123, 13057, 58992, 39231, 19702, 49546, 5356, 27560, 48760, 38201, 60386, 16020, 5404, 26647, 48838, 38287, 27495, 48641, 49477, 5269, 16340, 16655, 38009, 49137, 49888, 5152, 16229, 16984, 13150, 58993, 39208, 19699, 26543, 6527, 52230, 59286, 39565, 19549, 26393, 6782, 52708, 57523, 39533, 19772, 24785, 7061, 52569, 57347, 39875, 20127, 24993, 13057, 58983, 39203, 19699, 26546, 6505, 52255, 59287, 39580, 19533, 26372, 6783, 52720, 57533, 39531, 19748, 24829, 7061, 52572, 57349, 39817, 13057, 58983, 39203, 19699, 26546, 6505, 52255, 59287, 39563, 19543, 26392, 6783, 52705, 57529, 39471, 19750, 24811, 7057, 52574, 57421, 39892, 20099, 25021, 7020, 52849, 13057, 58983, 39203, 19699, 26546, 6505, 52255, 59287, 39558, 19526, 26371, 6718, 52665, 8902, 63398, 35054, 23861, 30254, 2217, 56796, 62993, 35606, 13057, 58983, 39215, 19631, 26532, 6501, 52252, 59287, 467, 54402, 43985, 32287, 21821, 11137, 13057, 59001, 39221, 19701, 26536, 6520, 52225};
            private static long ColorUtilsCompanion = -4816315565260216812L;
            private static int ColorUtils = -915123551;
            private static int FlutterError = 486320597;
            private static int WakelockPlusApiCompanion = 867974413;
            private static byte[] Messages_gKt = {77, -78, ByteSourceJsonBootstrapper.UTF8_BOM_2, -70, SignedBytes.MAX_POWER_OF_TWO, 69, -80, -75, 75, 69, -71, -87, -70, 67, 73, ByteSourceJsonBootstrapper.UTF8_BOM_3, -75, 76, -121, 121, -80, 73, -71, 66, -66, -3, 2, -87, 86, -87, 77, 69, -70, -6, 7, 69, 73, -4, 113, 65, -78, -71, 66, -72, 74, -85, 69, -71, -113, 113, 65, 71, -72, -123, 3, -77, 67, -67, -126, 116, 87, -73, -114, 66, -84, 66, -76, 69, 70, ByteSourceJsonBootstrapper.UTF8_BOM_2, 73, -4, 127, 74, -85, 69, -71, -113, 1, -77, 67, -67, -71, 67, -67, -66, -74, -70, -87, 85, -71, -3, 2, -71, -78, 78, -71, -75, 77, -79, SignedBytes.MAX_POWER_OF_TWO, ByteSourceJsonBootstrapper.UTF8_BOM_2, 72, -87, 70, 65, -72, 69, -76, 69, 79, 69, -70, -73, 76, 78, -80, ByteSourceJsonBootstrapper.UTF8_BOM_3, 77, -79, SignedBytes.MAX_POWER_OF_TWO, -67, -78, 67, 78, -67, 74, -79, 65, -79, SignedBytes.MAX_POWER_OF_TWO, -67, -78, SignedBytes.MAX_POWER_OF_TWO, -70, 75, -85, 67, 78, -67, 74, -79, 65, ByteSourceJsonBootstrapper.UTF8_BOM_3, 69, -75, 77, 76, -66, -84, 67, 78, -67, 74, -79, 65, 121, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, -117, 122, -80, 73, -71, 66, -66, -4, 70, -71, -85, 85, -71, -4, 113, 66, ByteSourceJsonBootstrapper.UTF8_BOM_3, 74, -4, 116, 76, 69, -70, -7, -80, 73, -71, 66, -66, -4, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, 87, -4, 122, -80, 73, -71, 66, -66, -4, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, -117, 5, ByteSourceJsonBootstrapper.UTF8_BOM_2, -77, 78, -79, 87, -1, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, 87, -4, 87, -73, -114, -71, PSSSigner.TRAILER_IMPLICIT, ByteSourceJsonBootstrapper.UTF8_BOM_3, -126, 114, SignedBytes.MAX_POWER_OF_TWO, ByteSourceJsonBootstrapper.UTF8_BOM_2, 76, -85, -116, 7, 69, 77, -70, 71, -79, 70, SignedBytes.MAX_POWER_OF_TWO, -71, -75, 80, -82, 71, -70, -80, PSSSigner.TRAILER_IMPLICIT, 69, -67, 82, -70, -3, 115, 85, ByteSourceJsonBootstrapper.UTF8_BOM_2, -3, 2, -77, 67, -67, 65, -67, 67, -72, 65, ByteSourceJsonBootstrapper.UTF8_BOM_2, 123, -77, 70, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -123, 118, 85, -85, 69, -115, 121, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, -117, 123, -77, 70, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -123, 118, 85, -85, 69, -115, 121, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, 82, -15, 123, -77, 70, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -123, 118, 85, -85, 69, -115, 121, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, 87, -4, 3, 68, -85, -113, 71, 121, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, -117, 122, -80, 73, -71, 66, -66, -4, 121, -67, ByteSourceJsonBootstrapper.UTF8_BOM_3, 82, -15, 115, 73, -4, 122, -80, 73, -71, 66, -66, -4, 71, -66, 65, -66, -70, -122, 113, 66, ByteSourceJsonBootstrapper.UTF8_BOM_3, 74, -4, 116, 76, 69, -70, -7, 116, 76, 69, -70, -7, -82, 66, 69, 69, 71, -7, Ascii.SI, ByteSourceJsonBootstrapper.UTF8_BOM_2, ByteSourceJsonBootstrapper.UTF8_BOM_3, -67, 69, ByteSourceJsonBootstrapper.UTF8_BOM_3, 74, -4, 4, -75, -113, 4, 66, -66, -4, SignedBytes.MAX_POWER_OF_TWO, -78, -70, 86, 71, -13, 1, -87, -71, -115, ByteSourceJsonBootstrapper.UTF8_BOM_2, 68, 75, -78, -84, -98, 127, 65, -75, 77, -122, 117, 83, -83, 79, -70, -87, 85, -71, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72};

            /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$e(int r6, int r7, byte r8) {
                /*
                    int r8 = r8 + 4
                    int r7 = r7 + 98
                    int r6 = r6 * 2
                    int r6 = r6 + 1
                    byte[] r0 = io.grpc.internal.ManagedChannelImpl.RealChannel.AnonymousClass1.$$c
                    byte[] r1 = new byte[r6]
                    r2 = 0
                    if (r0 != 0) goto L12
                    r3 = r6
                    r5 = r2
                    goto L24
                L12:
                    r3 = r2
                L13:
                    byte r4 = (byte) r7
                    int r5 = r3 + 1
                    r1[r3] = r4
                    int r8 = r8 + 1
                    if (r5 != r6) goto L22
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    return r6
                L22:
                    r3 = r0[r8]
                L24:
                    int r3 = -r3
                    int r7 = r7 + r3
                    r3 = r5
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.ManagedChannelImpl.RealChannel.AnonymousClass1.$$e(int, int, byte):java.lang.String");
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void b(short r7, byte r8, byte r9, java.lang.Object[] r10) {
                /*
                    int r7 = r7 + 1
                    int r8 = r8 + 4
                    int r9 = r9 * 32
                    int r9 = r9 + 82
                    byte[] r0 = io.grpc.internal.ManagedChannelImpl.RealChannel.AnonymousClass1.$$a
                    byte[] r1 = new byte[r7]
                    r2 = 0
                    if (r0 != 0) goto L13
                    r3 = r7
                    r9 = r8
                    r4 = r2
                    goto L2a
                L13:
                    r3 = r2
                    r6 = r9
                    r9 = r8
                    r8 = r6
                L17:
                    int r4 = r3 + 1
                    int r9 = r9 + 1
                    byte r5 = (byte) r8
                    r1[r3] = r5
                    if (r4 != r7) goto L28
                    java.lang.String r7 = new java.lang.String
                    r7.<init>(r1, r2)
                    r10[r2] = r7
                    return
                L28:
                    r3 = r0[r9]
                L2a:
                    int r8 = r8 + r3
                    int r8 = r8 + 5
                    r3 = r4
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.ManagedChannelImpl.RealChannel.AnonymousClass1.b(short, byte, byte, java.lang.Object[]):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:68:0x02db  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x02dc  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void c(int r26, int r27, char r28, java.lang.Object[] r29) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 741
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.ManagedChannelImpl.RealChannel.AnonymousClass1.c(int, int, char, java.lang.Object[]):void");
            }

            private static void a(int i, int i2, byte b, int i3, short s, Object[] objArr) throws Throwable {
                long j;
                int length;
                byte[] bArr;
                int i4 = 2 % 2;
                WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
                StringBuilder sb = new StringBuilder();
                try {
                    Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(FlutterError)};
                    int i5 = 0;
                    Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
                    if (objColorUtils == null) {
                        byte b2 = (byte) 0;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (35024 - View.MeasureSpec.getMode(0)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 944, 36 - ((byte) KeyEvent.getModifierMetaStateMask()), 132430113, false, $$e(b2, (byte) (b2 | Ascii.DC2), (byte) (-1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    int i6 = iIntValue == -1 ? 1 : 0;
                    long j2 = 0;
                    if (i6 == 0) {
                        j = -5252869659652478536L;
                    } else {
                        byte[] bArr2 = Messages_gKt;
                        if (bArr2 != null) {
                            int i7 = $11 + 63;
                            $10 = i7 % 128;
                            int i8 = i7 % 2;
                            int length2 = bArr2.length;
                            byte[] bArr3 = new byte[length2];
                            int i9 = 0;
                            while (i9 < length2) {
                                try {
                                    Object[] objArr3 = new Object[1];
                                    objArr3[i5] = Integer.valueOf(bArr2[i9]);
                                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                                    if (objColorUtils2 == null) {
                                        char c = (char) (TypedValue.complexToFloat(i5) > 0.0f ? 1 : (TypedValue.complexToFloat(i5) == 0.0f ? 0 : -1));
                                        int i10 = (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)) + 3295;
                                        int i11 = (ExpandableListView.getPackedPositionForGroup(i5) > j2 ? 1 : (ExpandableListView.getPackedPositionForGroup(i5) == j2 ? 0 : -1)) + 34;
                                        byte b3 = (byte) i5;
                                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, i10, i11, -1888589478, false, $$e(b3, (byte) (b3 | 17), (byte) (-1)), new Class[]{Integer.TYPE});
                                    }
                                    bArr3[i9] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                                    i9++;
                                    i5 = 0;
                                    j2 = 0;
                                } catch (Throwable th) {
                                    Throwable cause = th.getCause();
                                    if (cause == null) {
                                        throw th;
                                    }
                                    throw cause;
                                }
                            }
                            bArr2 = bArr3;
                        }
                        if (bArr2 != null) {
                            byte[] bArr4 = Messages_gKt;
                            Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(ColorUtils)};
                            Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                            if (objColorUtils3 == null) {
                                byte b4 = (byte) 0;
                                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (35024 - Color.red(0)), TextUtils.getTrimmedLength("") + 944, ExpandableListView.getPackedPositionType(0L) + 37, 132430113, false, $$e(b4, (byte) (b4 | Ascii.DC2), (byte) (-1)), new Class[]{Integer.TYPE, Integer.TYPE});
                            }
                            iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) FlutterError) ^ (-5252869659652478536L))));
                            int i12 = $11 + 101;
                            $10 = i12 % 128;
                            if (i12 % 2 != 0) {
                                int i13 = 5 % 4;
                            }
                            j = -5252869659652478536L;
                        } else {
                            j = -5252869659652478536L;
                            iIntValue = (short) (((short) (((long) WakelockPlusApi[i3 + ((int) (((long) ColorUtils) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) FlutterError) ^ (-5252869659652478536L))));
                        }
                    }
                    if (iIntValue > 0) {
                        wakelockPlusApiCodec.IsEnabledMessage = ((i3 + iIntValue) - 2) + ((int) (((long) ColorUtils) ^ j)) + i6;
                        Object[] objArr5 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(WakelockPlusApiCompanion), sb};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(232379972);
                        if (objColorUtils4 == null) {
                            byte b5 = (byte) 0;
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), TextUtils.getTrimmedLength("") + 907, 38 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), -160806016, false, $$e(b5, (byte) (b5 | 16), (byte) (-1)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                        }
                        ((StringBuilder) ((Method) objColorUtils4).invoke(null, objArr5)).append(wakelockPlusApiCodec.FlutterError);
                        wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                        byte[] bArr5 = Messages_gKt;
                        if (bArr5 != null) {
                            int i14 = $10 + 25;
                            $11 = i14 % 128;
                            if (i14 % 2 == 0) {
                                length = bArr5.length;
                                bArr = new byte[length];
                            } else {
                                length = bArr5.length;
                                bArr = new byte[length];
                            }
                            for (int i15 = 0; i15 < length; i15++) {
                                bArr[i15] = (byte) (((long) bArr5[i15]) ^ (-5252869659652478536L));
                            }
                            bArr5 = bArr;
                        }
                        boolean z = bArr5 != null;
                        wakelockPlusApiCodec.ColorUtils = 1;
                        while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                            if (z) {
                                byte[] bArr6 = Messages_gKt;
                                wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                                wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr6[r3]) ^ (-5252869659652478536L))) + s)) ^ b));
                            } else {
                                short[] sArr = WakelockPlusApi;
                                wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                                wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((short) (((short) (((long) sArr[r3]) ^ (-5252869659652478536L))) + s)) ^ b));
                            }
                            sb.append(wakelockPlusApiCodec.FlutterError);
                            wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                            wakelockPlusApiCodec.ColorUtils++;
                        }
                    }
                    objArr[0] = sb.toString();
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }

            AnonymousClass1() {
            }

            @Override // io.grpc.Channel
            public final <RequestT, ResponseT> ClientCall<RequestT, ResponseT> ColorUtils(MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
                int i = 2 % 2;
                int i2 = ToggleMessage + 83;
                ToggleMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ClientCallImpl clientCallImpl = new ClientCallImpl(methodDescriptor, ManagedChannelImpl.ColorUtils(ManagedChannelImpl.this, callOptions), callOptions, ManagedChannelImpl.this.MediaBrowserCompatMediaBrowserImplApi21, ManagedChannelImpl.this.MediaBrowserCompatCustomActionCallback ? null : ManagedChannelImpl.this.MediaBrowserCompatItemCallbackItemCallbackApi23.IsEnabledMessage(), ManagedChannelImpl.this.ICustomTabsService);
                clientCallImpl.ColorUtilsCompanion = ManagedChannelImpl.this.IEngagementSignalsCallback_Parcel;
                clientCallImpl.ColorUtils = ManagedChannelImpl.this.IEngagementSignalsCallback;
                clientCallImpl.IsEnabledMessageCompanion = ManagedChannelImpl.this.IEngagementSignalsCallbackDefault;
                int i4 = ToggleMessageCompanion + 47;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                return clientCallImpl;
            }

            @Override // io.grpc.Channel
            public final String FlutterError() {
                int i = 2 % 2;
                int i2 = ToggleMessageCompanion + 61;
                ToggleMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return RealChannel.this.FlutterError;
                }
                String unused = RealChannel.this.FlutterError;
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
                java.util.NoSuchElementException
                	at java.base/java.util.TreeMap.key(TreeMap.java:1638)
                	at java.base/java.util.TreeMap.lastKey(TreeMap.java:310)
                	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
                	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
                	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
                */
            public static java.lang.Object[] IsEnabledMessage$4d75375(int r61, java.lang.Object r62) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 19111
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.ManagedChannelImpl.RealChannel.AnonymousClass1.IsEnabledMessage$4d75375(int, java.lang.Object):java.lang.Object[]");
            }
        }

        /* synthetic */ RealChannel(ManagedChannelImpl managedChannelImpl, String str, byte b) {
            this(str);
        }

        private RealChannel(String str) {
            this.IsEnabledMessageCompanion = new AtomicReference<>(ManagedChannelImpl.ICustomTabsCallback);
            this.ColorUtils = new AnonymousClass1();
            this.FlutterError = (String) Preconditions.checkNotNull(str, "authority");
        }

        @Override // io.grpc.Channel
        public final <ReqT, RespT> ClientCall<ReqT, RespT> ColorUtils(MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions) {
            if (this.IsEnabledMessageCompanion.get() != ManagedChannelImpl.ICustomTabsCallback) {
                return FlutterError(methodDescriptor, callOptions);
            }
            ManagedChannelImpl.this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.RealChannel.2
                @Override // java.lang.Runnable
                public void run() {
                    ManagedChannelImpl.this.ToggleMessage();
                }
            });
            if (this.IsEnabledMessageCompanion.get() == ManagedChannelImpl.ICustomTabsCallback) {
                if (ManagedChannelImpl.this.AudioAttributesImplBaseParcelizer.get()) {
                    return new ClientCall<ReqT, RespT>() { // from class: io.grpc.internal.ManagedChannelImpl.RealChannel.3
                        @Override // io.grpc.ClientCall
                        public void cancel(@Nullable String str, @Nullable Throwable th) {
                        }

                        @Override // io.grpc.ClientCall
                        public void halfClose() {
                        }

                        @Override // io.grpc.ClientCall
                        public void request(int i) {
                        }

                        @Override // io.grpc.ClientCall
                        public void sendMessage(ReqT reqt) {
                        }

                        @Override // io.grpc.ClientCall
                        public void start(ClientCall.Listener<RespT> listener, Metadata metadata) {
                            listener.onClose(ManagedChannelImpl.FlutterError, new Metadata());
                        }
                    };
                }
                final PendingCall pendingCall = new PendingCall(Context.IsEnabledMessage(), methodDescriptor, callOptions);
                ManagedChannelImpl.this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.RealChannel.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (RealChannel.this.IsEnabledMessageCompanion.get() == ManagedChannelImpl.ICustomTabsCallback) {
                            if (ManagedChannelImpl.this.INotificationSideChannel_Parcel == null) {
                                ManagedChannelImpl.this.INotificationSideChannel_Parcel = new LinkedHashSet();
                                ManagedChannelImpl.this.Messages_gKt.IsEnabledMessageCompanion(ManagedChannelImpl.this.write, true);
                            }
                            ManagedChannelImpl.this.INotificationSideChannel_Parcel.add(pendingCall);
                            return;
                        }
                        pendingCall.IsEnabledMessage();
                    }
                });
                return pendingCall;
            }
            return FlutterError(methodDescriptor, callOptions);
        }

        final void IsEnabledMessage(@Nullable InternalConfigSelector internalConfigSelector) {
            InternalConfigSelector internalConfigSelector2 = this.IsEnabledMessageCompanion.get();
            this.IsEnabledMessageCompanion.set(internalConfigSelector);
            if (internalConfigSelector2 != ManagedChannelImpl.ICustomTabsCallback || ManagedChannelImpl.this.INotificationSideChannel_Parcel == null) {
                return;
            }
            Iterator it = ManagedChannelImpl.this.INotificationSideChannel_Parcel.iterator();
            while (it.hasNext()) {
                ((PendingCall) it.next()).IsEnabledMessage();
            }
        }

        final class PendingCall<ReqT, RespT> extends DelayedClientCall<ReqT, RespT> {
            final CallOptions ColorUtils;
            final MethodDescriptor<ReqT, RespT> ColorUtilsCompanion;
            final Context IsEnabledMessageCompanion;

            PendingCall(Context context, MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions) {
                super(ManagedChannelImpl.ColorUtils(ManagedChannelImpl.this, callOptions), ManagedChannelImpl.this.AudioAttributesCompatParcelizer, callOptions.ColorUtilsCompanion);
                this.IsEnabledMessageCompanion = context;
                this.ColorUtilsCompanion = methodDescriptor;
                this.ColorUtils = callOptions;
            }

            final void IsEnabledMessage() {
                Context contextFlutterError = this.IsEnabledMessageCompanion.FlutterError();
                try {
                    ClientCall<ReqT, RespT> clientCallFlutterError = RealChannel.this.FlutterError(this.ColorUtilsCompanion, this.ColorUtils);
                    this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(contextFlutterError);
                    final Runnable runnableColorUtilsCompanion = ColorUtilsCompanion(clientCallFlutterError);
                    if (runnableColorUtilsCompanion == null) {
                        ManagedChannelImpl.this.ArtificialStackFrames.execute(new PendingCallRemoval());
                    } else {
                        ManagedChannelImpl.ColorUtils(ManagedChannelImpl.this, this.ColorUtils).execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.RealChannel.PendingCall.1
                            @Override // java.lang.Runnable
                            public void run() {
                                runnableColorUtilsCompanion.run();
                                ManagedChannelImpl.this.ArtificialStackFrames.execute(new PendingCallRemoval());
                            }
                        });
                    }
                } catch (Throwable th) {
                    this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(contextFlutterError);
                    throw th;
                }
            }

            @Override // io.grpc.internal.DelayedClientCall
            protected final void IsEnabledMessageCompanion() {
                super.IsEnabledMessageCompanion();
                ManagedChannelImpl.this.ArtificialStackFrames.execute(new PendingCallRemoval());
            }

            final class PendingCallRemoval implements Runnable {
                PendingCallRemoval() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (ManagedChannelImpl.this.INotificationSideChannel_Parcel != null) {
                        ManagedChannelImpl.this.INotificationSideChannel_Parcel.remove(PendingCall.this);
                        if (ManagedChannelImpl.this.INotificationSideChannel_Parcel.isEmpty()) {
                            ManagedChannelImpl.this.Messages_gKt.IsEnabledMessageCompanion(ManagedChannelImpl.this.write, false);
                            ManagedChannelImpl.this.INotificationSideChannel_Parcel = null;
                            if (ManagedChannelImpl.this.AudioAttributesImplBaseParcelizer.get()) {
                                ManagedChannelImpl.this.MediaBrowserCompatMediaBrowserImplApi211.ColorUtilsCompanion(ManagedChannelImpl.FlutterError);
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <ReqT, RespT> ClientCall<ReqT, RespT> FlutterError(MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions) {
            InternalConfigSelector internalConfigSelector = this.IsEnabledMessageCompanion.get();
            if (internalConfigSelector == null) {
                return this.ColorUtils.ColorUtils(methodDescriptor, callOptions);
            }
            if (internalConfigSelector instanceof ManagedChannelServiceConfig.ServiceConfigConvertedSelector) {
                ManagedChannelServiceConfig.MethodInfo methodInfoIsEnabledMessage = ((ManagedChannelServiceConfig.ServiceConfigConvertedSelector) internalConfigSelector).FlutterError.IsEnabledMessage(methodDescriptor);
                if (methodInfoIsEnabledMessage != null) {
                    callOptions = callOptions.FlutterError(ManagedChannelServiceConfig.MethodInfo.FlutterError, methodInfoIsEnabledMessage);
                }
                return this.ColorUtils.ColorUtils(methodDescriptor, callOptions);
            }
            return new ConfigSelectingClientCall(internalConfigSelector, this.ColorUtils, ManagedChannelImpl.this.IPostMessageServiceDefault, methodDescriptor, callOptions);
        }

        @Override // io.grpc.Channel
        public final String FlutterError() {
            return this.FlutterError;
        }
    }

    @Override // io.grpc.ManagedChannel
    public final /* synthetic */ ManagedChannel IsEnabledMessage() {
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.DEBUG, "shutdownNow() called");
        IsEnabledMessageCompanion();
        final RealChannel realChannel = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        ManagedChannelImpl.this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.RealChannel.1RealChannelShutdownNow
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList;
                if (RealChannel.this.IsEnabledMessageCompanion.get() == ManagedChannelImpl.ICustomTabsCallback) {
                    RealChannel.this.IsEnabledMessageCompanion.set(null);
                }
                if (ManagedChannelImpl.this.INotificationSideChannel_Parcel != null) {
                    Iterator it = ManagedChannelImpl.this.INotificationSideChannel_Parcel.iterator();
                    while (it.hasNext()) {
                        ((PendingCall) it.next()).cancel("Channel is forcefully shutdown", null);
                    }
                }
                UncommittedRetriableStreamsRegistry uncommittedRetriableStreamsRegistry = ManagedChannelImpl.this.MediaBrowserCompatMediaBrowserImplApi211;
                Status status = ManagedChannelImpl.IsEnabledMessageCompanion;
                uncommittedRetriableStreamsRegistry.ColorUtilsCompanion(status);
                synchronized (uncommittedRetriableStreamsRegistry.ColorUtils) {
                    arrayList = new ArrayList(uncommittedRetriableStreamsRegistry.IsEnabledMessageCompanion);
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ClientStream) it2.next()).IsEnabledMessage(status);
                }
                ManagedChannelImpl.this.WakelockPlusApi.FlutterError(status);
            }
        });
        this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.1ShutdownNow
            @Override // java.lang.Runnable
            public final void run() {
                if (ManagedChannelImpl.this.MediaBrowserCompat) {
                    return;
                }
                ManagedChannelImpl._BOUNDARY(ManagedChannelImpl.this);
                ManagedChannelImpl.CoroutineDebuggingKt(ManagedChannelImpl.this);
            }
        });
        return this;
    }

    static /* synthetic */ void ColorUtilsCompanion(ManagedChannelImpl managedChannelImpl, LoadBalancer.SubchannelPicker subchannelPicker) {
        managedChannelImpl.WakelockPlusApiCodec = subchannelPicker;
        managedChannelImpl.WakelockPlusApi.ColorUtils(subchannelPicker);
    }

    static /* synthetic */ void CoroutineDebuggingKt(ManagedChannelImpl managedChannelImpl) {
        if (managedChannelImpl.MediaBrowserCompat) {
            Iterator<InternalSubchannel> it = managedChannelImpl.MediaBrowserCompatApi21Impl.iterator();
            while (it.hasNext()) {
                it.next().ColorUtils(IsEnabledMessageCompanion);
            }
            Iterator<OobChannel> it2 = managedChannelImpl.read.iterator();
            while (it2.hasNext()) {
                it2.next().Messages_gKt.ColorUtils(IsEnabledMessageCompanion);
            }
        }
    }

    static /* synthetic */ boolean IEngagementSignalsCallbackStubProxy(ManagedChannelImpl managedChannelImpl) {
        managedChannelImpl.MediaBrowserCompatItemCallback = true;
        return true;
    }

    static /* synthetic */ void INotificationSideChannelStubProxy(ManagedChannelImpl managedChannelImpl) {
        long j = managedChannelImpl.IEngagementSignalsCallbackStub;
        if (j != -1) {
            managedChannelImpl.ITrustedWebActivityCallback.FlutterError(j, TimeUnit.MILLISECONDS);
        }
    }

    static /* synthetic */ boolean INotificationSideChannel_Parcel(ManagedChannelImpl managedChannelImpl) {
        managedChannelImpl.MediaBrowserCompatConnectionCallback = true;
        return true;
    }

    static /* synthetic */ void IPostMessageService(ManagedChannelImpl managedChannelImpl) {
        Preconditions.checkState(Thread.currentThread() == managedChannelImpl.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        managedChannelImpl.WakelockPlusApiCompanion();
        Preconditions.checkState(Thread.currentThread() == managedChannelImpl.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        if (managedChannelImpl.INotificationSideChannelDefault) {
            managedChannelImpl.ITrustedWebActivityService.FlutterError();
        }
    }

    static /* synthetic */ void IPostMessageService_Parcel(ManagedChannelImpl managedChannelImpl) {
        if (!managedChannelImpl.MediaBrowserCompatCustomActionCallback && managedChannelImpl.AudioAttributesImplBaseParcelizer.get() && managedChannelImpl.MediaBrowserCompatApi21Impl.isEmpty() && managedChannelImpl.read.isEmpty()) {
            managedChannelImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Terminated");
            InternalChannelz.IsEnabledMessage(managedChannelImpl.ICustomTabsService_Parcel.IsEnabledMessage, managedChannelImpl);
            managedChannelImpl.IEngagementSignalsCallbackStubProxy.ColorUtilsCompanion(managedChannelImpl.IPostMessageServiceDefault);
            managedChannelImpl._BOUNDARY.IsEnabledMessage();
            managedChannelImpl.ITrustedWebActivityServiceStub.IsEnabledMessage();
            managedChannelImpl.MediaBrowserCompatItemCallbackItemCallbackApi23.close();
            managedChannelImpl.MediaBrowserCompatCustomActionCallback = true;
            managedChannelImpl.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.countDown();
        }
    }

    static /* synthetic */ void IsEnabledMessage(ManagedChannelImpl managedChannelImpl) {
        Preconditions.checkState(Thread.currentThread() == managedChannelImpl.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        if (managedChannelImpl.INotificationSideChannelDefault) {
            managedChannelImpl.ITrustedWebActivityService.FlutterError();
        }
    }

    static /* synthetic */ void IsEnabledMessageCompanion(ManagedChannelImpl managedChannelImpl, boolean z) {
        ScheduledFuture<?> scheduledFuture;
        Rescheduler rescheduler = managedChannelImpl.ITrustedWebActivityCallback;
        rescheduler.IsEnabledMessageCompanion = false;
        if (!z || (scheduledFuture = rescheduler.IsEnabledMessage) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        rescheduler.IsEnabledMessage = null;
    }

    static /* synthetic */ boolean _BOUNDARY(ManagedChannelImpl managedChannelImpl) {
        managedChannelImpl.MediaBrowserCompat = true;
        return true;
    }

    static {
        Status status = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status.ICustomTabsServiceDefault, "Channel shutdownNow invoked")) {
            status = new Status(status.ICustomTabsCallbackStub, "Channel shutdownNow invoked", status.ICustomTabsCallback);
        }
        IsEnabledMessageCompanion = status;
        Status status2 = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status2.ICustomTabsServiceDefault, "Channel shutdown invoked")) {
            status2 = new Status(status2.ICustomTabsCallbackStub, "Channel shutdown invoked", status2.ICustomTabsCallback);
        }
        FlutterError = status2;
        Status status3 = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status3.ICustomTabsServiceDefault, "Subchannel shutdown invoked")) {
            status3 = new Status(status3.ICustomTabsCallbackStub, "Subchannel shutdown invoked", status3.ICustomTabsCallback);
        }
        ColorUtilsCompanion = status3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = ManagedChannelServiceConfig.ColorUtilsCompanion();
        ICustomTabsCallback = new InternalConfigSelector() { // from class: io.grpc.internal.ManagedChannelImpl.1
            @Override // io.grpc.InternalConfigSelector
            public final InternalConfigSelector.Result ColorUtilsCompanion() {
                throw new IllegalStateException("Resolution is pending");
            }
        };
        _CREATION = new ClientCall<Object, Object>() { // from class: io.grpc.internal.ManagedChannelImpl.4
            @Override // io.grpc.ClientCall
            public void cancel(String str, Throwable th) {
            }

            @Override // io.grpc.ClientCall
            public void halfClose() {
            }

            @Override // io.grpc.ClientCall
            public boolean isReady() {
                return false;
            }

            @Override // io.grpc.ClientCall
            public void request(int i) {
            }

            @Override // io.grpc.ClientCall
            public void sendMessage(Object obj) {
            }

            @Override // io.grpc.ClientCall
            public void start(ClientCall.Listener<Object> listener, Metadata metadata) {
            }
        };
    }

    /* JADX INFO: renamed from: io.grpc.internal.ManagedChannelImpl$1StatsFetcher, reason: invalid class name */
    final class C1StatsFetcher implements Runnable {
        final /* synthetic */ SettableFuture ColorUtilsCompanion;
        final /* synthetic */ ManagedChannelImpl IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public final void run() {
            InternalChannelz.ChannelStats.Builder builder = new InternalChannelz.ChannelStats.Builder();
            this.IsEnabledMessageCompanion.ICustomTabsService.IsEnabledMessageCompanion(builder);
            this.IsEnabledMessageCompanion.ICustomTabsServiceStub.FlutterError(builder);
            builder.ToggleMessage = this.IsEnabledMessageCompanion.MediaBrowserCompatCustomActionResultReceiver;
            ConnectivityState connectivityState = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion;
            if (connectivityState == null) {
                throw new UnsupportedOperationException("Channel state API is not implemented");
            }
            builder.WakelockPlusApi = connectivityState;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.IsEnabledMessageCompanion.MediaBrowserCompatApi21Impl);
            arrayList.addAll(this.IsEnabledMessageCompanion.read);
            Preconditions.checkState(builder.WakelockPlusApiCompanion.isEmpty());
            builder.ToggleMessageCompanion = Collections.unmodifiableList((List) Preconditions.checkNotNull(arrayList));
            this.ColorUtilsCompanion.set(builder.FlutterError());
        }
    }

    class IdleModeTimer implements Runnable {
        private IdleModeTimer() {
        }

        /* synthetic */ IdleModeTimer(ManagedChannelImpl managedChannelImpl, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ManagedChannelImpl.this.IPostMessageService_Parcel == null) {
                return;
            }
            ManagedChannelImpl.ColorUtils(ManagedChannelImpl.this);
        }
    }

    final void FlutterError(boolean z) {
        ScheduledFuture<?> scheduledFuture;
        Rescheduler rescheduler = this.ITrustedWebActivityCallback;
        rescheduler.IsEnabledMessageCompanion = false;
        if (!z || (scheduledFuture = rescheduler.IsEnabledMessage) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        rescheduler.IsEnabledMessage = null;
    }

    class DelayedNameResolverRefresh implements Runnable {
        DelayedNameResolverRefresh() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ManagedChannelImpl.this.IconCompatParcelizer = null;
            ManagedChannelImpl.IsEnabledMessage(ManagedChannelImpl.this);
        }
    }

    final class ChannelStreamProvider implements ClientCallImpl.ClientStreamProvider {
        private ChannelStreamProvider() {
        }

        /* synthetic */ ChannelStreamProvider(ManagedChannelImpl managedChannelImpl, byte b) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ClientTransport ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
            LoadBalancer.SubchannelPicker subchannelPicker = ManagedChannelImpl.this.WakelockPlusApiCodec;
            if (ManagedChannelImpl.this.AudioAttributesImplBaseParcelizer.get()) {
                return ManagedChannelImpl.this.WakelockPlusApi;
            }
            if (subchannelPicker == null) {
                ManagedChannelImpl.this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.ChannelStreamProvider.1ExitIdleModeForTransport
                    @Override // java.lang.Runnable
                    public final void run() {
                        ManagedChannelImpl.this.ToggleMessage();
                    }
                });
                return ManagedChannelImpl.this.WakelockPlusApi;
            }
            ClientTransport clientTransportColorUtilsCompanion = GrpcUtil.ColorUtilsCompanion(subchannelPicker.ColorUtilsCompanion(pickSubchannelArgs), Boolean.TRUE.equals(pickSubchannelArgs.IsEnabledMessageCompanion().ToggleMessage));
            return clientTransportColorUtilsCompanion != null ? clientTransportColorUtilsCompanion : ManagedChannelImpl.this.WakelockPlusApi;
        }

        @Override // io.grpc.internal.ClientCallImpl.ClientStreamProvider
        public final ClientStream ColorUtils(MethodDescriptor<?, ?> methodDescriptor, CallOptions callOptions, Metadata metadata, Context context) {
            if (!ManagedChannelImpl.this.AudioAttributesImplApi26Parcelizer) {
                ClientTransport clientTransportColorUtilsCompanion = ColorUtilsCompanion(new PickSubchannelArgsImpl(methodDescriptor, metadata, callOptions));
                Context contextFlutterError = context.FlutterError();
                try {
                    return clientTransportColorUtilsCompanion.ColorUtilsCompanion(methodDescriptor, metadata, callOptions, GrpcUtil.IsEnabledMessageCompanion(callOptions, 0, false));
                } finally {
                    context.IsEnabledMessageCompanion(contextFlutterError);
                }
            }
            RetriableStream.Throttle throttle = ManagedChannelImpl.this.IPostMessageServiceStub.IsEnabledMessage;
            ManagedChannelServiceConfig.MethodInfo methodInfo = (ManagedChannelServiceConfig.MethodInfo) callOptions.IsEnabledMessageCompanion(ManagedChannelServiceConfig.MethodInfo.FlutterError);
            return new RetriableStream<ReqT>(methodDescriptor, metadata, callOptions, methodInfo == null ? null : methodInfo.ColorUtilsCompanion, methodInfo == null ? null : methodInfo.IsEnabledMessageCompanion, throttle, context) { // from class: io.grpc.internal.ManagedChannelImpl.ChannelStreamProvider.1RetryStream
                final /* synthetic */ CallOptions ColorUtils;
                final /* synthetic */ Metadata ColorUtilsCompanion;
                final /* synthetic */ HedgingPolicy IsEnabledMessage;
                final /* synthetic */ Context IsEnabledMessageCompanion;
                final /* synthetic */ RetryPolicy Messages_gKt;
                final /* synthetic */ RetriableStream.Throttle WakelockPlusApi;
                final /* synthetic */ MethodDescriptor WakelockPlusApiCompanion;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(methodDescriptor, metadata, ManagedChannelImpl.this.ICustomTabsServiceDefault, ManagedChannelImpl.this.AudioAttributesImplApi21Parcelizer, ManagedChannelImpl.this.ICustomTabsCallback_Parcel, ManagedChannelImpl.ColorUtils(ManagedChannelImpl.this, callOptions), ManagedChannelImpl.this.MediaBrowserCompatItemCallbackItemCallbackApi23.IsEnabledMessage(), retryPolicy, hedgingPolicy, throttle);
                    this.WakelockPlusApiCompanion = methodDescriptor;
                    this.ColorUtilsCompanion = metadata;
                    this.ColorUtils = callOptions;
                    this.Messages_gKt = retryPolicy;
                    this.IsEnabledMessage = hedgingPolicy;
                    this.WakelockPlusApi = throttle;
                    this.IsEnabledMessageCompanion = context;
                }

                @Override // io.grpc.internal.RetriableStream
                final Status ToggleMessageCompanion() {
                    return ManagedChannelImpl.this.MediaBrowserCompatMediaBrowserImplApi211.ColorUtils(this);
                }

                @Override // io.grpc.internal.RetriableStream
                final void WakelockPlusApi() {
                    Status status;
                    UncommittedRetriableStreamsRegistry uncommittedRetriableStreamsRegistry = ManagedChannelImpl.this.MediaBrowserCompatMediaBrowserImplApi211;
                    synchronized (uncommittedRetriableStreamsRegistry.ColorUtils) {
                        uncommittedRetriableStreamsRegistry.IsEnabledMessageCompanion.remove(this);
                        if (uncommittedRetriableStreamsRegistry.IsEnabledMessageCompanion.isEmpty()) {
                            status = uncommittedRetriableStreamsRegistry.FlutterError;
                            uncommittedRetriableStreamsRegistry.IsEnabledMessageCompanion = new HashSet();
                        } else {
                            status = null;
                        }
                    }
                    if (status != null) {
                        ManagedChannelImpl.this.WakelockPlusApi.IsEnabledMessage(status);
                    }
                }

                @Override // io.grpc.internal.RetriableStream
                final ClientStream ColorUtilsCompanion(Metadata metadata2, ClientStreamTracer.Factory factory, int i, boolean z) {
                    CallOptions callOptions2 = this.ColorUtils;
                    ArrayList arrayList = new ArrayList(callOptions2.WakelockPlusApi.size() + 1);
                    arrayList.addAll(callOptions2.WakelockPlusApi);
                    arrayList.add(factory);
                    CallOptions.Builder builderColorUtilsCompanion = CallOptions.ColorUtilsCompanion(callOptions2);
                    builderColorUtilsCompanion.WakelockPlusApi = Collections.unmodifiableList(arrayList);
                    CallOptions callOptionsColorUtilsCompanion = CallOptions.Builder.ColorUtilsCompanion(builderColorUtilsCompanion);
                    ClientStreamTracer[] clientStreamTracerArrIsEnabledMessageCompanion = GrpcUtil.IsEnabledMessageCompanion(callOptionsColorUtilsCompanion, i, z);
                    ClientTransport clientTransportColorUtilsCompanion2 = ChannelStreamProvider.this.ColorUtilsCompanion(new PickSubchannelArgsImpl(this.WakelockPlusApiCompanion, metadata2, callOptionsColorUtilsCompanion));
                    Context contextFlutterError2 = this.IsEnabledMessageCompanion.FlutterError();
                    try {
                        return clientTransportColorUtilsCompanion2.ColorUtilsCompanion(this.WakelockPlusApiCompanion, metadata2, callOptionsColorUtilsCompanion, clientStreamTracerArrIsEnabledMessageCompanion);
                    } finally {
                        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(contextFlutterError2);
                    }
                }
            };
        }
    }

    ManagedChannelImpl(ManagedChannelImplBuilder managedChannelImplBuilder, ClientTransportFactory clientTransportFactory, BackoffPolicy.Provider provider, ObjectPool<? extends Executor> objectPool, Supplier<Stopwatch> supplier, List<ClientInterceptor> list, final TimeProvider timeProvider) {
        SynchronizationContext synchronizationContext = new SynchronizationContext(new Thread.UncaughtExceptionHandler() { // from class: io.grpc.internal.ManagedChannelImpl.2
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                Logger logger = ManagedChannelImpl.IsEnabledMessage;
                Level level = Level.SEVERE;
                StringBuilder sb = new StringBuilder("[");
                sb.append(ManagedChannelImpl.this.ColorUtils());
                sb.append("] Uncaught exception in the SynchronizationContext. Panic!");
                logger.log(level, sb.toString(), th);
                ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
                if (managedChannelImpl.WakelockPlusApiCompanioncodec2) {
                    return;
                }
                managedChannelImpl.WakelockPlusApiCompanioncodec2 = true;
                managedChannelImpl.FlutterError(true);
                managedChannelImpl.IsEnabledMessageCompanion(false);
                LoadBalancer.SubchannelPicker subchannelPicker = new LoadBalancer.SubchannelPicker(th) { // from class: io.grpc.internal.ManagedChannelImpl.1PanicSubchannelPicker
                    final /* synthetic */ Throwable FlutterError;
                    private final LoadBalancer.PickResult IsEnabledMessageCompanion;

                    {
                        this.FlutterError = th;
                        Status status = Status.WakelockPlusApi;
                        status = Objects.equal(status.ICustomTabsServiceDefault, "Panic! This is a bug!") ? status : new Status(status.ICustomTabsCallbackStub, "Panic! This is a bug!", status.ICustomTabsCallback);
                        this.IsEnabledMessageCompanion = LoadBalancer.PickResult.FlutterError(Objects.equal(status.ICustomTabsCallback, th) ? status : new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th));
                    }

                    public final String toString() {
                        return MoreObjects.toStringHelper((Class<?>) C1PanicSubchannelPicker.class).add("panicPickResult", this.IsEnabledMessageCompanion).toString();
                    }

                    @Override // io.grpc.LoadBalancer.SubchannelPicker
                    public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
                        return this.IsEnabledMessageCompanion;
                    }
                };
                managedChannelImpl.WakelockPlusApiCodec = subchannelPicker;
                managedChannelImpl.WakelockPlusApi.ColorUtils(subchannelPicker);
                managedChannelImpl.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(null);
                managedChannelImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
                managedChannelImpl.WakelockPlusApiCompanion.IsEnabledMessage(ConnectivityState.TRANSIENT_FAILURE);
            }
        });
        this.ArtificialStackFrames = synchronizationContext;
        this.WakelockPlusApiCompanion = new ConnectivityStateManager();
        this.MediaBrowserCompatApi21Impl = new HashSet(16, 0.75f);
        this.write = new Object();
        this.read = new HashSet(1, 0.75f);
        byte b = 0;
        this.MediaBrowserCompatMediaBrowserImplApi211 = new UncommittedRetriableStreamsRegistry(this, b);
        this.AudioAttributesImplBaseParcelizer = new AtomicBoolean(false);
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = new CountDownLatch(1);
        this.ITrustedWebActivityCallbackDefault = ResolutionState.NO_RESOLUTION;
        this.IPostMessageServiceStub = WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.MediaBrowserCompatConnectionCallback = false;
        this.ICustomTabsServiceDefault = new RetriableStream.ChannelBufferMeter();
        DelayedTransportListener delayedTransportListener = new DelayedTransportListener(this, b);
        this.IPostMessageService = delayedTransportListener;
        this.Messages_gKt = new IdleModeStateAggregator(this, b);
        this.MediaBrowserCompatMediaBrowserImplApi21 = new ChannelStreamProvider(this, b);
        String str = (String) Preconditions.checkNotNull(managedChannelImplBuilder.ICustomTabsServiceStub, "target");
        this.MediaBrowserCompatCustomActionResultReceiver = str;
        InternalLogId internalLogIdColorUtils = InternalLogId.ColorUtils("Channel", str);
        this.ITrustedWebActivityCallbackStub = internalLogIdColorUtils;
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = (TimeProvider) Preconditions.checkNotNull(timeProvider, "timeProvider");
        ObjectPool<? extends Executor> objectPool2 = (ObjectPool) Preconditions.checkNotNull(managedChannelImplBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0, "executorPool");
        this.IEngagementSignalsCallbackStubProxy = objectPool2;
        Executor executor = (Executor) Preconditions.checkNotNull(objectPool2.ColorUtils(), "executor");
        this.IPostMessageServiceDefault = executor;
        this.INotificationSideChannelStubProxy = managedChannelImplBuilder.ToggleMessageCompanion;
        this.INotificationSideChannelStub = clientTransportFactory;
        ExecutorHolder executorHolder = new ExecutorHolder((ObjectPool) Preconditions.checkNotNull(managedChannelImplBuilder.ICustomTabsCallbackStub, "offloadExecutorPool"));
        this.ITrustedWebActivityServiceStub = executorHolder;
        CallCredentialsApplyingTransportFactory callCredentialsApplyingTransportFactory = new CallCredentialsApplyingTransportFactory(clientTransportFactory, managedChannelImplBuilder.ColorUtilsCompanion, executorHolder);
        this.MediaBrowserCompatItemCallbackItemCallbackApi23 = callCredentialsApplyingTransportFactory;
        this.RemoteActionCompatParcelizer = new CallCredentialsApplyingTransportFactory(clientTransportFactory, null, executorHolder);
        RestrictedScheduledExecutor restrictedScheduledExecutor = new RestrictedScheduledExecutor(callCredentialsApplyingTransportFactory.IsEnabledMessage(), b);
        this.AudioAttributesCompatParcelizer = restrictedScheduledExecutor;
        this.ITrustedWebActivityCallbackStubProxy = managedChannelImplBuilder._CREATION;
        int i = managedChannelImplBuilder._CREATION;
        long jColorUtils = timeProvider.ColorUtils();
        StringBuilder sb = new StringBuilder("Channel for '");
        sb.append(str);
        sb.append("'");
        ChannelTracer channelTracer = new ChannelTracer(internalLogIdColorUtils, i, jColorUtils, sb.toString());
        this.ICustomTabsServiceStub = channelTracer;
        ChannelLoggerImpl channelLoggerImpl = new ChannelLoggerImpl(channelTracer, timeProvider);
        this.ToggleMessageCompanion = channelLoggerImpl;
        ProxyDetector proxyDetector = managedChannelImplBuilder.ICustomTabsCallback_Parcel != null ? managedChannelImplBuilder.ICustomTabsCallback_Parcel : GrpcUtil.WakelockPlusApi;
        boolean z = managedChannelImplBuilder.ICustomTabsService_Parcel;
        this.AudioAttributesImplApi26Parcelizer = z;
        AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory = new AutoConfiguredLoadBalancerFactory(managedChannelImplBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.IPostMessageServiceStubProxy = autoConfiguredLoadBalancerFactory;
        this.INotificationSideChannel = managedChannelImplBuilder.ICustomTabsServiceDefault;
        ScParser scParser = new ScParser(z, managedChannelImplBuilder._BOUNDARY, managedChannelImplBuilder.CoroutineDebuggingKt, autoConfiguredLoadBalancerFactory);
        String str2 = managedChannelImplBuilder.IsEnabledMessageCompanion;
        this.CoroutineDebuggingKt = str2;
        NameResolver.Args.Builder builderIsEnabledMessageCompanion = NameResolver.Args.IsEnabledMessageCompanion();
        builderIsEnabledMessageCompanion.IsEnabledMessage = Integer.valueOf(managedChannelImplBuilder.WakelockPlusApiCompanion.ColorUtilsCompanion());
        builderIsEnabledMessageCompanion.FlutterError = (ProxyDetector) Preconditions.checkNotNull(proxyDetector);
        builderIsEnabledMessageCompanion.Messages_gKt = (SynchronizationContext) Preconditions.checkNotNull(synchronizationContext);
        builderIsEnabledMessageCompanion.WakelockPlusApiCompanion = (ScheduledExecutorService) Preconditions.checkNotNull(restrictedScheduledExecutor);
        builderIsEnabledMessageCompanion.WakelockPlusApi = (NameResolver.ServiceConfigParser) Preconditions.checkNotNull(scParser);
        builderIsEnabledMessageCompanion.ColorUtils = (ChannelLogger) Preconditions.checkNotNull(channelLoggerImpl);
        builderIsEnabledMessageCompanion.ColorUtilsCompanion = executorHolder;
        builderIsEnabledMessageCompanion.IsEnabledMessageCompanion = str2;
        NameResolver.Args args = new NameResolver.Args(builderIsEnabledMessageCompanion.IsEnabledMessage, builderIsEnabledMessageCompanion.FlutterError, builderIsEnabledMessageCompanion.Messages_gKt, builderIsEnabledMessageCompanion.WakelockPlusApi, builderIsEnabledMessageCompanion.WakelockPlusApiCompanion, builderIsEnabledMessageCompanion.ColorUtils, builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion, (byte) 0);
        this.ITrustedWebActivityServiceDefault = args;
        NameResolver.Factory factory = managedChannelImplBuilder.ICustomTabsCallback;
        this.ITrustedWebActivityServiceStubProxy = factory;
        NameResolver nameResolverColorUtils = ColorUtils(str, factory, args);
        this.ITrustedWebActivityService = str2 != null ? new AnonymousClass3(nameResolverColorUtils, str2) : nameResolverColorUtils;
        this.ICustomTabsCallbackStub = (ObjectPool) Preconditions.checkNotNull(objectPool, "balancerRpcExecutorPool");
        this._BOUNDARY = new ExecutorHolder(objectPool);
        DelayedClientTransport delayedClientTransport = new DelayedClientTransport(executor, synchronizationContext);
        this.WakelockPlusApi = delayedClientTransport;
        delayedClientTransport.IsEnabledMessageCompanion(delayedTransportListener);
        this.ICustomTabsCallbackDefault = provider;
        if (managedChannelImplBuilder.WakelockPlusApiCompanioncodec2 != null) {
            NameResolver.ConfigOrError configOrErrorIsEnabledMessageCompanion = scParser.IsEnabledMessageCompanion(managedChannelImplBuilder.WakelockPlusApiCompanioncodec2);
            Preconditions.checkState(configOrErrorIsEnabledMessageCompanion.ColorUtils == null, "Default config is invalid: %s", configOrErrorIsEnabledMessageCompanion.ColorUtils);
            ManagedChannelServiceConfig managedChannelServiceConfig = (ManagedChannelServiceConfig) configOrErrorIsEnabledMessageCompanion.IsEnabledMessage;
            this.ICustomTabsServiceStubProxy = managedChannelServiceConfig;
            this.IPostMessageServiceStub = managedChannelServiceConfig;
        } else {
            this.ICustomTabsServiceStubProxy = null;
        }
        boolean z2 = managedChannelImplBuilder.ICustomTabsCallbackDefault;
        this.ITrustedWebActivityCallback_Parcel = z2;
        RealChannel realChannel = new RealChannel(this, this.ITrustedWebActivityService.ColorUtilsCompanion(), (byte) 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = realChannel;
        this.ToggleMessage = ClientInterceptors.ColorUtils(managedChannelImplBuilder.ColorUtils != null ? managedChannelImplBuilder.ColorUtils.FlutterError() : realChannel, list);
        this.MediaBrowserCompatCallbackHandler = (Supplier) Preconditions.checkNotNull(supplier, "stopwatchSupplier");
        if (managedChannelImplBuilder.WakelockPlusApiCodec == -1) {
            this.IEngagementSignalsCallbackStub = managedChannelImplBuilder.WakelockPlusApiCodec;
        } else {
            Preconditions.checkArgument(managedChannelImplBuilder.WakelockPlusApiCodec >= ManagedChannelImplBuilder.FlutterError, "invalid idleTimeoutMillis %s", managedChannelImplBuilder.WakelockPlusApiCodec);
            this.IEngagementSignalsCallbackStub = managedChannelImplBuilder.WakelockPlusApiCodec;
        }
        this.ITrustedWebActivityCallback = new Rescheduler(new IdleModeTimer(this, (byte) 0), synchronizationContext, callCredentialsApplyingTransportFactory.IsEnabledMessage(), supplier.get());
        this.IEngagementSignalsCallback_Parcel = managedChannelImplBuilder.ArtificialStackFrames;
        this.IEngagementSignalsCallback = (DecompressorRegistry) Preconditions.checkNotNull(managedChannelImplBuilder.WakelockPlusApi, "decompressorRegistry");
        this.IEngagementSignalsCallbackDefault = (CompressorRegistry) Preconditions.checkNotNull(managedChannelImplBuilder.Messages_gKt, "compressorRegistry");
        this.MediaBrowserCompatMediaBrowserImpl = managedChannelImplBuilder.ICustomTabsServiceStubProxy;
        this.ICustomTabsCallback_Parcel = managedChannelImplBuilder.ICustomTabsService;
        this.AudioAttributesImplApi21Parcelizer = managedChannelImplBuilder.ICustomTabsCallbackStubProxy;
        CallTracer.Factory factory2 = new CallTracer.Factory() { // from class: io.grpc.internal.ManagedChannelImpl.1ChannelCallTracerFactory
            @Override // io.grpc.internal.CallTracer.Factory
            public final CallTracer FlutterError() {
                return new CallTracer(timeProvider);
            }
        };
        this.ICustomTabsCallbackStubProxy = factory2;
        this.ICustomTabsService = factory2.FlutterError();
        InternalChannelz internalChannelz = (InternalChannelz) Preconditions.checkNotNull(managedChannelImplBuilder.ToggleMessage);
        this.ICustomTabsService_Parcel = internalChannelz;
        InternalChannelz.ColorUtilsCompanion(internalChannelz.IsEnabledMessage, this);
        if (z2) {
            return;
        }
        if (this.ICustomTabsServiceStubProxy != null) {
            channelLoggerImpl.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Service config look-up disabled, using default service config");
        }
        this.MediaBrowserCompatConnectionCallback = true;
    }

    private static NameResolver ColorUtils(String str, NameResolver.Factory factory, NameResolver.Args args) {
        URI uri;
        NameResolver nameResolverColorUtilsCompanion;
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e) {
            sb.append(e.getMessage());
            uri = null;
        }
        if (uri != null && (nameResolverColorUtilsCompanion = factory.ColorUtilsCompanion(uri, args)) != null) {
            return nameResolverColorUtilsCompanion;
        }
        String string = "";
        if (!ColorUtils.matcher(str).matches()) {
            try {
                String strColorUtils = factory.ColorUtils();
                StringBuilder sb2 = new StringBuilder("/");
                sb2.append(str);
                NameResolver nameResolverColorUtilsCompanion2 = factory.ColorUtilsCompanion(new URI(strColorUtils, "", sb2.toString(), null), args);
                if (nameResolverColorUtilsCompanion2 != null) {
                    return nameResolverColorUtilsCompanion2;
                }
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(e2);
            }
        }
        Object[] objArr = new Object[2];
        objArr[0] = str;
        if (sb.length() > 0) {
            StringBuilder sb3 = new StringBuilder(" (");
            sb3.append((Object) sb);
            sb3.append(")");
            string = sb3.toString();
        }
        objArr[1] = string;
        throw new IllegalArgumentException(String.format("cannot find a NameResolver for %s%s", objArr));
    }

    /* JADX INFO: renamed from: io.grpc.internal.ManagedChannelImpl$3, reason: invalid class name */
    class AnonymousClass3 extends ForwardingNameResolver {
        final /* synthetic */ String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(NameResolver nameResolver, String str) {
            super(nameResolver);
            this.ColorUtils = str;
        }

        @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
        public final String ColorUtilsCompanion() {
            return this.ColorUtils;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: merged with bridge method [inline-methods] */
    public ManagedChannelImpl IsEnabledMessageCompanion() {
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.DEBUG, "shutdown() called");
        if (!this.AudioAttributesImplBaseParcelizer.compareAndSet(false, true)) {
            return this;
        }
        this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.1Shutdown
            @Override // java.lang.Runnable
            public final void run() {
                ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Entering SHUTDOWN state");
                ManagedChannelImpl.this.WakelockPlusApiCompanion.IsEnabledMessage(ConnectivityState.SHUTDOWN);
            }
        });
        final RealChannel realChannel = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        ManagedChannelImpl.this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.RealChannel.1RealChannelShutdown
            @Override // java.lang.Runnable
            public final void run() {
                if (ManagedChannelImpl.this.INotificationSideChannel_Parcel == null) {
                    if (RealChannel.this.IsEnabledMessageCompanion.get() == ManagedChannelImpl.ICustomTabsCallback) {
                        RealChannel.this.IsEnabledMessageCompanion.set(null);
                    }
                    ManagedChannelImpl.this.MediaBrowserCompatMediaBrowserImplApi211.ColorUtilsCompanion(ManagedChannelImpl.FlutterError);
                }
            }
        });
        this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.1CancelIdleTimer
            @Override // java.lang.Runnable
            public final void run() {
                ManagedChannelImpl.IsEnabledMessageCompanion(ManagedChannelImpl.this, true);
            }
        });
        return this;
    }

    @Override // io.grpc.ManagedChannel
    public final boolean ColorUtils(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.await(j, timeUnit);
    }

    @Override // io.grpc.Channel
    public final <ReqT, RespT> ClientCall<ReqT, RespT> ColorUtils(MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions) {
        return this.ToggleMessage.ColorUtils(methodDescriptor, callOptions);
    }

    @Override // io.grpc.Channel
    public final String FlutterError() {
        return this.ToggleMessage.FlutterError();
    }

    static final class ConfigSelectingClientCall<ReqT, RespT> extends ForwardingClientCall<ReqT, RespT> {
        private final InternalConfigSelector ColorUtils;
        private CallOptions ColorUtilsCompanion;
        private final Executor FlutterError;
        private final Context IsEnabledMessage;
        private final Channel IsEnabledMessageCompanion;
        private ClientCall<ReqT, RespT> Messages_gKt;
        private final MethodDescriptor<ReqT, RespT> WakelockPlusApiCompanion;

        ConfigSelectingClientCall(InternalConfigSelector internalConfigSelector, Channel channel, Executor executor, MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions) {
            this.ColorUtils = internalConfigSelector;
            this.IsEnabledMessageCompanion = channel;
            this.WakelockPlusApiCompanion = methodDescriptor;
            executor = callOptions.Messages_gKt != null ? callOptions.Messages_gKt : executor;
            this.FlutterError = executor;
            CallOptions.Builder builderColorUtilsCompanion = CallOptions.ColorUtilsCompanion(callOptions);
            builderColorUtilsCompanion.ToggleMessage = executor;
            this.ColorUtilsCompanion = CallOptions.Builder.ColorUtilsCompanion(builderColorUtilsCompanion);
            this.IsEnabledMessage = Context.IsEnabledMessage();
        }

        @Override // io.grpc.ForwardingClientCall, io.grpc.ClientCall
        public final void start(final ClientCall.Listener<RespT> listener, Metadata metadata) {
            new PickSubchannelArgsImpl(this.WakelockPlusApiCompanion, metadata, this.ColorUtilsCompanion);
            InternalConfigSelector.Result resultColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
            Status status = resultColorUtilsCompanion.ColorUtilsCompanion;
            if (Status.Code.OK != status.ICustomTabsCallbackStub) {
                final Status statusColorUtilsCompanion = GrpcUtil.ColorUtilsCompanion(status);
                this.FlutterError.execute(new ContextRunnable() { // from class: io.grpc.internal.ManagedChannelImpl.ConfigSelectingClientCall.1CloseInContext
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ConfigSelectingClientCall.this.IsEnabledMessage);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        listener.onClose(statusColorUtilsCompanion, new Metadata());
                    }
                });
                this.Messages_gKt = ManagedChannelImpl._CREATION;
                return;
            }
            ClientInterceptor clientInterceptor = resultColorUtilsCompanion.IsEnabledMessage;
            ManagedChannelServiceConfig.MethodInfo methodInfoIsEnabledMessage = ((ManagedChannelServiceConfig) resultColorUtilsCompanion.ColorUtils).IsEnabledMessage(this.WakelockPlusApiCompanion);
            if (methodInfoIsEnabledMessage != null) {
                this.ColorUtilsCompanion = this.ColorUtilsCompanion.FlutterError(ManagedChannelServiceConfig.MethodInfo.FlutterError, methodInfoIsEnabledMessage);
            }
            if (clientInterceptor != null) {
                this.Messages_gKt = clientInterceptor.ColorUtilsCompanion(this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
            } else {
                this.Messages_gKt = this.IsEnabledMessageCompanion.ColorUtils(this.WakelockPlusApiCompanion, this.ColorUtilsCompanion);
            }
            this.Messages_gKt.start(listener, metadata);
        }

        @Override // io.grpc.ForwardingClientCall, io.grpc.PartialForwardingClientCall, io.grpc.ClientCall
        public final void cancel(@Nullable String str, @Nullable Throwable th) {
            ClientCall<ReqT, RespT> clientCall = this.Messages_gKt;
            if (clientCall != null) {
                clientCall.cancel(str, th);
            }
        }

        @Override // io.grpc.ForwardingClientCall, io.grpc.PartialForwardingClientCall
        public final ClientCall<ReqT, RespT> delegate() {
            return this.Messages_gKt;
        }
    }

    @Override // io.grpc.ManagedChannel
    public final ConnectivityState IsEnabledMessage(boolean z) {
        ConnectivityState connectivityState = this.WakelockPlusApiCompanion.ColorUtilsCompanion;
        if (connectivityState != null) {
            if (z && connectivityState == ConnectivityState.IDLE) {
                this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.1RequestConnection
                    @Override // java.lang.Runnable
                    public final void run() {
                        ManagedChannelImpl.this.ToggleMessage();
                        if (ManagedChannelImpl.this.WakelockPlusApiCodec != null) {
                            LoadBalancer.SubchannelPicker unused = ManagedChannelImpl.this.WakelockPlusApiCodec;
                        }
                        if (ManagedChannelImpl.this.IPostMessageService_Parcel != null) {
                            ManagedChannelImpl.this.IPostMessageService_Parcel.IsEnabledMessageCompanion.FlutterError.IsEnabledMessage();
                        }
                    }
                });
            }
            return connectivityState;
        }
        throw new UnsupportedOperationException("Channel state API is not implemented");
    }

    @Override // io.grpc.ManagedChannel
    public final void IsEnabledMessage(final ConnectivityState connectivityState, final Runnable runnable) {
        this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.1NotifyStateChanged
            @Override // java.lang.Runnable
            public final void run() {
                ConnectivityStateManager connectivityStateManager = ManagedChannelImpl.this.WakelockPlusApiCompanion;
                Runnable runnable2 = runnable;
                Executor executor = ManagedChannelImpl.this.IPostMessageServiceDefault;
                ConnectivityState connectivityState2 = connectivityState;
                Preconditions.checkNotNull(runnable2, "callback");
                Preconditions.checkNotNull(executor, "executor");
                Preconditions.checkNotNull(connectivityState2, "source");
                ConnectivityStateManager.Listener listener = new ConnectivityStateManager.Listener(runnable2, executor);
                if (connectivityStateManager.ColorUtilsCompanion == connectivityState2) {
                    connectivityStateManager.ColorUtils.add(listener);
                } else {
                    listener.IsEnabledMessageCompanion.execute(listener.FlutterError);
                }
            }
        });
    }

    /* JADX INFO: renamed from: io.grpc.internal.ManagedChannelImpl$1ResetConnectBackoff, reason: invalid class name */
    final class C1ResetConnectBackoff implements Runnable {
        final /* synthetic */ ManagedChannelImpl ColorUtilsCompanion;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.ColorUtilsCompanion.AudioAttributesImplBaseParcelizer.get()) {
                return;
            }
            if (this.ColorUtilsCompanion.IconCompatParcelizer != null) {
                SynchronizationContext.ScheduledHandle scheduledHandle = this.ColorUtilsCompanion.IconCompatParcelizer;
                if (!scheduledHandle.IsEnabledMessage.FlutterError && !scheduledHandle.IsEnabledMessage.ColorUtils) {
                    Preconditions.checkState(this.ColorUtilsCompanion.INotificationSideChannelDefault, "name resolver must be started");
                    ManagedChannelImpl.IPostMessageService(this.ColorUtilsCompanion);
                }
            }
            for (final InternalSubchannel internalSubchannel : this.ColorUtilsCompanion.MediaBrowserCompatApi21Impl) {
                internalSubchannel.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.3
                    AnonymousClass3() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion != ConnectivityState.TRANSIENT_FAILURE) {
                            return;
                        }
                        InternalSubchannel.ICustomTabsServiceDefault(InternalSubchannel.this);
                        InternalSubchannel.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "CONNECTING; backoff interrupted");
                        InternalSubchannel.ColorUtils(InternalSubchannel.this, ConnectivityState.CONNECTING);
                        InternalSubchannel.CoroutineDebuggingKt(InternalSubchannel.this);
                    }
                });
            }
            Iterator it = this.ColorUtilsCompanion.read.iterator();
            while (it.hasNext()) {
                final InternalSubchannel internalSubchannel2 = ((OobChannel) it.next()).Messages_gKt;
                internalSubchannel2.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.3
                    AnonymousClass3() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion != ConnectivityState.TRANSIENT_FAILURE) {
                            return;
                        }
                        InternalSubchannel.ICustomTabsServiceDefault(InternalSubchannel.this);
                        InternalSubchannel.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "CONNECTING; backoff interrupted");
                        InternalSubchannel.ColorUtils(InternalSubchannel.this, ConnectivityState.CONNECTING);
                        InternalSubchannel.CoroutineDebuggingKt(InternalSubchannel.this);
                    }
                });
            }
        }
    }

    @Override // io.grpc.ManagedChannel
    public final void ColorUtilsCompanion() {
        this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.1PrepareToLoseNetworkRunnable
            @Override // java.lang.Runnable
            public final void run() {
                if (ManagedChannelImpl.this.AudioAttributesImplBaseParcelizer.get() || ManagedChannelImpl.this.IPostMessageService_Parcel == null) {
                    return;
                }
                ManagedChannelImpl.IsEnabledMessageCompanion(ManagedChannelImpl.this, false);
                ManagedChannelImpl.ColorUtils(ManagedChannelImpl.this);
            }
        });
    }

    final class UncommittedRetriableStreamsRegistry {
        final Object ColorUtils;
        Status FlutterError;
        Collection<ClientStream> IsEnabledMessageCompanion;

        private UncommittedRetriableStreamsRegistry() {
            this.ColorUtils = new Object();
            this.IsEnabledMessageCompanion = new HashSet();
        }

        /* synthetic */ UncommittedRetriableStreamsRegistry(ManagedChannelImpl managedChannelImpl, byte b) {
            this();
        }

        final void ColorUtilsCompanion(Status status) {
            synchronized (this.ColorUtils) {
                if (this.FlutterError != null) {
                    return;
                }
                this.FlutterError = status;
                boolean zIsEmpty = this.IsEnabledMessageCompanion.isEmpty();
                if (zIsEmpty) {
                    ManagedChannelImpl.this.WakelockPlusApi.IsEnabledMessage(status);
                }
            }
        }

        @Nullable
        final Status ColorUtils(RetriableStream<?> retriableStream) {
            synchronized (this.ColorUtils) {
                Status status = this.FlutterError;
                if (status != null) {
                    return status;
                }
                this.IsEnabledMessageCompanion.add(retriableStream);
                return null;
            }
        }
    }

    final class LbHelperImpl extends LoadBalancer.Helper {
        AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer IsEnabledMessageCompanion;

        /* JADX INFO: loaded from: classes10.dex */
        final class DefaultChannelCreds extends ChannelCredentials {
        }

        private LbHelperImpl() {
        }

        /* synthetic */ LbHelperImpl(ManagedChannelImpl managedChannelImpl, byte b) {
            this();
        }

        @Override // io.grpc.LoadBalancer.Helper
        public final /* synthetic */ LoadBalancer.Subchannel IsEnabledMessage(LoadBalancer.CreateSubchannelArgs createSubchannelArgs) {
            Preconditions.checkState(Thread.currentThread() == ManagedChannelImpl.this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            Preconditions.checkState(!ManagedChannelImpl.this.MediaBrowserCompatItemCallback, "Channel is being terminated");
            return ManagedChannelImpl.this.new SubchannelImpl(createSubchannelArgs, this);
        }

        @Override // io.grpc.LoadBalancer.Helper
        public final void FlutterError(final ConnectivityState connectivityState, final LoadBalancer.SubchannelPicker subchannelPicker) {
            Preconditions.checkState(Thread.currentThread() == ManagedChannelImpl.this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            Preconditions.checkNotNull(connectivityState, "newState");
            Preconditions.checkNotNull(subchannelPicker, "newPicker");
            ManagedChannelImpl.this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.LbHelperImpl.1UpdateBalancingState
                @Override // java.lang.Runnable
                public final void run() {
                    LbHelperImpl lbHelperImpl = LbHelperImpl.this;
                    if (lbHelperImpl != ManagedChannelImpl.this.IPostMessageService_Parcel) {
                        return;
                    }
                    ManagedChannelImpl.ColorUtilsCompanion(ManagedChannelImpl.this, subchannelPicker);
                    if (connectivityState != ConnectivityState.SHUTDOWN) {
                        ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Entering {0} state with picker: {1}", connectivityState, subchannelPicker);
                        ManagedChannelImpl.this.WakelockPlusApiCompanion.IsEnabledMessage(connectivityState);
                    }
                }
            });
        }

        @Override // io.grpc.LoadBalancer.Helper
        public final void ColorUtils() {
            Preconditions.checkState(Thread.currentThread() == ManagedChannelImpl.this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            ManagedChannelImpl.this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.LbHelperImpl.1LoadBalancerRefreshNameResolution
                @Override // java.lang.Runnable
                public final void run() {
                    ManagedChannelImpl.IPostMessageService(ManagedChannelImpl.this);
                }
            });
        }

        /* JADX INFO: renamed from: io.grpc.internal.ManagedChannelImpl$LbHelperImpl$1ManagedOobChannelCallback, reason: invalid class name */
        final class C1ManagedOobChannelCallback extends InternalSubchannel.Callback {
            final /* synthetic */ LbHelperImpl ColorUtilsCompanion;
            final /* synthetic */ OobChannel IsEnabledMessage;

            @Override // io.grpc.internal.InternalSubchannel.Callback
            final void IsEnabledMessage(InternalSubchannel internalSubchannel) {
                ManagedChannelImpl.this.read.remove(this.IsEnabledMessage);
                ManagedChannelImpl.this.ICustomTabsService_Parcel.ColorUtilsCompanion.remove(Long.valueOf(internalSubchannel.ColorUtils().ColorUtils));
                OobChannel oobChannel = this.IsEnabledMessage;
                oobChannel.ColorUtils.ColorUtilsCompanion.remove(Long.valueOf(oobChannel.ColorUtils().ColorUtils));
                oobChannel.IsEnabledMessageCompanion.ColorUtilsCompanion(oobChannel.FlutterError);
                oobChannel.ToggleMessage.countDown();
                ManagedChannelImpl.IPostMessageService_Parcel(ManagedChannelImpl.this);
            }

            @Override // io.grpc.internal.InternalSubchannel.Callback
            final void ColorUtils(final ConnectivityStateInfo connectivityStateInfo) {
                ManagedChannelImpl.IsEnabledMessage(ManagedChannelImpl.this, connectivityStateInfo);
                final OobChannel oobChannel = this.IsEnabledMessage;
                ChannelTracer channelTracer = oobChannel.IsEnabledMessage;
                InternalChannelz.ChannelTrace.Event.Builder builder = new InternalChannelz.ChannelTrace.Event.Builder();
                StringBuilder sb = new StringBuilder("Entering ");
                sb.append(connectivityStateInfo.IsEnabledMessageCompanion);
                sb.append(" state");
                builder.FlutterError = sb.toString();
                builder.IsEnabledMessage = InternalChannelz.ChannelTrace.Event.Severity.CT_INFO;
                builder.ColorUtils = Long.valueOf(oobChannel.WakelockPlusApi.ColorUtils());
                channelTracer.ColorUtilsCompanion(builder.ColorUtils());
                int i = OobChannel.AnonymousClass4.ColorUtilsCompanion[connectivityStateInfo.IsEnabledMessageCompanion.ordinal()];
                if (i == 1 || i == 2) {
                    oobChannel.ColorUtilsCompanion.ColorUtils(oobChannel.ToggleMessageCompanion);
                } else if (i == 3) {
                    oobChannel.ColorUtilsCompanion.ColorUtils(new LoadBalancer.SubchannelPicker(connectivityStateInfo) { // from class: io.grpc.internal.OobChannel.1OobErrorPicker
                        final LoadBalancer.PickResult ColorUtilsCompanion;
                        final /* synthetic */ ConnectivityStateInfo IsEnabledMessageCompanion;

                        C1OobErrorPicker(final ConnectivityStateInfo connectivityStateInfo2) {
                            this.IsEnabledMessageCompanion = connectivityStateInfo2;
                            this.ColorUtilsCompanion = LoadBalancer.PickResult.ColorUtilsCompanion(connectivityStateInfo2.ColorUtils);
                        }

                        public final String toString() {
                            return MoreObjects.toStringHelper((Class<?>) C1OobErrorPicker.class).add("errorResult", this.ColorUtilsCompanion).toString();
                        }

                        @Override // io.grpc.LoadBalancer.SubchannelPicker
                        public final LoadBalancer.PickResult ColorUtilsCompanion(LoadBalancer.PickSubchannelArgs pickSubchannelArgs) {
                            return this.ColorUtilsCompanion;
                        }
                    });
                }
            }
        }

        /* JADX INFO: renamed from: io.grpc.internal.ManagedChannelImpl$LbHelperImpl$1AddOobChannel, reason: invalid class name */
        final class C1AddOobChannel implements Runnable {
            final /* synthetic */ OobChannel FlutterError;
            final /* synthetic */ LbHelperImpl IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                if (ManagedChannelImpl.this.MediaBrowserCompatItemCallback) {
                    this.FlutterError.IsEnabledMessageCompanion();
                }
                if (ManagedChannelImpl.this.MediaBrowserCompatCustomActionCallback) {
                    return;
                }
                ManagedChannelImpl.this.read.add(this.FlutterError);
            }
        }

        @Override // io.grpc.LoadBalancer.Helper
        public final SynchronizationContext ColorUtilsCompanion() {
            return ManagedChannelImpl.this.ArtificialStackFrames;
        }

        @Override // io.grpc.LoadBalancer.Helper
        public final ScheduledExecutorService FlutterError() {
            return ManagedChannelImpl.this.AudioAttributesCompatParcelizer;
        }

        @Override // io.grpc.LoadBalancer.Helper
        public final ChannelLogger IsEnabledMessage() {
            return ManagedChannelImpl.this.ToggleMessageCompanion;
        }

        /* JADX INFO: renamed from: io.grpc.internal.ManagedChannelImpl$LbHelperImpl$1ResolvingOobChannelBuilder, reason: invalid class name */
        /* JADX INFO: loaded from: classes10.dex */
        final class C1ResolvingOobChannelBuilder extends ForwardingChannelBuilder<C1ResolvingOobChannelBuilder> {
            final ManagedChannelBuilder<?> FlutterError;

            /* JADX INFO: renamed from: io.grpc.internal.ManagedChannelImpl$LbHelperImpl$1ResolvingOobChannelBuilder$1, reason: invalid class name */
            class AnonymousClass1 implements ManagedChannelImplBuilder.ClientTransportFactoryBuilder {
                final /* synthetic */ ClientTransportFactory ColorUtilsCompanion;

                @Override // io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder
                public final ClientTransportFactory IsEnabledMessage() {
                    return this.ColorUtilsCompanion;
                }
            }

            @Override // io.grpc.ForwardingChannelBuilder
            public final ManagedChannelBuilder<?> IsEnabledMessage() {
                return this.FlutterError;
            }
        }
    }

    final class NameResolverListener extends NameResolver.Listener2 {
        final NameResolver ColorUtils;
        final LbHelperImpl IsEnabledMessageCompanion;

        NameResolverListener(LbHelperImpl lbHelperImpl, NameResolver nameResolver) {
            this.IsEnabledMessageCompanion = (LbHelperImpl) Preconditions.checkNotNull(lbHelperImpl, "helperImpl");
            this.ColorUtils = (NameResolver) Preconditions.checkNotNull(nameResolver, "resolver");
        }

        @Override // io.grpc.NameResolver.Listener2
        public final void FlutterError(final NameResolver.ResolutionResult resolutionResult) {
            ManagedChannelImpl.this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.NameResolverListener.1NamesResolved
                @Override // java.lang.Runnable
                public final void run() {
                    ManagedChannelServiceConfig managedChannelServiceConfig;
                    if (ManagedChannelImpl.this.ITrustedWebActivityService != NameResolverListener.this.ColorUtils) {
                        return;
                    }
                    List<EquivalentAddressGroup> list = resolutionResult.ColorUtils;
                    ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.DEBUG, "Resolved address: {0}, config={1}", list, resolutionResult.IsEnabledMessageCompanion);
                    if (ManagedChannelImpl.this.ITrustedWebActivityCallbackDefault != ResolutionState.SUCCESS) {
                        ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Address resolved: {0}", list);
                        ManagedChannelImpl.this.ITrustedWebActivityCallbackDefault = ResolutionState.SUCCESS;
                    }
                    ManagedChannelImpl.this.ITrustedWebActivityService_Parcel = null;
                    NameResolver.ConfigOrError configOrError = resolutionResult.ColorUtilsCompanion;
                    InternalConfigSelector internalConfigSelector = (InternalConfigSelector) resolutionResult.IsEnabledMessageCompanion.IsEnabledMessage.get(InternalConfigSelector.IsEnabledMessageCompanion);
                    ManagedChannelServiceConfig managedChannelServiceConfig2 = (configOrError == null || configOrError.IsEnabledMessage == null) ? null : (ManagedChannelServiceConfig) configOrError.IsEnabledMessage;
                    Status status = configOrError != null ? configOrError.ColorUtils : null;
                    if (!ManagedChannelImpl.this.ITrustedWebActivityCallback_Parcel) {
                        if (managedChannelServiceConfig2 != null) {
                            ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Service config from name resolver discarded by channel settings");
                        }
                        if (ManagedChannelImpl.this.ICustomTabsServiceStubProxy != null) {
                            managedChannelServiceConfig = ManagedChannelImpl.this.ICustomTabsServiceStubProxy;
                        } else {
                            managedChannelServiceConfig = ManagedChannelImpl.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        }
                        if (internalConfigSelector != null) {
                            ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Config selector from name resolver discarded by channel settings");
                        }
                        ManagedChannelImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(managedChannelServiceConfig.IsEnabledMessage());
                    } else {
                        if (managedChannelServiceConfig2 != null) {
                            if (internalConfigSelector != null) {
                                ManagedChannelImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(internalConfigSelector);
                                if (managedChannelServiceConfig2.IsEnabledMessage() != null) {
                                    ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.DEBUG, "Method configs in service config will be discarded due to presence ofconfig-selector");
                                }
                            } else {
                                ManagedChannelImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(managedChannelServiceConfig2.IsEnabledMessage());
                            }
                        } else if (ManagedChannelImpl.this.ICustomTabsServiceStubProxy != null) {
                            managedChannelServiceConfig2 = ManagedChannelImpl.this.ICustomTabsServiceStubProxy;
                            ManagedChannelImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(managedChannelServiceConfig2.IsEnabledMessage());
                            ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Received no service config, using default service config");
                        } else if (status != null) {
                            if (!ManagedChannelImpl.this.MediaBrowserCompatConnectionCallback) {
                                ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Fallback to error due to invalid first service config without default config");
                                NameResolverListener.this.IsEnabledMessage(configOrError.ColorUtils);
                                return;
                            }
                            managedChannelServiceConfig2 = ManagedChannelImpl.this.IPostMessageServiceStub;
                        } else {
                            managedChannelServiceConfig2 = ManagedChannelImpl.WakelockPlusApiCompanionExternalSyntheticLambda1;
                            ManagedChannelImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(null);
                        }
                        if (!managedChannelServiceConfig2.equals(ManagedChannelImpl.this.IPostMessageServiceStub)) {
                            ChannelLogger channelLogger = ManagedChannelImpl.this.ToggleMessageCompanion;
                            ChannelLogger.ChannelLogLevel channelLogLevel = ChannelLogger.ChannelLogLevel.INFO;
                            Object[] objArr = new Object[1];
                            objArr[0] = managedChannelServiceConfig2 == ManagedChannelImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 ? " to empty" : "";
                            channelLogger.IsEnabledMessageCompanion(channelLogLevel, "Service config changed{0}", objArr);
                            ManagedChannelImpl.this.IPostMessageServiceStub = managedChannelServiceConfig2;
                        }
                        try {
                            ManagedChannelImpl.INotificationSideChannel_Parcel(ManagedChannelImpl.this);
                        } catch (RuntimeException e) {
                            Logger logger = ManagedChannelImpl.IsEnabledMessage;
                            Level level = Level.WARNING;
                            StringBuilder sb = new StringBuilder("[");
                            sb.append(ManagedChannelImpl.this.ColorUtils());
                            sb.append("] Unexpected exception from parsing service config");
                            logger.log(level, sb.toString(), (Throwable) e);
                        }
                        managedChannelServiceConfig = managedChannelServiceConfig2;
                    }
                    Attributes attributes = resolutionResult.IsEnabledMessageCompanion;
                    if (NameResolverListener.this.IsEnabledMessageCompanion == ManagedChannelImpl.this.IPostMessageService_Parcel) {
                        Attributes.Builder builderColorUtils = new Attributes.Builder(attributes, (byte) 0).ColorUtils(InternalConfigSelector.IsEnabledMessageCompanion);
                        Map<String, ?> map = managedChannelServiceConfig.ColorUtilsCompanion;
                        if (map != null) {
                            builderColorUtils.ColorUtilsCompanion(LoadBalancer.ColorUtilsCompanion, map).IsEnabledMessage();
                        }
                        Attributes attributesIsEnabledMessage = builderColorUtils.IsEnabledMessage();
                        AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer autoConfiguredLoadBalancer = NameResolverListener.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
                        LoadBalancer.ResolvedAddresses.Builder builderIsEnabledMessageCompanion = LoadBalancer.ResolvedAddresses.IsEnabledMessageCompanion();
                        builderIsEnabledMessageCompanion.FlutterError = list;
                        builderIsEnabledMessageCompanion.ColorUtilsCompanion = attributesIsEnabledMessage;
                        builderIsEnabledMessageCompanion.IsEnabledMessageCompanion = managedChannelServiceConfig.IsEnabledMessageCompanion;
                        if (autoConfiguredLoadBalancer.IsEnabledMessageCompanion(new LoadBalancer.ResolvedAddresses(builderIsEnabledMessageCompanion.FlutterError, builderIsEnabledMessageCompanion.ColorUtilsCompanion, builderIsEnabledMessageCompanion.IsEnabledMessageCompanion, (byte) 0))) {
                            return;
                        }
                        NameResolverListener.this.ColorUtils();
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ColorUtils() {
            if (ManagedChannelImpl.this.IconCompatParcelizer != null) {
                SynchronizationContext.ScheduledHandle scheduledHandle = ManagedChannelImpl.this.IconCompatParcelizer;
                if (!scheduledHandle.IsEnabledMessage.FlutterError && !scheduledHandle.IsEnabledMessage.ColorUtils) {
                    return;
                }
            }
            if (ManagedChannelImpl.this.ITrustedWebActivityService_Parcel == null) {
                ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
                managedChannelImpl.ITrustedWebActivityService_Parcel = managedChannelImpl.ICustomTabsCallbackDefault.IsEnabledMessageCompanion();
            }
            long jColorUtils = ManagedChannelImpl.this.ITrustedWebActivityService_Parcel.ColorUtils();
            ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.DEBUG, "Scheduling DNS resolution backoff for {0} ns", Long.valueOf(jColorUtils));
            ManagedChannelImpl managedChannelImpl2 = ManagedChannelImpl.this;
            managedChannelImpl2.IconCompatParcelizer = managedChannelImpl2.ArtificialStackFrames.ColorUtils(ManagedChannelImpl.this.new DelayedNameResolverRefresh(), jColorUtils, TimeUnit.NANOSECONDS, ManagedChannelImpl.this.MediaBrowserCompatItemCallbackItemCallbackApi23.IsEnabledMessage());
        }

        static /* synthetic */ void IsEnabledMessage(NameResolverListener nameResolverListener, Status status) {
            ManagedChannelImpl.IsEnabledMessage.log(Level.WARNING, "[{0}] Failed to resolve name. status={1}", new Object[]{ManagedChannelImpl.this.ColorUtils(), status});
            RealChannel realChannel = ManagedChannelImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (realChannel.IsEnabledMessageCompanion.get() == ManagedChannelImpl.ICustomTabsCallback) {
                realChannel.IsEnabledMessage(null);
            }
            if (ManagedChannelImpl.this.ITrustedWebActivityCallbackDefault != ResolutionState.ERROR) {
                ManagedChannelImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.WARNING, "Failed to resolve name: {0}", status);
                ManagedChannelImpl.this.ITrustedWebActivityCallbackDefault = ResolutionState.ERROR;
            }
            if (nameResolverListener.IsEnabledMessageCompanion == ManagedChannelImpl.this.IPostMessageService_Parcel) {
                nameResolverListener.IsEnabledMessageCompanion.IsEnabledMessageCompanion.FlutterError.ColorUtilsCompanion(status);
                nameResolverListener.ColorUtils();
            }
        }

        @Override // io.grpc.NameResolver.Listener2, io.grpc.NameResolver.Listener
        public final void IsEnabledMessage(final Status status) {
            Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "the error status must not be OK");
            ManagedChannelImpl.this.ArtificialStackFrames.execute(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.NameResolverListener.1NameResolverErrorHandler
                @Override // java.lang.Runnable
                public final void run() {
                    NameResolverListener.IsEnabledMessage(NameResolverListener.this, status);
                }
            });
        }
    }

    final class SubchannelImpl extends AbstractSubchannel {
        boolean ColorUtils;
        final LbHelperImpl ColorUtilsCompanion;
        SynchronizationContext.ScheduledHandle FlutterError;
        final LoadBalancer.CreateSubchannelArgs IsEnabledMessage;
        List<EquivalentAddressGroup> IsEnabledMessageCompanion;
        final InternalLogId Messages_gKt;
        boolean ToggleMessage;
        InternalSubchannel ToggleMessageCompanion;
        final ChannelTracer WakelockPlusApi;
        final ChannelLoggerImpl WakelockPlusApiCompanion;

        SubchannelImpl(LoadBalancer.CreateSubchannelArgs createSubchannelArgs, LbHelperImpl lbHelperImpl) {
            Preconditions.checkNotNull(createSubchannelArgs, "args");
            this.IsEnabledMessageCompanion = createSubchannelArgs.IsEnabledMessage;
            if (ManagedChannelImpl.this.CoroutineDebuggingKt != null) {
                List<EquivalentAddressGroup> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(createSubchannelArgs.IsEnabledMessage);
                LoadBalancer.CreateSubchannelArgs.Builder builderColorUtilsCompanion = LoadBalancer.CreateSubchannelArgs.ColorUtilsCompanion();
                List<EquivalentAddressGroup> list = createSubchannelArgs.IsEnabledMessage;
                Preconditions.checkArgument(!list.isEmpty(), "addrs is empty");
                builderColorUtilsCompanion.IsEnabledMessageCompanion = Collections.unmodifiableList(new ArrayList(list));
                builderColorUtilsCompanion.FlutterError = (Attributes) Preconditions.checkNotNull(createSubchannelArgs.FlutterError, "attrs");
                LoadBalancer.CreateSubchannelArgs.Builder builderIsEnabledMessage = LoadBalancer.CreateSubchannelArgs.Builder.IsEnabledMessage(builderColorUtilsCompanion, createSubchannelArgs.IsEnabledMessageCompanion);
                Preconditions.checkArgument(!listIsEnabledMessageCompanion.isEmpty(), "addrs is empty");
                builderIsEnabledMessage.IsEnabledMessageCompanion = Collections.unmodifiableList(new ArrayList(listIsEnabledMessageCompanion));
                createSubchannelArgs = new LoadBalancer.CreateSubchannelArgs(builderIsEnabledMessage.IsEnabledMessageCompanion, builderIsEnabledMessage.FlutterError, builderIsEnabledMessage.ColorUtilsCompanion, (byte) 0);
            }
            this.IsEnabledMessage = createSubchannelArgs;
            this.ColorUtilsCompanion = (LbHelperImpl) Preconditions.checkNotNull(lbHelperImpl, "helper");
            InternalLogId internalLogIdColorUtils = InternalLogId.ColorUtils("Subchannel", ManagedChannelImpl.this.ToggleMessage.FlutterError());
            this.Messages_gKt = internalLogIdColorUtils;
            int i = ManagedChannelImpl.this.ITrustedWebActivityCallbackStubProxy;
            long jColorUtils = ManagedChannelImpl.this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal.ColorUtils();
            StringBuilder sb = new StringBuilder("Subchannel for ");
            sb.append(createSubchannelArgs.IsEnabledMessage);
            ChannelTracer channelTracer = new ChannelTracer(internalLogIdColorUtils, i, jColorUtils, sb.toString());
            this.WakelockPlusApi = channelTracer;
            this.WakelockPlusApiCompanion = new ChannelLoggerImpl(channelTracer, ManagedChannelImpl.this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final void ColorUtilsCompanion(final LoadBalancer.SubchannelStateListener subchannelStateListener) {
            Preconditions.checkState(Thread.currentThread() == ManagedChannelImpl.this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            Preconditions.checkState(!this.ToggleMessage, "already started");
            Preconditions.checkState(!this.ColorUtils, "already shutdown");
            Preconditions.checkState(!ManagedChannelImpl.this.MediaBrowserCompatItemCallback, "Channel is being terminated");
            this.ToggleMessage = true;
            InternalSubchannel internalSubchannel = new InternalSubchannel(this.IsEnabledMessage.IsEnabledMessage, ManagedChannelImpl.this.ToggleMessage.FlutterError(), ManagedChannelImpl.this.MediaBrowserCompatMediaBrowserImpl, ManagedChannelImpl.this.ICustomTabsCallbackDefault, ManagedChannelImpl.this.MediaBrowserCompatItemCallbackItemCallbackApi23, ManagedChannelImpl.this.MediaBrowserCompatItemCallbackItemCallbackApi23.IsEnabledMessage(), ManagedChannelImpl.this.MediaBrowserCompatCallbackHandler, ManagedChannelImpl.this.ArtificialStackFrames, new InternalSubchannel.Callback() { // from class: io.grpc.internal.ManagedChannelImpl.SubchannelImpl.1ManagedInternalSubchannelCallback
                @Override // io.grpc.internal.InternalSubchannel.Callback
                final void IsEnabledMessage(InternalSubchannel internalSubchannel2) {
                    ManagedChannelImpl.this.MediaBrowserCompatApi21Impl.remove(internalSubchannel2);
                    ManagedChannelImpl.this.ICustomTabsService_Parcel.ColorUtilsCompanion.remove(Long.valueOf(internalSubchannel2.ColorUtils().ColorUtils));
                    ManagedChannelImpl.IPostMessageService_Parcel(ManagedChannelImpl.this);
                }

                @Override // io.grpc.internal.InternalSubchannel.Callback
                final void ColorUtils(ConnectivityStateInfo connectivityStateInfo) {
                    Preconditions.checkState(subchannelStateListener != null, "listener is null");
                    subchannelStateListener.IsEnabledMessageCompanion(connectivityStateInfo);
                }

                @Override // io.grpc.internal.InternalSubchannel.Callback
                final void FlutterError(InternalSubchannel internalSubchannel2) {
                    ManagedChannelImpl.this.Messages_gKt.IsEnabledMessageCompanion(internalSubchannel2, true);
                }

                @Override // io.grpc.internal.InternalSubchannel.Callback
                final void ColorUtils(InternalSubchannel internalSubchannel2) {
                    ManagedChannelImpl.this.Messages_gKt.IsEnabledMessageCompanion(internalSubchannel2, false);
                }
            }, ManagedChannelImpl.this.ICustomTabsService_Parcel, ManagedChannelImpl.this.ICustomTabsCallbackStubProxy.FlutterError(), this.WakelockPlusApi, this.Messages_gKt, this.WakelockPlusApiCompanion);
            ChannelTracer channelTracer = ManagedChannelImpl.this.ICustomTabsServiceStub;
            InternalChannelz.ChannelTrace.Event.Builder builder = new InternalChannelz.ChannelTrace.Event.Builder();
            builder.FlutterError = "Child Subchannel started";
            builder.IsEnabledMessage = InternalChannelz.ChannelTrace.Event.Severity.CT_INFO;
            builder.ColorUtils = Long.valueOf(ManagedChannelImpl.this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal.ColorUtils());
            builder.IsEnabledMessageCompanion = internalSubchannel;
            channelTracer.ColorUtilsCompanion(builder.ColorUtils());
            this.ToggleMessageCompanion = internalSubchannel;
            InternalChannelz.ColorUtilsCompanion(ManagedChannelImpl.this.ICustomTabsService_Parcel.ColorUtilsCompanion, internalSubchannel);
            ManagedChannelImpl.this.MediaBrowserCompatApi21Impl.add(internalSubchannel);
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final void WakelockPlusApi() {
            SynchronizationContext.ScheduledHandle scheduledHandle;
            Preconditions.checkState(Thread.currentThread() == ManagedChannelImpl.this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            if (this.ToggleMessageCompanion == null) {
                this.ColorUtils = true;
                return;
            }
            if (!this.ColorUtils) {
                this.ColorUtils = true;
            } else {
                if (!ManagedChannelImpl.this.MediaBrowserCompatItemCallback || (scheduledHandle = this.FlutterError) == null) {
                    return;
                }
                scheduledHandle.IsEnabledMessage.ColorUtils = true;
                scheduledHandle.ColorUtils.cancel(false);
                this.FlutterError = null;
            }
            if (!ManagedChannelImpl.this.MediaBrowserCompatItemCallback) {
                this.FlutterError = ManagedChannelImpl.this.ArtificialStackFrames.ColorUtils(new LogExceptionRunnable(new Runnable() { // from class: io.grpc.internal.ManagedChannelImpl.SubchannelImpl.1ShutdownSubchannel
                    @Override // java.lang.Runnable
                    public final void run() {
                        InternalSubchannel internalSubchannel = SubchannelImpl.this.ToggleMessageCompanion;
                        internalSubchannel.FlutterError.execute(internalSubchannel.new AnonymousClass5(ManagedChannelImpl.ColorUtilsCompanion));
                    }
                }), 5L, TimeUnit.SECONDS, ManagedChannelImpl.this.MediaBrowserCompatItemCallbackItemCallbackApi23.IsEnabledMessage());
            } else {
                InternalSubchannel internalSubchannel = this.ToggleMessageCompanion;
                internalSubchannel.FlutterError.execute(internalSubchannel.new AnonymousClass5(ManagedChannelImpl.FlutterError));
            }
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final void IsEnabledMessage() {
            Preconditions.checkState(Thread.currentThread() == ManagedChannelImpl.this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            Preconditions.checkState(this.ToggleMessage, "not started");
            InternalSubchannel internalSubchannel = this.ToggleMessageCompanion;
            if (internalSubchannel.ColorUtilsCompanion == null) {
                internalSubchannel.FlutterError.execute(internalSubchannel.new AnonymousClass2());
            }
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final List<EquivalentAddressGroup> ColorUtils() {
            Preconditions.checkState(Thread.currentThread() == ManagedChannelImpl.this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            Preconditions.checkState(this.ToggleMessage, "not started");
            return this.IsEnabledMessageCompanion;
        }

        public final String toString() {
            return this.Messages_gKt.toString();
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final Object FlutterError() {
            Preconditions.checkState(this.ToggleMessage, "Subchannel is not started");
            return this.ToggleMessageCompanion;
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final void ColorUtilsCompanion(List<EquivalentAddressGroup> list) {
            Preconditions.checkState(Thread.currentThread() == ManagedChannelImpl.this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            this.IsEnabledMessageCompanion = list;
            if (ManagedChannelImpl.this.CoroutineDebuggingKt != null) {
                list = IsEnabledMessageCompanion(list);
            }
            final InternalSubchannel internalSubchannel = this.ToggleMessageCompanion;
            Preconditions.checkNotNull(list, "newAddressGroups");
            InternalSubchannel.IsEnabledMessage(list, "newAddressGroups contains null entry");
            Preconditions.checkArgument(!list.isEmpty(), "newAddressGroups is empty");
            final List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
            internalSubchannel.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.4
                final /* synthetic */ List FlutterError;

                AnonymousClass4(final List listUnmodifiableList2) {
                    list = listUnmodifiableList2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ManagedClientTransport managedClientTransport;
                    SocketAddress socketAddressFlutterError = InternalSubchannel.this.ToggleMessage.FlutterError();
                    Index index = InternalSubchannel.this.ToggleMessage;
                    index.FlutterError = list;
                    index.ColorUtilsCompanion = 0;
                    index.IsEnabledMessageCompanion = 0;
                    InternalSubchannel.this.IsEnabledMessage = list;
                    if (InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == ConnectivityState.READY || InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == ConnectivityState.CONNECTING) {
                        Index index2 = InternalSubchannel.this.ToggleMessage;
                        int i = 0;
                        while (true) {
                            if (i >= index2.FlutterError.size()) {
                                if (InternalSubchannel.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == ConnectivityState.READY) {
                                    managedClientTransport = InternalSubchannel.this.ColorUtilsCompanion;
                                    InternalSubchannel.this.ColorUtilsCompanion = null;
                                    Index index3 = InternalSubchannel.this.ToggleMessage;
                                    index3.ColorUtilsCompanion = 0;
                                    index3.IsEnabledMessageCompanion = 0;
                                    InternalSubchannel.ColorUtils(InternalSubchannel.this, ConnectivityState.IDLE);
                                } else {
                                    ConnectionClientTransport connectionClientTransport = InternalSubchannel.this.ICustomTabsCallbackDefault;
                                    Status status = Status.CoroutineDebuggingKt;
                                    if (!Objects.equal(status.ICustomTabsServiceDefault, "InternalSubchannel closed pending transport due to address change")) {
                                        status = new Status(status.ICustomTabsCallbackStub, "InternalSubchannel closed pending transport due to address change", status.ICustomTabsCallback);
                                    }
                                    connectionClientTransport.IsEnabledMessage(status);
                                    InternalSubchannel.ColorUtilsCompanion(InternalSubchannel.this);
                                    Index index4 = InternalSubchannel.this.ToggleMessage;
                                    index4.ColorUtilsCompanion = 0;
                                    index4.IsEnabledMessageCompanion = 0;
                                    InternalSubchannel.CoroutineDebuggingKt(InternalSubchannel.this);
                                }
                            } else {
                                int iIndexOf = index2.FlutterError.get(i).ColorUtils.indexOf(socketAddressFlutterError);
                                if (iIndexOf != -1) {
                                    index2.ColorUtilsCompanion = i;
                                    index2.IsEnabledMessageCompanion = iIndexOf;
                                    break;
                                }
                                i++;
                            }
                        }
                        managedClientTransport = null;
                    } else {
                        managedClientTransport = null;
                    }
                    if (managedClientTransport != null) {
                        if (InternalSubchannel.this._CREATION != null) {
                            ManagedClientTransport managedClientTransport2 = InternalSubchannel.this.ICustomTabsCallbackStub;
                            Status status2 = Status.CoroutineDebuggingKt;
                            if (!Objects.equal(status2.ICustomTabsServiceDefault, "InternalSubchannel closed transport early due to address change")) {
                                status2 = new Status(status2.ICustomTabsCallbackStub, "InternalSubchannel closed transport early due to address change", status2.ICustomTabsCallback);
                            }
                            managedClientTransport2.IsEnabledMessage(status2);
                            SynchronizationContext.ScheduledHandle scheduledHandle = InternalSubchannel.this._CREATION;
                            scheduledHandle.IsEnabledMessage.ColorUtils = true;
                            scheduledHandle.ColorUtils.cancel(false);
                            InternalSubchannel.this._CREATION = null;
                            InternalSubchannel.this.ICustomTabsCallbackStub = null;
                        }
                        InternalSubchannel.this.ICustomTabsCallbackStub = managedClientTransport;
                        InternalSubchannel internalSubchannel2 = InternalSubchannel.this;
                        internalSubchannel2._CREATION = internalSubchannel2.FlutterError.ColorUtils(new Runnable() { // from class: io.grpc.internal.InternalSubchannel.4.1
                            AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                ManagedClientTransport managedClientTransport3 = InternalSubchannel.this.ICustomTabsCallbackStub;
                                InternalSubchannel.this._CREATION = null;
                                InternalSubchannel.this.ICustomTabsCallbackStub = null;
                                Status status3 = Status.CoroutineDebuggingKt;
                                if (!Objects.equal(status3.ICustomTabsServiceDefault, "InternalSubchannel closed transport due to address change")) {
                                    status3 = new Status(status3.ICustomTabsCallbackStub, "InternalSubchannel closed transport due to address change", status3.ICustomTabsCallback);
                                }
                                managedClientTransport3.IsEnabledMessage(status3);
                            }
                        }, 5L, TimeUnit.SECONDS, InternalSubchannel.this.ICustomTabsCallback);
                    }
                }

                /* JADX INFO: renamed from: io.grpc.internal.InternalSubchannel$4$1 */
                class AnonymousClass1 implements Runnable {
                    AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ManagedClientTransport managedClientTransport3 = InternalSubchannel.this.ICustomTabsCallbackStub;
                        InternalSubchannel.this._CREATION = null;
                        InternalSubchannel.this.ICustomTabsCallbackStub = null;
                        Status status3 = Status.CoroutineDebuggingKt;
                        if (!Objects.equal(status3.ICustomTabsServiceDefault, "InternalSubchannel closed transport due to address change")) {
                            status3 = new Status(status3.ICustomTabsCallbackStub, "InternalSubchannel closed transport due to address change", status3.ICustomTabsCallback);
                        }
                        managedClientTransport3.IsEnabledMessage(status3);
                    }
                }
            });
        }

        private static List<EquivalentAddressGroup> IsEnabledMessageCompanion(List<EquivalentAddressGroup> list) {
            ArrayList arrayList = new ArrayList();
            for (EquivalentAddressGroup equivalentAddressGroup : list) {
                arrayList.add(new EquivalentAddressGroup(equivalentAddressGroup.ColorUtils, new Attributes.Builder(equivalentAddressGroup.ColorUtilsCompanion, (byte) 0).ColorUtils(EquivalentAddressGroup.IsEnabledMessageCompanion).IsEnabledMessage()));
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // io.grpc.LoadBalancer.Subchannel
        public final Attributes IsEnabledMessageCompanion() {
            return this.IsEnabledMessage.FlutterError;
        }
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("logId", this.ITrustedWebActivityCallbackStub.ColorUtils).add("target", this.MediaBrowserCompatCustomActionResultReceiver).toString();
    }

    final class DelayedTransportListener implements ManagedClientTransport.Listener {
        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void ColorUtils() {
        }

        private DelayedTransportListener() {
        }

        /* synthetic */ DelayedTransportListener(ManagedChannelImpl managedChannelImpl, byte b) {
            this();
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void IsEnabledMessageCompanion(Status status) {
            Preconditions.checkState(ManagedChannelImpl.this.AudioAttributesImplBaseParcelizer.get(), "Channel must have been shut down");
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void IsEnabledMessageCompanion(boolean z) {
            ManagedChannelImpl.this.Messages_gKt.IsEnabledMessageCompanion(ManagedChannelImpl.this.WakelockPlusApi, z);
        }

        @Override // io.grpc.internal.ManagedClientTransport.Listener
        public final void FlutterError() {
            Preconditions.checkState(ManagedChannelImpl.this.AudioAttributesImplBaseParcelizer.get(), "Channel must have been shut down");
            ManagedChannelImpl.IEngagementSignalsCallbackStubProxy(ManagedChannelImpl.this);
            ManagedChannelImpl.this.IsEnabledMessageCompanion(false);
            ManagedChannelImpl.CoroutineDebuggingKt(ManagedChannelImpl.this);
            ManagedChannelImpl.IPostMessageService_Parcel(ManagedChannelImpl.this);
        }
    }

    final class IdleModeStateAggregator extends InUseStateAggregator<Object> {
        private IdleModeStateAggregator() {
        }

        /* synthetic */ IdleModeStateAggregator(ManagedChannelImpl managedChannelImpl, byte b) {
            this();
        }

        @Override // io.grpc.internal.InUseStateAggregator
        protected final void IsEnabledMessage() {
            ManagedChannelImpl.this.ToggleMessage();
        }

        @Override // io.grpc.internal.InUseStateAggregator
        protected final void ColorUtils() {
            if (ManagedChannelImpl.this.AudioAttributesImplBaseParcelizer.get()) {
                return;
            }
            ManagedChannelImpl.INotificationSideChannelStubProxy(ManagedChannelImpl.this);
        }
    }

    static final class ExecutorHolder implements Executor {
        private final ObjectPool<? extends Executor> ColorUtilsCompanion;
        private Executor FlutterError;

        ExecutorHolder(ObjectPool<? extends Executor> objectPool) {
            this.ColorUtilsCompanion = (ObjectPool) Preconditions.checkNotNull(objectPool, "executorPool");
        }

        private Executor ColorUtilsCompanion() {
            Executor executor;
            synchronized (this) {
                if (this.FlutterError == null) {
                    this.FlutterError = (Executor) Preconditions.checkNotNull(this.ColorUtilsCompanion.ColorUtils(), "%s.getObject()", this.FlutterError);
                }
                executor = this.FlutterError;
            }
            return executor;
        }

        final void IsEnabledMessage() {
            synchronized (this) {
                Executor executor = this.FlutterError;
                if (executor != null) {
                    this.ColorUtilsCompanion.ColorUtilsCompanion(executor);
                    this.FlutterError = null;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ColorUtilsCompanion().execute(runnable);
        }
    }

    static final class RestrictedScheduledExecutor implements ScheduledExecutorService {
        final ScheduledExecutorService ColorUtilsCompanion;

        /* synthetic */ RestrictedScheduledExecutor(ScheduledExecutorService scheduledExecutorService, byte b) {
            this(scheduledExecutorService);
        }

        private RestrictedScheduledExecutor(ScheduledExecutorService scheduledExecutorService) {
            this.ColorUtilsCompanion = (ScheduledExecutorService) Preconditions.checkNotNull(scheduledExecutorService, "delegate");
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
            return this.ColorUtilsCompanion.schedule(callable, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.ColorUtilsCompanion.schedule(runnable, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return this.ColorUtilsCompanion.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return this.ColorUtilsCompanion.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.ColorUtilsCompanion.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
            return this.ColorUtilsCompanion.invokeAll(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
            return this.ColorUtilsCompanion.invokeAll(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
            return (T) this.ColorUtilsCompanion.invokeAny(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (T) this.ColorUtilsCompanion.invokeAny(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.ColorUtilsCompanion.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.ColorUtilsCompanion.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> Future<T> submit(Callable<T> callable) {
            return this.ColorUtilsCompanion.submit(callable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final Future<?> submit(Runnable runnable) {
            return this.ColorUtilsCompanion.submit(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> Future<T> submit(Runnable runnable, T t) {
            return this.ColorUtilsCompanion.submit(runnable, t);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.ColorUtilsCompanion.execute(runnable);
        }
    }

    static /* synthetic */ void ColorUtils(ManagedChannelImpl managedChannelImpl) {
        managedChannelImpl.IsEnabledMessageCompanion(true);
        managedChannelImpl.WakelockPlusApi.ColorUtils((LoadBalancer.SubchannelPicker) null);
        managedChannelImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Entering IDLE state");
        managedChannelImpl.WakelockPlusApiCompanion.IsEnabledMessage(ConnectivityState.IDLE);
        InUseStateAggregator<Object> inUseStateAggregator = managedChannelImpl.Messages_gKt;
        Object[] objArr = {managedChannelImpl.write, managedChannelImpl.WakelockPlusApi};
        for (int i = 0; i < 2; i++) {
            if (inUseStateAggregator.IsEnabledMessageCompanion.contains(objArr[i])) {
                managedChannelImpl.ToggleMessage();
                return;
            }
        }
    }

    static /* synthetic */ Executor ColorUtils(ManagedChannelImpl managedChannelImpl, CallOptions callOptions) {
        Executor executor = callOptions.Messages_gKt;
        return executor == null ? managedChannelImpl.IPostMessageServiceDefault : executor;
    }

    static /* synthetic */ void IsEnabledMessage(ManagedChannelImpl managedChannelImpl, ConnectivityStateInfo connectivityStateInfo) {
        if (connectivityStateInfo.IsEnabledMessageCompanion == ConnectivityState.TRANSIENT_FAILURE || connectivityStateInfo.IsEnabledMessageCompanion == ConnectivityState.IDLE) {
            Preconditions.checkState(Thread.currentThread() == managedChannelImpl.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            managedChannelImpl.WakelockPlusApiCompanion();
            Preconditions.checkState(Thread.currentThread() == managedChannelImpl.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
            if (managedChannelImpl.INotificationSideChannelDefault) {
                managedChannelImpl.ITrustedWebActivityService.FlutterError();
            }
        }
    }

    private void WakelockPlusApiCompanion() {
        Preconditions.checkState(Thread.currentThread() == this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        SynchronizationContext.ScheduledHandle scheduledHandle = this.IconCompatParcelizer;
        if (scheduledHandle != null) {
            scheduledHandle.IsEnabledMessage.ColorUtils = true;
            scheduledHandle.ColorUtils.cancel(false);
            this.IconCompatParcelizer = null;
            this.ITrustedWebActivityService_Parcel = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void IsEnabledMessageCompanion(boolean z) {
        Preconditions.checkState(Thread.currentThread() == this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        if (z) {
            Preconditions.checkState(this.INotificationSideChannelDefault, "nameResolver is not started");
            Preconditions.checkState(this.IPostMessageService_Parcel != null, "lbHelper is null");
        }
        if (this.ITrustedWebActivityService != null) {
            WakelockPlusApiCompanion();
            this.ITrustedWebActivityService.IsEnabledMessage();
            this.INotificationSideChannelDefault = false;
            if (z) {
                String str = this.MediaBrowserCompatCustomActionResultReceiver;
                String str2 = this.CoroutineDebuggingKt;
                NameResolver nameResolverColorUtils = ColorUtils(str, this.ITrustedWebActivityServiceStubProxy, this.ITrustedWebActivityServiceDefault);
                if (str2 != null) {
                    nameResolverColorUtils = new AnonymousClass3(nameResolverColorUtils, str2);
                }
                this.ITrustedWebActivityService = nameResolverColorUtils;
            } else {
                this.ITrustedWebActivityService = null;
            }
        }
        LbHelperImpl lbHelperImpl = this.IPostMessageService_Parcel;
        if (lbHelperImpl != null) {
            AutoConfiguredLoadBalancerFactory.AutoConfiguredLoadBalancer autoConfiguredLoadBalancer = lbHelperImpl.IsEnabledMessageCompanion;
            autoConfiguredLoadBalancer.FlutterError.IsEnabledMessageCompanion();
            autoConfiguredLoadBalancer.FlutterError = null;
            this.IPostMessageService_Parcel = null;
        }
        this.WakelockPlusApiCodec = null;
    }

    final void ToggleMessage() {
        byte b = 0;
        Preconditions.checkState(Thread.currentThread() == this.ArtificialStackFrames.ColorUtilsCompanion.get(), "Not called from the SynchronizationContext");
        if (this.AudioAttributesImplBaseParcelizer.get() || this.WakelockPlusApiCompanioncodec2) {
            return;
        }
        if (!this.Messages_gKt.IsEnabledMessageCompanion.isEmpty()) {
            FlutterError(false);
        } else {
            long j = this.IEngagementSignalsCallbackStub;
            if (j != -1) {
                this.ITrustedWebActivityCallback.FlutterError(j, TimeUnit.MILLISECONDS);
            }
        }
        if (this.IPostMessageService_Parcel != null) {
            return;
        }
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(ChannelLogger.ChannelLogLevel.INFO, "Exiting idle mode");
        LbHelperImpl lbHelperImpl = new LbHelperImpl(this, b);
        lbHelperImpl.IsEnabledMessageCompanion = this.IPostMessageServiceStubProxy.new AutoConfiguredLoadBalancer(lbHelperImpl);
        this.IPostMessageService_Parcel = lbHelperImpl;
        this.ITrustedWebActivityService.IsEnabledMessageCompanion(new NameResolverListener(lbHelperImpl, this.ITrustedWebActivityService));
        this.INotificationSideChannelDefault = true;
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        return this.ITrustedWebActivityCallbackStub;
    }
}
