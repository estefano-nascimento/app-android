package androidx.media3.exoplayer.source;

import android.util.SparseArray;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.source.SampleDataQueue;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.extractor.TrackOutput;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class SampleQueue implements TrackOutput {
    private boolean ArtificialStackFrames;
    private int ColorUtilsCompanion;
    private int CoroutineDebuggingKt;
    private DrmSession FlutterError;
    private boolean ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private long ICustomTabsCallback_Parcel;
    private Format ICustomTabsServiceStubProxy;
    private boolean ICustomTabsService_Parcel;
    private Format IEngagementSignalsCallback;
    private UpstreamFormatChangedListener IEngagementSignalsCallbackDefault;
    private long IEngagementSignalsCallbackStubProxy;
    private final DrmSessionEventListener.EventDispatcher Messages_gKt;
    private final DrmSessionManager ToggleMessage;
    private Format ToggleMessageCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;
    private final SampleDataQueue _CREATION;
    private final SampleExtrasHolder WakelockPlusApiCompanion = new SampleExtrasHolder();
    private int IsEnabledMessageCompanion = 1000;
    private long[] ICustomTabsServiceDefault = new long[1000];
    private long[] _BOUNDARY = new long[1000];
    private long[] ICustomTabsServiceStub = new long[1000];
    private int[] WakelockPlusApi = new int[1000];
    private int[] ICustomTabsService = new int[1000];
    private TrackOutput.CryptoData[] ColorUtils = new TrackOutput.CryptoData[1000];
    private final SpannedData<SharedSampleMetadata> ICustomTabsCallbackStub = new SpannedData<>(new Consumer() { // from class: androidx.media3.exoplayer.source.SampleQueue$$ExternalSyntheticLambda0
        @Override // androidx.media3.common.util.Consumer
        public final void FlutterError(Object obj) {
            ((SampleQueue.SharedSampleMetadata) obj).IsEnabledMessage.ColorUtilsCompanion();
        }
    });
    private long ICustomTabsCallbackStubProxy = Long.MIN_VALUE;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0 = Long.MIN_VALUE;
    private long WakelockPlusApiCodec = Long.MIN_VALUE;
    private boolean IEngagementSignalsCallback_Parcel = true;
    private boolean IPostMessageServiceDefault = true;
    private boolean IsEnabledMessage = true;

    public interface UpstreamFormatChangedListener {
        void ToggleMessage();
    }

    public static SampleQueue ColorUtils(Allocator allocator) {
        return new SampleQueue(allocator, null, null);
    }

    public static SampleQueue IsEnabledMessageCompanion(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        return new SampleQueue(allocator, (DrmSessionManager) Assertions.FlutterError(drmSessionManager), (DrmSessionEventListener.EventDispatcher) Assertions.FlutterError(eventDispatcher));
    }

    public SampleQueue(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        this.ToggleMessage = drmSessionManager;
        this.Messages_gKt = eventDispatcher;
        this._CREATION = new SampleDataQueue(allocator);
    }

    public void CoroutineDebuggingKt() {
        ColorUtils(true);
        ICustomTabsCallbackStubProxy();
    }

    public final void ICustomTabsCallback() {
        ColorUtils(false);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void ColorUtils(boolean z) {
        SampleDataQueue sampleDataQueue = this._CREATION;
        sampleDataQueue.IsEnabledMessageCompanion(sampleDataQueue.FlutterError);
        sampleDataQueue.FlutterError.IsEnabledMessage(0L, sampleDataQueue.IsEnabledMessageCompanion);
        SampleDataQueue.AllocationNode allocationNode = sampleDataQueue.FlutterError;
        sampleDataQueue.ColorUtilsCompanion = allocationNode;
        sampleDataQueue.ToggleMessage = allocationNode;
        sampleDataQueue.WakelockPlusApiCompanion = 0L;
        sampleDataQueue.IsEnabledMessage.IsEnabledMessage();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.ColorUtilsCompanion = 0;
        this.CoroutineDebuggingKt = 0;
        this.ICustomTabsCallbackDefault = 0;
        this.IPostMessageServiceDefault = true;
        this.ICustomTabsCallbackStubProxy = Long.MIN_VALUE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Long.MIN_VALUE;
        this.WakelockPlusApiCodec = Long.MIN_VALUE;
        this.ArtificialStackFrames = false;
        SpannedData<SharedSampleMetadata> spannedData = this.ICustomTabsCallbackStub;
        for (int i = 0; i < spannedData.ColorUtilsCompanion.size(); i++) {
            spannedData.IsEnabledMessageCompanion.FlutterError((V) spannedData.ColorUtilsCompanion.valueAt(i));
        }
        spannedData.ColorUtils = -1;
        spannedData.ColorUtilsCompanion.clear();
        if (z) {
            this.IEngagementSignalsCallback = null;
            this.ICustomTabsServiceStubProxy = null;
            this.IEngagementSignalsCallback_Parcel = true;
            this.IsEnabledMessage = true;
        }
    }

    public final void IsEnabledMessageCompanion(int i) {
        SampleDataQueue sampleDataQueue = this._CREATION;
        long jIsEnabledMessage = IsEnabledMessage(i);
        Assertions.ColorUtilsCompanion(jIsEnabledMessage <= sampleDataQueue.WakelockPlusApiCompanion);
        sampleDataQueue.WakelockPlusApiCompanion = jIsEnabledMessage;
        if (jIsEnabledMessage == 0 || jIsEnabledMessage == sampleDataQueue.FlutterError.FlutterError) {
            sampleDataQueue.IsEnabledMessageCompanion(sampleDataQueue.FlutterError);
            SampleDataQueue.AllocationNode allocationNode = new SampleDataQueue.AllocationNode(sampleDataQueue.WakelockPlusApiCompanion, sampleDataQueue.IsEnabledMessageCompanion);
            sampleDataQueue.FlutterError = allocationNode;
            sampleDataQueue.ColorUtilsCompanion = allocationNode;
            sampleDataQueue.ToggleMessage = allocationNode;
            return;
        }
        SampleDataQueue.AllocationNode allocationNode2 = sampleDataQueue.FlutterError;
        while (sampleDataQueue.WakelockPlusApiCompanion > allocationNode2.IsEnabledMessageCompanion) {
            allocationNode2 = allocationNode2.ColorUtils;
        }
        SampleDataQueue.AllocationNode allocationNode3 = (SampleDataQueue.AllocationNode) Assertions.FlutterError(allocationNode2.ColorUtils);
        sampleDataQueue.IsEnabledMessageCompanion(allocationNode3);
        allocationNode2.ColorUtils = new SampleDataQueue.AllocationNode(allocationNode2.IsEnabledMessageCompanion, sampleDataQueue.IsEnabledMessageCompanion);
        sampleDataQueue.ToggleMessage = sampleDataQueue.WakelockPlusApiCompanion == allocationNode2.IsEnabledMessageCompanion ? allocationNode2.ColorUtils : allocationNode2;
        if (sampleDataQueue.ColorUtilsCompanion == allocationNode3) {
            sampleDataQueue.ColorUtilsCompanion = allocationNode2.ColorUtils;
        }
    }

    public void ArtificialStackFrames() {
        ColorUtils();
        ICustomTabsCallbackStubProxy();
    }

    public void WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException {
        DrmSession drmSession = this.FlutterError;
        if (drmSession != null && drmSession.ToggleMessage() == 1) {
            throw ((DrmSession.DrmSessionException) Assertions.FlutterError(this.FlutterError.ColorUtils()));
        }
    }

    public final long WakelockPlusApiCompanionExternalSyntheticLambda0() {
        long j;
        synchronized (this) {
            j = _CREATION() ? this.ICustomTabsServiceDefault[ToggleMessage(this.ICustomTabsCallbackDefault)] : this.IEngagementSignalsCallbackStubProxy;
        }
        return j;
    }

    public final Format Messages_gKt() {
        Format format;
        synchronized (this) {
            format = this.IEngagementSignalsCallback_Parcel ? null : this.ICustomTabsServiceStubProxy;
        }
        return format;
    }

    public final long WakelockPlusApi() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCodec;
        }
        return j;
    }

    public final long ToggleMessageCompanion() {
        long jMax;
        synchronized (this) {
            jMax = Math.max(this.WakelockPlusApiCompanionExternalSyntheticLambda0, Messages_gKt(this.ICustomTabsCallbackDefault));
        }
        return jMax;
    }

    public final boolean WakelockPlusApiCodec() {
        boolean z;
        synchronized (this) {
            z = this.ArtificialStackFrames;
        }
        return z;
    }

    public final long IsEnabledMessage() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0 ? Long.MIN_VALUE : this.ICustomTabsServiceStub[this.CoroutineDebuggingKt];
        }
        return j;
    }

    public boolean IsEnabledMessage(boolean z) {
        Format format;
        synchronized (this) {
            boolean z2 = true;
            if (_CREATION()) {
                if (this.ICustomTabsCallbackStub.ColorUtilsCompanion(ToggleMessage()).ColorUtilsCompanion != this.ToggleMessageCompanion) {
                    return true;
                }
                return ToggleMessageCompanion(ToggleMessage(this.ICustomTabsCallbackDefault));
            }
            if (!z && !this.ArtificialStackFrames && ((format = this.ICustomTabsServiceStubProxy) == null || format == this.ToggleMessageCompanion)) {
                z2 = false;
            }
            return z2;
        }
    }

    public int FlutterError(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i, boolean z) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(formatHolder, decoderInputBuffer, (i & 2) != 0, z, this.WakelockPlusApiCompanion);
        if (iIsEnabledMessageCompanion == -4 && (decoderInputBuffer.IsEnabledMessage & 4) != 4) {
            boolean z2 = (i & 1) != 0;
            if ((i & 4) == 0) {
                if (z2) {
                    SampleDataQueue sampleDataQueue = this._CREATION;
                    SampleDataQueue.IsEnabledMessageCompanion(sampleDataQueue.ColorUtilsCompanion, decoderInputBuffer, this.WakelockPlusApiCompanion, sampleDataQueue.ColorUtils);
                } else {
                    SampleDataQueue sampleDataQueue2 = this._CREATION;
                    sampleDataQueue2.ColorUtilsCompanion = SampleDataQueue.IsEnabledMessageCompanion(sampleDataQueue2.ColorUtilsCompanion, decoderInputBuffer, this.WakelockPlusApiCompanion, sampleDataQueue2.ColorUtils);
                }
            }
            if (!z2) {
                this.ICustomTabsCallbackDefault++;
            }
        }
        return iIsEnabledMessageCompanion;
    }

    public final boolean ColorUtilsCompanion(int i) {
        synchronized (this) {
            ICustomTabsCallbackStub();
            int i2 = this.ColorUtilsCompanion;
            if (i >= i2 && i <= this.WakelockPlusApiCompanionExternalSyntheticLambda1 + i2) {
                this.ICustomTabsCallbackStubProxy = Long.MIN_VALUE;
                this.ICustomTabsCallbackDefault = i - i2;
                return true;
            }
            return false;
        }
    }

    public final boolean IsEnabledMessage(long j, boolean z) {
        int iIsEnabledMessageCompanion;
        synchronized (this) {
            ICustomTabsCallbackStub();
            int iToggleMessage = ToggleMessage(this.ICustomTabsCallbackDefault);
            if (!_CREATION() || j < this.ICustomTabsServiceStub[iToggleMessage] || (j > this.WakelockPlusApiCodec && !z)) {
                return false;
            }
            if (this.IsEnabledMessage) {
                iIsEnabledMessageCompanion = ColorUtilsCompanion(iToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1 - this.ICustomTabsCallbackDefault, j, z);
            } else {
                iIsEnabledMessageCompanion = IsEnabledMessageCompanion(iToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1 - this.ICustomTabsCallbackDefault, j, true);
            }
            if (iIsEnabledMessageCompanion == -1) {
                return false;
            }
            this.ICustomTabsCallbackStubProxy = j;
            this.ICustomTabsCallbackDefault += iIsEnabledMessageCompanion;
            return true;
        }
    }

    public final int ColorUtilsCompanion(long j, boolean z) {
        synchronized (this) {
            int iToggleMessage = ToggleMessage(this.ICustomTabsCallbackDefault);
            if (_CREATION() && j >= this.ICustomTabsServiceStub[iToggleMessage]) {
                if (j > this.WakelockPlusApiCodec && z) {
                    return this.WakelockPlusApiCompanionExternalSyntheticLambda1 - this.ICustomTabsCallbackDefault;
                }
                int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(iToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1 - this.ICustomTabsCallbackDefault, j, true);
                if (iIsEnabledMessageCompanion == -1) {
                    return 0;
                }
                return iIsEnabledMessageCompanion;
            }
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto Le
            int r0 = r2.ICustomTabsCallbackDefault     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            int r1 = r2.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> Lc
            if (r0 > r1) goto Le
            r0 = 1
            goto Lf
        Lc:
            r3 = move-exception
            goto L19
        Le:
            r0 = 0
        Lf:
            androidx.media3.common.util.Assertions.ColorUtilsCompanion(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.ICustomTabsCallbackDefault     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.ICustomTabsCallbackDefault = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.SampleQueue.ColorUtils(int):void");
    }

    public final void ColorUtilsCompanion(long j, boolean z, boolean z2) {
        this._CREATION.ColorUtils(IsEnabledMessage(j, z, z2));
    }

    public final void ColorUtilsCompanion() {
        this._CREATION.ColorUtils(FlutterError());
    }

    public final void ColorUtils() {
        this._CREATION.ColorUtils(_BOUNDARY());
    }

    public final void FlutterError(long j) {
        if (this.ICustomTabsCallback_Parcel != j) {
            this.ICustomTabsCallback_Parcel = j;
            WakelockPlusApiCompanioncodec2();
        }
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void ColorUtilsCompanion(Format format) {
        Format formatIsEnabledMessageCompanion = IsEnabledMessageCompanion(format);
        this.ICustomTabsService_Parcel = false;
        this.IEngagementSignalsCallback = format;
        boolean zColorUtils = ColorUtils(formatIsEnabledMessageCompanion);
        UpstreamFormatChangedListener upstreamFormatChangedListener = this.IEngagementSignalsCallbackDefault;
        if (upstreamFormatChangedListener == null || !zColorUtils) {
            return;
        }
        upstreamFormatChangedListener.ToggleMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0051  */
    @Override // androidx.media3.extractor.TrackOutput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ColorUtilsCompanion(long r12, int r14, int r15, int r16, androidx.media3.extractor.TrackOutput.CryptoData r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.ICustomTabsService_Parcel
            if (r0 == 0) goto L10
            androidx.media3.common.Format r0 = r8.IEngagementSignalsCallback
            java.lang.Object r0 = androidx.media3.common.util.Assertions.IsEnabledMessageCompanion(r0)
            androidx.media3.common.Format r0 = (androidx.media3.common.Format) r0
            r11.ColorUtilsCompanion(r0)
        L10:
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            r3 = r2
            goto L19
        L18:
            r3 = r1
        L19:
            boolean r4 = r8.IPostMessageServiceDefault
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.IPostMessageServiceDefault = r1
        L22:
            long r4 = r8.ICustomTabsCallback_Parcel
            long r4 = r4 + r12
            boolean r6 = r8.IsEnabledMessage
            if (r6 == 0) goto L51
            long r6 = r8.ICustomTabsCallbackStubProxy
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 >= 0) goto L30
            return
        L30:
            if (r0 != 0) goto L51
            boolean r0 = r8.WakelockPlusApiCompanioncodec2
            if (r0 != 0) goto L4d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r0.<init>(r6)
            androidx.media3.common.Format r6 = r8.ICustomTabsServiceStubProxy
            r0.append(r6)
            java.lang.String r6 = "SampleQueue"
            java.lang.String r0 = r0.toString()
            androidx.media3.common.util.Log.ColorUtils(r6, r0)
            r8.WakelockPlusApiCompanioncodec2 = r2
        L4d:
            r0 = r14 | 1
            r6 = r0
            goto L52
        L51:
            r6 = r14
        L52:
            boolean r0 = r8.ICustomTabsCallback
            if (r0 == 0) goto L62
            if (r3 == 0) goto L61
            boolean r0 = r11.ColorUtilsCompanion(r4)
            if (r0 == 0) goto L61
            r8.ICustomTabsCallback = r1
            goto L62
        L61:
            return
        L62:
            androidx.media3.exoplayer.source.SampleDataQueue r0 = r8._CREATION
            long r0 = r0.WakelockPlusApiCompanion
            r7 = r15
            long r2 = (long) r7
            r9 = r16
            long r9 = (long) r9
            long r0 = r0 - r2
            long r9 = r0 - r9
            r0 = r11
            r1 = r4
            r3 = r6
            r4 = r9
            r6 = r15
            r7 = r17
            r0.IsEnabledMessageCompanion(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.SampleQueue.ColorUtilsCompanion(long, int, int, int, androidx.media3.extractor.TrackOutput$CryptoData):void");
    }

    public Format IsEnabledMessageCompanion(Format format) {
        if (this.ICustomTabsCallback_Parcel == 0 || format.MediaBrowserCompat == Long.MAX_VALUE) {
            return format;
        }
        Format.Builder builder = new Format.Builder(format, (byte) 0);
        builder.IPostMessageService = format.MediaBrowserCompat + this.ICustomTabsCallback_Parcel;
        return new Format(builder, (byte) 0);
    }

    private int IsEnabledMessageCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, SampleExtrasHolder sampleExtrasHolder) {
        synchronized (this) {
            decoderInputBuffer.ToggleMessageCompanion = false;
            if (_CREATION()) {
                Format format = this.ICustomTabsCallbackStub.ColorUtilsCompanion(ToggleMessage()).ColorUtilsCompanion;
                if (!z && format == this.ToggleMessageCompanion) {
                    int iToggleMessage = ToggleMessage(this.ICustomTabsCallbackDefault);
                    if (!ToggleMessageCompanion(iToggleMessage)) {
                        decoderInputBuffer.ToggleMessageCompanion = true;
                        return -3;
                    }
                    decoderInputBuffer.IsEnabledMessage = this.WakelockPlusApi[iToggleMessage];
                    if (this.ICustomTabsCallbackDefault == this.WakelockPlusApiCompanionExternalSyntheticLambda1 - 1 && (z2 || this.ArtificialStackFrames)) {
                        decoderInputBuffer.IsEnabledMessage |= 536870912;
                    }
                    decoderInputBuffer.ToggleMessage = this.ICustomTabsServiceStub[iToggleMessage];
                    sampleExtrasHolder.IsEnabledMessageCompanion = this.ICustomTabsService[iToggleMessage];
                    sampleExtrasHolder.FlutterError = this._BOUNDARY[iToggleMessage];
                    sampleExtrasHolder.ColorUtilsCompanion = this.ColorUtils[iToggleMessage];
                    return -4;
                }
                ColorUtils(format, formatHolder);
                return -5;
            }
            if (!z2 && !this.ArtificialStackFrames) {
                Format format2 = this.ICustomTabsServiceStubProxy;
                if (format2 == null || (!z && format2 == this.ToggleMessageCompanion)) {
                    return -3;
                }
                ColorUtils((Format) Assertions.FlutterError(format2), formatHolder);
                return -5;
            }
            decoderInputBuffer.IsEnabledMessage = 4;
            decoderInputBuffer.ToggleMessage = Long.MIN_VALUE;
            return -4;
        }
    }

    private boolean ColorUtils(Format format) {
        synchronized (this) {
            this.IEngagementSignalsCallback_Parcel = false;
            if (Util.IsEnabledMessageCompanion(format, this.ICustomTabsServiceStubProxy)) {
                return false;
            }
            if (this.ICustomTabsCallbackStub.ColorUtilsCompanion.size() != 0) {
                SparseArray<SharedSampleMetadata> sparseArray = this.ICustomTabsCallbackStub.ColorUtilsCompanion;
                if (sparseArray.valueAt(sparseArray.size() - 1).ColorUtilsCompanion.equals(format)) {
                    SparseArray<SharedSampleMetadata> sparseArray2 = this.ICustomTabsCallbackStub.ColorUtilsCompanion;
                    format = sparseArray2.valueAt(sparseArray2.size() - 1).ColorUtilsCompanion;
                }
            }
            this.ICustomTabsServiceStubProxy = format;
            this.IsEnabledMessage &= MimeTypes.IsEnabledMessageCompanion(this.ICustomTabsServiceStubProxy.MediaBrowserCompatApi21Impl, this.ICustomTabsServiceStubProxy.IPostMessageServiceStub);
            this.WakelockPlusApiCompanioncodec2 = false;
            return true;
        }
    }

    private long IsEnabledMessage(long j, boolean z, boolean z2) {
        int i;
        synchronized (this) {
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i2 != 0) {
                long[] jArr = this.ICustomTabsServiceStub;
                int i3 = this.CoroutineDebuggingKt;
                if (j >= jArr[i3]) {
                    if (z2 && (i = this.ICustomTabsCallbackDefault) != i2) {
                        i2 = i + 1;
                    }
                    int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i3, i2, j, z);
                    if (iIsEnabledMessageCompanion == -1) {
                        return -1L;
                    }
                    return FlutterError(iIsEnabledMessageCompanion);
                }
            }
            return -1L;
        }
    }

    public long FlutterError() {
        synchronized (this) {
            int i = this.ICustomTabsCallbackDefault;
            if (i == 0) {
                return -1L;
            }
            return FlutterError(i);
        }
    }

    private long _BOUNDARY() {
        synchronized (this) {
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i == 0) {
                return -1L;
            }
            return FlutterError(i);
        }
    }

    private void ICustomTabsCallbackStubProxy() {
        DrmSession drmSession = this.FlutterError;
        if (drmSession != null) {
            drmSession.IsEnabledMessageCompanion(this.Messages_gKt);
            this.FlutterError = null;
            this.ToggleMessageCompanion = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00e6 A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #0 {, blocks: (B:53:0x0001, B:55:0x0007, B:59:0x001d, B:60:0x0020, B:64:0x0028, B:69:0x0076, B:71:0x0082, B:73:0x008b, B:75:0x009b, B:79:0x00a6, B:80:0x00ab, B:82:0x00b3, B:86:0x00c3, B:88:0x00c8, B:89:0x00d8, B:90:0x00dd, B:92:0x00e6, B:72:0x0089, B:67:0x005d), top: B:98:0x0001 }] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessageCompanion(long r9, int r11, long r12, int r14, androidx.media3.extractor.TrackOutput.CryptoData r15) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.SampleQueue.IsEnabledMessageCompanion(long, int, long, int, androidx.media3.extractor.TrackOutput$CryptoData):void");
    }

    private boolean ColorUtilsCompanion(long j) {
        synchronized (this) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0) {
                return j > this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            if (ToggleMessageCompanion() >= j) {
                return false;
            }
            IsEnabledMessage(this.ColorUtilsCompanion + IsEnabledMessageCompanion(j));
            return true;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private long IsEnabledMessage(int i) {
        int iWakelockPlusApiCompanion = WakelockPlusApiCompanion() - i;
        boolean z = false;
        Assertions.ColorUtilsCompanion(iWakelockPlusApiCompanion >= 0 && iWakelockPlusApiCompanion <= this.WakelockPlusApiCompanionExternalSyntheticLambda1 - this.ICustomTabsCallbackDefault);
        int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1 - iWakelockPlusApiCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
        this.WakelockPlusApiCodec = Math.max(this.WakelockPlusApiCompanionExternalSyntheticLambda0, Messages_gKt(i2));
        if (iWakelockPlusApiCompanion == 0 && this.ArtificialStackFrames) {
            z = true;
        }
        this.ArtificialStackFrames = z;
        SpannedData<SharedSampleMetadata> spannedData = this.ICustomTabsCallbackStub;
        for (int size = spannedData.ColorUtilsCompanion.size() - 1; size >= 0 && i < spannedData.ColorUtilsCompanion.keyAt(size); size--) {
            spannedData.IsEnabledMessageCompanion.FlutterError((V) spannedData.ColorUtilsCompanion.valueAt(size));
            spannedData.ColorUtilsCompanion.removeAt(size);
        }
        spannedData.ColorUtils = spannedData.ColorUtilsCompanion.size() > 0 ? Math.min(spannedData.ColorUtils, spannedData.ColorUtilsCompanion.size() - 1) : -1;
        int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i3 == 0) {
            return 0L;
        }
        int iToggleMessage = ToggleMessage(i3 - 1);
        return this._BOUNDARY[iToggleMessage] + ((long) this.ICustomTabsService[iToggleMessage]);
    }

    private void ColorUtils(Format format, FormatHolder formatHolder) {
        Format format2;
        Format format3 = this.ToggleMessageCompanion;
        boolean z = format3 == null;
        DrmInitData drmInitData = format3 == null ? null : format3.ITrustedWebActivityService;
        this.ToggleMessageCompanion = format;
        DrmInitData drmInitData2 = format.ITrustedWebActivityService;
        DrmSessionManager drmSessionManager = this.ToggleMessage;
        if (drmSessionManager != null) {
            int iIsEnabledMessage = drmSessionManager.IsEnabledMessage(format);
            Format.Builder builder = new Format.Builder(format, (byte) 0);
            builder.ToggleMessageCompanion = iIsEnabledMessage;
            format2 = new Format(builder, (byte) 0);
        } else {
            format2 = format;
        }
        formatHolder.IsEnabledMessageCompanion = format2;
        formatHolder.ColorUtilsCompanion = this.FlutterError;
        if (this.ToggleMessage == null) {
            return;
        }
        if (z || !Util.IsEnabledMessageCompanion(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.FlutterError;
            DrmSession drmSessionColorUtilsCompanion = this.ToggleMessage.ColorUtilsCompanion(this.Messages_gKt, format);
            this.FlutterError = drmSessionColorUtilsCompanion;
            formatHolder.ColorUtilsCompanion = drmSessionColorUtilsCompanion;
            if (drmSession != null) {
                drmSession.IsEnabledMessageCompanion(this.Messages_gKt);
            }
        }
    }

    private boolean ToggleMessageCompanion(int i) {
        DrmSession drmSession = this.FlutterError;
        return drmSession == null || drmSession.ToggleMessage() == 4 || ((this.WakelockPlusApi[i] & 1073741824) == 0 && this.FlutterError.WakelockPlusApiCompanion());
    }

    private int IsEnabledMessageCompanion(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.ICustomTabsServiceStub[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.WakelockPlusApi[i] & 1) != 0) {
                i3 = i4;
                if (j2 == j) {
                    break;
                }
            }
            i++;
            if (i == this.IsEnabledMessageCompanion) {
                i = 0;
            }
        }
        return i3;
    }

    private int ColorUtilsCompanion(int i, int i2, long j, boolean z) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.ICustomTabsServiceStub[i] >= j) {
                return i3;
            }
            i++;
            if (i == this.IsEnabledMessageCompanion) {
                i = 0;
            }
        }
        if (z) {
            return i2;
        }
        return -1;
    }

    private int IsEnabledMessageCompanion(long j) {
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int iToggleMessage = ToggleMessage(i - 1);
        while (i > this.ICustomTabsCallbackDefault && this.ICustomTabsServiceStub[iToggleMessage] >= j) {
            i--;
            iToggleMessage--;
            if (iToggleMessage == -1) {
                iToggleMessage = this.IsEnabledMessageCompanion - 1;
            }
        }
        return i;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private long FlutterError(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Math.max(this.WakelockPlusApiCompanionExternalSyntheticLambda0, Messages_gKt(i));
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 -= i;
        int i2 = this.ColorUtilsCompanion + i;
        this.ColorUtilsCompanion = i2;
        int i3 = this.CoroutineDebuggingKt + i;
        this.CoroutineDebuggingKt = i3;
        int i4 = this.IsEnabledMessageCompanion;
        if (i3 >= i4) {
            this.CoroutineDebuggingKt = i3 - i4;
        }
        int i5 = this.ICustomTabsCallbackDefault - i;
        this.ICustomTabsCallbackDefault = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.ICustomTabsCallbackDefault = 0;
        }
        SpannedData<SharedSampleMetadata> spannedData = this.ICustomTabsCallbackStub;
        while (i6 < spannedData.ColorUtilsCompanion.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < spannedData.ColorUtilsCompanion.keyAt(i7)) {
                break;
            }
            spannedData.IsEnabledMessageCompanion.FlutterError((V) spannedData.ColorUtilsCompanion.valueAt(i6));
            spannedData.ColorUtilsCompanion.removeAt(i6);
            int i8 = spannedData.ColorUtils;
            if (i8 > 0) {
                spannedData.ColorUtils = i8 - 1;
            }
            i6 = i7;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0) {
            int i9 = this.CoroutineDebuggingKt;
            if (i9 == 0) {
                i9 = this.IsEnabledMessageCompanion;
            }
            int i10 = i9 - 1;
            return this._BOUNDARY[i10] + ((long) this.ICustomTabsService[i10]);
        }
        return this._BOUNDARY[this.CoroutineDebuggingKt];
    }

    private long Messages_gKt(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iToggleMessage = ToggleMessage(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.ICustomTabsServiceStub[iToggleMessage]);
            if ((this.WakelockPlusApi[iToggleMessage] & 1) != 0) {
                break;
            }
            iToggleMessage--;
            if (iToggleMessage == -1) {
                iToggleMessage = this.IsEnabledMessageCompanion - 1;
            }
        }
        return jMax;
    }

    static final class SampleExtrasHolder {
        public TrackOutput.CryptoData ColorUtilsCompanion;
        public long FlutterError;
        public int IsEnabledMessageCompanion;

        SampleExtrasHolder() {
        }
    }

    static final class SharedSampleMetadata {
        public final Format ColorUtilsCompanion;
        public final DrmSessionManager.DrmSessionReference IsEnabledMessage;

        /* synthetic */ SharedSampleMetadata(Format format, DrmSessionManager.DrmSessionReference drmSessionReference, byte b) {
            this(format, drmSessionReference);
        }

        private SharedSampleMetadata(Format format, DrmSessionManager.DrmSessionReference drmSessionReference) {
            this.ColorUtilsCompanion = format;
            this.IsEnabledMessage = drmSessionReference;
        }
    }

    private void ICustomTabsCallbackStub() {
        synchronized (this) {
            this.ICustomTabsCallbackDefault = 0;
            SampleDataQueue sampleDataQueue = this._CREATION;
            sampleDataQueue.ColorUtilsCompanion = sampleDataQueue.FlutterError;
        }
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final int FlutterError(DataReader dataReader, int i, boolean z, int i2) throws IOException {
        SampleDataQueue sampleDataQueue = this._CREATION;
        int iIsEnabledMessageCompanion = sampleDataQueue.IsEnabledMessageCompanion(i);
        byte[] bArr = sampleDataQueue.ToggleMessage.ColorUtilsCompanion.ColorUtils;
        SampleDataQueue.AllocationNode allocationNode = sampleDataQueue.ToggleMessage;
        int iColorUtilsCompanion = dataReader.ColorUtilsCompanion(bArr, ((int) (sampleDataQueue.WakelockPlusApiCompanion - allocationNode.FlutterError)) + allocationNode.ColorUtilsCompanion.IsEnabledMessage, iIsEnabledMessageCompanion);
        if (iColorUtilsCompanion != -1) {
            sampleDataQueue.IsEnabledMessage(iColorUtilsCompanion);
            return iColorUtilsCompanion;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray, int i, int i2) {
        SampleDataQueue sampleDataQueue = this._CREATION;
        while (i > 0) {
            int iIsEnabledMessageCompanion = sampleDataQueue.IsEnabledMessageCompanion(i);
            byte[] bArr = sampleDataQueue.ToggleMessage.ColorUtilsCompanion.ColorUtils;
            SampleDataQueue.AllocationNode allocationNode = sampleDataQueue.ToggleMessage;
            parsableByteArray.IsEnabledMessageCompanion(bArr, ((int) (sampleDataQueue.WakelockPlusApiCompanion - allocationNode.FlutterError)) + allocationNode.ColorUtilsCompanion.IsEnabledMessage, iIsEnabledMessageCompanion);
            i -= iIsEnabledMessageCompanion;
            sampleDataQueue.IsEnabledMessage(iIsEnabledMessageCompanion);
        }
    }

    public final void ICustomTabsCallbackDefault() {
        this.ICustomTabsCallback = true;
    }

    public final void IsEnabledMessage(long j) {
        this.IEngagementSignalsCallbackStubProxy = j;
    }

    public final void IsEnabledMessage(UpstreamFormatChangedListener upstreamFormatChangedListener) {
        this.IEngagementSignalsCallbackDefault = upstreamFormatChangedListener;
    }

    public final void ColorUtils(long j) {
        this.ICustomTabsCallbackStubProxy = j;
    }

    @Override // androidx.media3.extractor.TrackOutput
    public /* synthetic */ void FlutterError(ParsableByteArray parsableByteArray, int i) {
        TrackOutput.CC.ColorUtils(this, parsableByteArray, i);
    }

    @Override // androidx.media3.extractor.TrackOutput
    public /* synthetic */ int ColorUtils(DataReader dataReader, int i, boolean z) {
        return TrackOutput.CC.IsEnabledMessage(this, dataReader, i, z);
    }

    protected final void WakelockPlusApiCompanioncodec2() {
        this.ICustomTabsService_Parcel = true;
    }

    public final int WakelockPlusApiCompanion() {
        return this.ColorUtilsCompanion + this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public final int ToggleMessage() {
        return this.ColorUtilsCompanion + this.ICustomTabsCallbackDefault;
    }

    public final int IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    private boolean _CREATION() {
        return this.ICustomTabsCallbackDefault != this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    private int ToggleMessage(int i) {
        int i2 = this.CoroutineDebuggingKt + i;
        int i3 = this.IsEnabledMessageCompanion;
        return i2 >= i3 ? i2 - i3 : i2;
    }
}
