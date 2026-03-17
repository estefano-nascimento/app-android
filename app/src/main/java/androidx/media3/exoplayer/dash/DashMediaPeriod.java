package androidx.media3.exoplayer.dash;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.dash.DashChunkSource;
import androidx.media3.exoplayer.dash.PlayerEmsgHandler;
import androidx.media3.exoplayer.dash.PlayerEmsgHandler.PlayerTrackEmsgHandler;
import androidx.media3.exoplayer.dash.manifest.AdaptationSet;
import androidx.media3.exoplayer.dash.manifest.DashManifest;
import androidx.media3.exoplayer.dash.manifest.Descriptor;
import androidx.media3.exoplayer.dash.manifest.EventStream;
import androidx.media3.exoplayer.dash.manifest.Period;
import androidx.media3.exoplayer.dash.manifest.Representation;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.source.chunk.ChunkSampleStream;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoaderErrorThrower;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class DashMediaPeriod implements MediaPeriod, SequenceableLoader.Callback<ChunkSampleStream<DashChunkSource>>, ChunkSampleStream.ReleaseCallback<DashChunkSource> {
    private static final Pattern IsEnabledMessageCompanion = Pattern.compile("CC([1-4])=(.+)");
    private static final Pattern WakelockPlusApi = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    private final DrmSessionEventListener.EventDispatcher ArtificialStackFrames;
    final PlayerEmsgHandler ColorUtils;
    MediaPeriod.Callback ColorUtilsCompanion;
    private final LoadErrorHandlingPolicy CoroutineDebuggingKt;
    final int FlutterError;
    private List<EventStream> ICustomTabsCallback;
    private final TrackGroupInfo[] ICustomTabsCallbackStub;
    private final PlayerId ICustomTabsCallback_Parcel;
    private final MediaSourceEventListener.EventDispatcher ICustomTabsService;
    private int ICustomTabsServiceDefault;
    private final TransferListener ICustomTabsServiceStub;
    private final TrackGroupArray IEngagementSignalsCallback;
    private final CmcdConfiguration Messages_gKt;
    private final Allocator ToggleMessage;
    private final BaseUrlExclusionList ToggleMessageCompanion;
    private SequenceableLoader WakelockPlusApiCodec;
    private final DashChunkSource.Factory WakelockPlusApiCompanion;
    private final DrmSessionManager WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final CompositeSequenceableLoaderFactory WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final long WakelockPlusApiCompanioncodec2;
    private DashManifest _BOUNDARY;
    private final LoaderErrorThrower _CREATION;
    ChunkSampleStream<DashChunkSource>[] IsEnabledMessage = new ChunkSampleStream[0];
    private EventSampleStream[] ICustomTabsCallbackDefault = new EventSampleStream[0];
    private final IdentityHashMap<ChunkSampleStream<DashChunkSource>, PlayerEmsgHandler.PlayerTrackEmsgHandler> ICustomTabsCallbackStubProxy = new IdentityHashMap<>();

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        return C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(this);
    }

    public DashMediaPeriod(int i, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList, int i2, DashChunkSource.Factory factory, TransferListener transferListener, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, long j, LoaderErrorThrower loaderErrorThrower, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, PlayerEmsgHandler.PlayerEmsgCallback playerEmsgCallback, PlayerId playerId) {
        String string;
        int i3;
        int i4;
        boolean[] zArr;
        Format[] formatArrColorUtils;
        Descriptor descriptorIsEnabledMessageCompanion;
        Integer num;
        DrmSessionManager drmSessionManager2 = drmSessionManager;
        this.FlutterError = i;
        this._BOUNDARY = dashManifest;
        this.ToggleMessageCompanion = baseUrlExclusionList;
        this.ICustomTabsServiceDefault = i2;
        this.WakelockPlusApiCompanion = factory;
        this.ICustomTabsServiceStub = transferListener;
        this.Messages_gKt = cmcdConfiguration;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = drmSessionManager2;
        this.ArtificialStackFrames = eventDispatcher;
        this.CoroutineDebuggingKt = loadErrorHandlingPolicy;
        this.ICustomTabsService = eventDispatcher2;
        this.WakelockPlusApiCompanioncodec2 = j;
        this._CREATION = loaderErrorThrower;
        this.ToggleMessage = allocator;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = compositeSequenceableLoaderFactory;
        this.ICustomTabsCallback_Parcel = playerId;
        this.ColorUtils = new PlayerEmsgHandler(dashManifest, playerEmsgCallback, allocator);
        int i5 = 0;
        this.WakelockPlusApiCodec = compositeSequenceableLoaderFactory.FlutterError();
        Period period = dashManifest.WakelockPlusApiCompanion.get(i2);
        this.ICustomTabsCallback = period.FlutterError;
        List<AdaptationSet> list = period.IsEnabledMessage;
        List<EventStream> list2 = this.ICustomTabsCallback;
        int size = list.size();
        HashMap mapNewHashMapWithExpectedSize = Maps.newHashMapWithExpectedSize(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            mapNewHashMapWithExpectedSize.put(Long.valueOf(list.get(i6).IsEnabledMessageCompanion), Integer.valueOf(i6));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i6));
            arrayList.add(arrayList2);
            sparseArray.put(i6, arrayList2);
        }
        for (int i7 = 0; i7 < size; i7++) {
            AdaptationSet adaptationSet = list.get(i7);
            Descriptor descriptorIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(adaptationSet.ColorUtils, "http://dashif.org/guidelines/trickmode");
            descriptorIsEnabledMessageCompanion2 = descriptorIsEnabledMessageCompanion2 == null ? IsEnabledMessageCompanion(adaptationSet.FlutterError, "http://dashif.org/guidelines/trickmode") : descriptorIsEnabledMessageCompanion2;
            int iIntValue = (descriptorIsEnabledMessageCompanion2 == null || (num = (Integer) mapNewHashMapWithExpectedSize.get(Long.valueOf(Long.parseLong(descriptorIsEnabledMessageCompanion2.ColorUtilsCompanion)))) == null) ? i7 : num.intValue();
            if (iIntValue == i7 && (descriptorIsEnabledMessageCompanion = IsEnabledMessageCompanion(adaptationSet.FlutterError, "urn:mpeg:dash:adaptation-set-switching:2016")) != null) {
                for (String str : Util.ColorUtilsCompanion(descriptorIsEnabledMessageCompanion.ColorUtilsCompanion, ",")) {
                    Integer num2 = (Integer) mapNewHashMapWithExpectedSize.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i7) {
                List list3 = (List) sparseArray.get(i7);
                List list4 = (List) sparseArray.get(iIntValue);
                list4.addAll(list3);
                sparseArray.put(i7, list4);
                arrayList.remove(list3);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i8 = 0; i8 < size2; i8++) {
            int[] array = Ints.toArray((Collection) arrayList.get(i8));
            iArr[i8] = array;
            Arrays.sort(array);
        }
        boolean[] zArr2 = new boolean[size2];
        Format[][] formatArr = new Format[size2][];
        int i9 = 0;
        int i10 = 0;
        while (i9 < size2) {
            int[] iArr2 = iArr[i9];
            int length = iArr2.length;
            int i11 = i5;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                List<Representation> list5 = list.get(iArr2[i11]).ColorUtilsCompanion;
                int[] iArr3 = iArr2;
                for (int i12 = 0; i12 < list5.size(); i12++) {
                    if (!list5.get(i12).ColorUtilsCompanion.isEmpty()) {
                        zArr2[i9] = true;
                        i10++;
                        break;
                    }
                }
                i11++;
                iArr2 = iArr3;
            }
            int[] iArr4 = iArr[i9];
            int length2 = iArr4.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length2) {
                    formatArrColorUtils = new Format[0];
                    break;
                }
                int i14 = iArr4[i13];
                AdaptationSet adaptationSet2 = list.get(i14);
                List<Descriptor> list6 = list.get(i14).IsEnabledMessage;
                int[] iArr5 = iArr4;
                int i15 = length2;
                int i16 = 0;
                while (i16 < list6.size()) {
                    Descriptor descriptor = list6.get(i16);
                    List<Descriptor> list7 = list6;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(descriptor.ColorUtils)) {
                        Format.Builder builder = new Format.Builder();
                        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA608);
                        StringBuilder sb = new StringBuilder();
                        sb.append(adaptationSet2.IsEnabledMessageCompanion);
                        sb.append(":cea608");
                        builder.WakelockPlusApiCompanioncodec2 = sb.toString();
                        formatArrColorUtils = ColorUtils(descriptor, IsEnabledMessageCompanion, new Format(builder, (byte) 0));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(descriptor.ColorUtils)) {
                        Format.Builder builder2 = new Format.Builder();
                        builder2.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA708);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(adaptationSet2.IsEnabledMessageCompanion);
                        sb2.append(":cea708");
                        builder2.WakelockPlusApiCompanioncodec2 = sb2.toString();
                        formatArrColorUtils = ColorUtils(descriptor, WakelockPlusApi, new Format(builder2, (byte) 0));
                        break;
                    }
                    i16++;
                    list6 = list7;
                }
                i13++;
                iArr4 = iArr5;
                length2 = i15;
            }
            formatArr[i9] = formatArrColorUtils;
            if (formatArrColorUtils.length != 0) {
                i10++;
            }
            i9++;
            i5 = 0;
        }
        int size3 = i10 + size2 + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[size3];
        TrackGroupInfo[] trackGroupInfoArr = new TrackGroupInfo[size3];
        int i17 = 0;
        int i18 = 0;
        while (true) {
            String str2 = com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_EMSG;
            if (i18 >= size2) {
                break;
            }
            int[] iArr6 = iArr[i18];
            ArrayList arrayList3 = new ArrayList();
            int length3 = iArr6.length;
            int i19 = size2;
            int i20 = 0;
            while (i20 < length3) {
                arrayList3.addAll(list.get(iArr6[i20]).ColorUtilsCompanion);
                i20++;
                iArr = iArr;
            }
            int[][] iArr7 = iArr;
            int size4 = arrayList3.size();
            Format[] formatArr2 = new Format[size4];
            int i21 = 0;
            while (i21 < size4) {
                ArrayList arrayList4 = arrayList3;
                Format format = ((Representation) arrayList3.get(i21)).FlutterError;
                List<EventStream> list8 = list2;
                Format.Builder builder3 = new Format.Builder(format, (byte) 0);
                builder3.ToggleMessageCompanion = drmSessionManager2.IsEnabledMessage(format);
                formatArr2[i21] = new Format(builder3, (byte) 0);
                i21++;
                arrayList3 = arrayList4;
                str2 = str2;
                list2 = list8;
            }
            List<EventStream> list9 = list2;
            String str3 = str2;
            AdaptationSet adaptationSet3 = list.get(iArr6[0]);
            if (adaptationSet3.IsEnabledMessageCompanion != -1) {
                string = Long.toString(adaptationSet3.IsEnabledMessageCompanion);
            } else {
                StringBuilder sb3 = new StringBuilder("unset:");
                sb3.append(i18);
                string = sb3.toString();
            }
            int i22 = i17 + 1;
            List<AdaptationSet> list10 = list;
            if (zArr2[i18]) {
                i3 = i22;
                i22 = i17 + 2;
            } else {
                i3 = -1;
            }
            if (formatArr[i18].length != 0) {
                int i23 = i22;
                i22++;
                i4 = i23;
            } else {
                i4 = -1;
            }
            int i24 = 0;
            while (i24 < size4) {
                formatArr2[i24] = factory.ColorUtilsCompanion(formatArr2[i24]);
                i24++;
                size4 = size4;
            }
            trackGroupArr[i17] = new TrackGroup(string, formatArr2);
            trackGroupInfoArr[i17] = TrackGroupInfo.FlutterError(adaptationSet3.ToggleMessage, iArr6, i17, i3, i4);
            int i25 = -1;
            if (i3 != -1) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(string);
                sb4.append(":emsg");
                String string2 = sb4.toString();
                Format.Builder builder4 = new Format.Builder();
                builder4.WakelockPlusApiCompanioncodec2 = string2;
                builder4.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(str3);
                zArr = zArr2;
                trackGroupArr[i3] = new TrackGroup(string2, new Format(builder4, (byte) 0));
                trackGroupInfoArr[i3] = TrackGroupInfo.IsEnabledMessageCompanion(iArr6, i17);
                i25 = -1;
            } else {
                zArr = zArr2;
            }
            if (i4 != i25) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string);
                sb5.append(":cc");
                String string3 = sb5.toString();
                trackGroupInfoArr[i4] = TrackGroupInfo.FlutterError(iArr6, i17, ImmutableList.copyOf(formatArr[i18]));
                Format[] formatArr3 = formatArr[i18];
                for (int i26 = 0; i26 < formatArr3.length; i26++) {
                    formatArr3[i26] = factory.ColorUtilsCompanion(formatArr3[i26]);
                }
                trackGroupArr[i4] = new TrackGroup(string3, formatArr[i18]);
            }
            i18++;
            size2 = i19;
            drmSessionManager2 = drmSessionManager;
            i17 = i22;
            iArr = iArr7;
            list2 = list9;
            list = list10;
            zArr2 = zArr;
        }
        List<EventStream> list11 = list2;
        int i27 = 0;
        while (i27 < list11.size()) {
            EventStream eventStream = list11.get(i27);
            Format.Builder builder5 = new Format.Builder();
            builder5.WakelockPlusApiCompanioncodec2 = eventStream.IsEnabledMessageCompanion();
            builder5.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_EMSG);
            Format format2 = new Format(builder5, (byte) 0);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(eventStream.IsEnabledMessageCompanion());
            sb6.append(Global.COLON);
            sb6.append(i27);
            trackGroupArr[i17] = new TrackGroup(sb6.toString(), format2);
            trackGroupInfoArr[i17] = TrackGroupInfo.FlutterError(i27);
            i27++;
            i17++;
        }
        Pair pairCreate = Pair.create(new TrackGroupArray(trackGroupArr), trackGroupInfoArr);
        this.IEngagementSignalsCallback = (TrackGroupArray) pairCreate.first;
        this.ICustomTabsCallbackStub = (TrackGroupInfo[]) pairCreate.second;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(androidx.media3.exoplayer.dash.manifest.DashManifest r10, int r11) {
        /*
            r9 = this;
            r9._BOUNDARY = r10
            r9.ICustomTabsServiceDefault = r11
            androidx.media3.exoplayer.dash.PlayerEmsgHandler r0 = r9.ColorUtils
            r1 = 0
            r0.IsEnabledMessage = r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.ColorUtils = r2
            r0.ToggleMessageCompanion = r10
            java.util.TreeMap<java.lang.Long, java.lang.Long> r2 = r0.WakelockPlusApi
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3e
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getKey()
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            androidx.media3.exoplayer.dash.manifest.DashManifest r5 = r0.ToggleMessageCompanion
            long r5 = r5.ToggleMessageCompanion
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L1c
            r2.remove()
            goto L1c
        L3e:
            androidx.media3.exoplayer.source.chunk.ChunkSampleStream<androidx.media3.exoplayer.dash.DashChunkSource>[] r0 = r9.IsEnabledMessage
            if (r0 == 0) goto L57
            int r2 = r0.length
            r3 = r1
        L44:
            if (r3 >= r2) goto L52
            r4 = r0[r3]
            T extends androidx.media3.exoplayer.source.chunk.ChunkSource r4 = r4.ColorUtils
            androidx.media3.exoplayer.dash.DashChunkSource r4 = (androidx.media3.exoplayer.dash.DashChunkSource) r4
            r4.ColorUtils(r10, r11)
            int r3 = r3 + 1
            goto L44
        L52:
            androidx.media3.exoplayer.source.MediaPeriod$Callback r0 = r9.ColorUtilsCompanion
            r0.ColorUtilsCompanion(r9)
        L57:
            java.util.List<androidx.media3.exoplayer.dash.manifest.Period> r0 = r10.WakelockPlusApiCompanion
            java.lang.Object r0 = r0.get(r11)
            androidx.media3.exoplayer.dash.manifest.Period r0 = (androidx.media3.exoplayer.dash.manifest.Period) r0
            java.util.List<androidx.media3.exoplayer.dash.manifest.EventStream> r0 = r0.FlutterError
            r9.ICustomTabsCallback = r0
            androidx.media3.exoplayer.dash.EventSampleStream[] r0 = r9.ICustomTabsCallbackDefault
            int r2 = r0.length
            r3 = r1
        L67:
            if (r3 >= r2) goto La2
            r4 = r0[r3]
            java.util.List<androidx.media3.exoplayer.dash.manifest.EventStream> r5 = r9.ICustomTabsCallback
            java.util.Iterator r5 = r5.iterator()
        L71:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L9f
            java.lang.Object r6 = r5.next()
            androidx.media3.exoplayer.dash.manifest.EventStream r6 = (androidx.media3.exoplayer.dash.manifest.EventStream) r6
            java.lang.String r7 = r6.IsEnabledMessageCompanion()
            androidx.media3.exoplayer.dash.manifest.EventStream r8 = r4.FlutterError
            java.lang.String r8 = r8.IsEnabledMessageCompanion()
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L71
            java.util.List<androidx.media3.exoplayer.dash.manifest.Period> r5 = r10.WakelockPlusApiCompanion
            int r5 = r5.size()
            boolean r7 = r10.IsEnabledMessageCompanion
            if (r7 == 0) goto L9b
            r7 = 1
            int r5 = r5 - r7
            if (r11 == r5) goto L9c
        L9b:
            r7 = r1
        L9c:
            r4.ColorUtilsCompanion(r6, r7)
        L9f:
            int r3 = r3 + 1
            goto L67
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.DashMediaPeriod.ColorUtils(androidx.media3.exoplayer.dash.manifest.DashManifest, int):void");
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSampleStream.ReleaseCallback
    public final void IsEnabledMessageCompanion(ChunkSampleStream<DashChunkSource> chunkSampleStream) {
        synchronized (this) {
            PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandlerRemove = this.ICustomTabsCallbackStubProxy.remove(chunkSampleStream);
            if (playerTrackEmsgHandlerRemove != null) {
                playerTrackEmsgHandlerRemove.ColorUtils.CoroutineDebuggingKt();
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        this.ColorUtilsCompanion = callback;
        callback.ColorUtilsCompanion((MediaPeriod) this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        this._CREATION.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        for (ChunkSampleStream<DashChunkSource> chunkSampleStream : this.IsEnabledMessage) {
            chunkSampleStream.IsEnabledMessageCompanion(j, z);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        this.WakelockPlusApiCodec.IsEnabledMessageCompanion(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        return this.WakelockPlusApiCodec.FlutterError(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.WakelockPlusApiCodec.A_();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return this.WakelockPlusApiCodec.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        return this.WakelockPlusApiCodec.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        for (ChunkSampleStream<DashChunkSource> chunkSampleStream : this.IsEnabledMessage) {
            chunkSampleStream.ColorUtilsCompanion(j);
        }
        for (EventSampleStream eventSampleStream : this.ICustomTabsCallbackDefault) {
            eventSampleStream.ColorUtilsCompanion(j);
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        for (ChunkSampleStream<DashChunkSource> chunkSampleStream : this.IsEnabledMessage) {
            if (chunkSampleStream.WakelockPlusApiCompanion == 2) {
                return chunkSampleStream.ColorUtils.IsEnabledMessage(j, seekParameters);
            }
        }
        return j;
    }

    private int FlutterError(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.ICustomTabsCallbackStub[i2].WakelockPlusApi;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.ICustomTabsCallbackStub[i5].ToggleMessageCompanion == 0) {
                return i4;
            }
        }
        return -1;
    }

    private ChunkSampleStream<DashChunkSource> ColorUtilsCompanion(TrackGroupInfo trackGroupInfo, ExoTrackSelection exoTrackSelection, long j) {
        TrackGroup trackGroup;
        int i;
        ImmutableList<Format> immutableListOf;
        int i2;
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler;
        boolean z = trackGroupInfo.ColorUtils != -1;
        if (z) {
            trackGroup = this.IEngagementSignalsCallback.ColorUtils.get(trackGroupInfo.ColorUtils);
            i = 1;
        } else {
            trackGroup = null;
            i = 0;
        }
        if (trackGroupInfo.IsEnabledMessage != -1) {
            immutableListOf = this.ICustomTabsCallbackStub[trackGroupInfo.IsEnabledMessage].ColorUtilsCompanion;
        } else {
            immutableListOf = ImmutableList.of();
        }
        int size = i + immutableListOf.size();
        Format[] formatArr = new Format[size];
        int[] iArr = new int[size];
        if (z) {
            formatArr[0] = trackGroup.IsEnabledMessageCompanion[0];
            iArr[0] = 5;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < immutableListOf.size(); i3++) {
            Format format = immutableListOf.get(i3);
            formatArr[i2] = format;
            iArr[i2] = 3;
            arrayList.add(format);
            i2++;
        }
        if (this._BOUNDARY.IsEnabledMessageCompanion && z) {
            PlayerEmsgHandler playerEmsgHandler = this.ColorUtils;
            playerTrackEmsgHandler = playerEmsgHandler.new PlayerTrackEmsgHandler(playerEmsgHandler.FlutterError);
        } else {
            playerTrackEmsgHandler = null;
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler2 = playerTrackEmsgHandler;
        ChunkSampleStream<DashChunkSource> chunkSampleStream = new ChunkSampleStream<>(trackGroupInfo.ToggleMessage, iArr, formatArr, this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(this._CREATION, this._BOUNDARY, this.ToggleMessageCompanion, this.ICustomTabsServiceDefault, trackGroupInfo.IsEnabledMessageCompanion, exoTrackSelection, trackGroupInfo.ToggleMessage, this.WakelockPlusApiCompanioncodec2, z, arrayList, playerTrackEmsgHandler, this.ICustomTabsServiceStub, this.ICustomTabsCallback_Parcel, this.Messages_gKt), this, this.ToggleMessage, j, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ArtificialStackFrames, this.CoroutineDebuggingKt, this.ICustomTabsService);
        synchronized (this) {
            this.ICustomTabsCallbackStubProxy.put(chunkSampleStream, playerTrackEmsgHandler2);
        }
        return chunkSampleStream;
    }

    private static Descriptor IsEnabledMessageCompanion(List<Descriptor> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = list.get(i);
            if (str.equals(descriptor.ColorUtils)) {
                return descriptor;
            }
        }
        return null;
    }

    private static Format[] ColorUtils(Descriptor descriptor, Pattern pattern, Format format) {
        String str = descriptor.ColorUtilsCompanion;
        if (str == null) {
            return new Format[]{format};
        }
        String[] strArrColorUtilsCompanion = Util.ColorUtilsCompanion(str, Global.SEMICOLON);
        Format[] formatArr = new Format[strArrColorUtilsCompanion.length];
        for (int i = 0; i < strArrColorUtilsCompanion.length; i++) {
            Matcher matcher = pattern.matcher(strArrColorUtilsCompanion[i]);
            if (!matcher.matches()) {
                return new Format[]{format};
            }
            int i2 = Integer.parseInt(matcher.group(1));
            Format.Builder builder = new Format.Builder(format, (byte) 0);
            StringBuilder sb = new StringBuilder();
            sb.append(format.ITrustedWebActivityServiceStub);
            sb.append(Global.COLON);
            sb.append(i2);
            builder.WakelockPlusApiCompanioncodec2 = sb.toString();
            builder.IsEnabledMessage = i2;
            builder._BOUNDARY = matcher.group(2);
            formatArr[i] = new Format(builder, (byte) 0);
        }
        return formatArr;
    }

    static final class TrackGroupInfo {
        public final int ColorUtils;
        public final ImmutableList<Format> ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int[] IsEnabledMessageCompanion;
        public final int ToggleMessage;
        public final int ToggleMessageCompanion;
        public final int WakelockPlusApi;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface TrackGroupCategory {
        }

        public static TrackGroupInfo FlutterError(int i, int[] iArr, int i2, int i3, int i4) {
            return new TrackGroupInfo(i, 0, iArr, i2, i3, i4, -1, ImmutableList.of());
        }

        public static TrackGroupInfo IsEnabledMessageCompanion(int[] iArr, int i) {
            return new TrackGroupInfo(5, 1, iArr, i, -1, -1, -1, ImmutableList.of());
        }

        public static TrackGroupInfo FlutterError(int[] iArr, int i, ImmutableList<Format> immutableList) {
            return new TrackGroupInfo(3, 1, iArr, i, -1, -1, -1, immutableList);
        }

        public static TrackGroupInfo FlutterError(int i) {
            return new TrackGroupInfo(5, 2, new int[0], -1, -1, -1, i, ImmutableList.of());
        }

        private TrackGroupInfo(int i, int i2, int[] iArr, int i3, int i4, int i5, int i6, ImmutableList<Format> immutableList) {
            this.ToggleMessage = i;
            this.IsEnabledMessageCompanion = iArr;
            this.ToggleMessageCompanion = i2;
            this.WakelockPlusApi = i3;
            this.ColorUtils = i4;
            this.IsEnabledMessage = i5;
            this.FlutterError = i6;
            this.ColorUtilsCompanion = immutableList;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0089  */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long IsEnabledMessageCompanion(androidx.media3.exoplayer.trackselection.ExoTrackSelection[] r9, boolean[] r10, androidx.media3.exoplayer.source.SampleStream[] r11, boolean[] r12, long r13) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.DashMediaPeriod.IsEnabledMessageCompanion(androidx.media3.exoplayer.trackselection.ExoTrackSelection[], boolean[], androidx.media3.exoplayer.source.SampleStream[], boolean[], long):long");
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return this.IEngagementSignalsCallback;
    }
}
