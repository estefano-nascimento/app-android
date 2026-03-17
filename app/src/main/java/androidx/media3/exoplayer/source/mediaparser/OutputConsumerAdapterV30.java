package androidx.media3.exoplayer.source.mediaparser;

import android.media.MediaCodec;
import android.media.MediaParser;
import android.media.MediaParser$InputReader;
import android.media.MediaParser$OutputConsumer;
import android.util.Pair;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.NoOpExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;
import androidx.transition.ImageViewUtils$$ExternalSyntheticApiModelOutline0;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class OutputConsumerAdapterV30 implements MediaParser$OutputConsumer {
    public static final Pair<MediaParser.SeekPoint, MediaParser.SeekPoint> FlutterError = Pair.create(MediaParser.SeekPoint.START, MediaParser.SeekPoint.START);
    private static final Pattern WakelockPlusApiCompanionExternalSyntheticLambda0 = Pattern.compile("pattern \\(encrypt: (\\d+), skip: (\\d+)\\)");
    public final ArrayList<Format> ArtificialStackFrames;
    public String ColorUtils;
    public MediaParser.SeekMap ColorUtilsCompanion;
    private final Format CoroutineDebuggingKt;
    private final ArrayList<MediaCodec.CryptoInfo> ICustomTabsCallback;
    private final DataReaderAdapter ICustomTabsCallbackDefault;
    private final ArrayList<TrackOutput> ICustomTabsCallback_Parcel;
    private boolean ICustomTabsService;
    public ExtractorOutput IsEnabledMessage;
    public ChunkIndex IsEnabledMessageCompanion;
    public MediaParser.SeekMap Messages_gKt;
    public TimestampAdjuster ToggleMessage;
    public boolean ToggleMessageCompanion;
    public long WakelockPlusApi;
    private final boolean WakelockPlusApiCodec;
    public List<Format> WakelockPlusApiCompanion;
    private final ArrayList<TrackOutput.CryptoData> WakelockPlusApiCompanionExternalSyntheticLambda1;
    public boolean WakelockPlusApiCompanioncodec2;
    private final int _BOUNDARY;
    private int _CREATION;

    public OutputConsumerAdapterV30() {
        this(null, -2, false);
    }

    public OutputConsumerAdapterV30(Format format, int i, boolean z) {
        this.WakelockPlusApiCodec = z;
        this.CoroutineDebuggingKt = format;
        this._BOUNDARY = i;
        this.ICustomTabsCallback_Parcel = new ArrayList<>();
        this.ArtificialStackFrames = new ArrayList<>();
        this.ICustomTabsCallback = new ArrayList<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayList<>();
        this.ICustomTabsCallbackDefault = new DataReaderAdapter((byte) 0);
        this.IsEnabledMessage = new NoOpExtractorOutput();
        this.WakelockPlusApi = C.TIME_UNSET;
        this.WakelockPlusApiCompanion = ImmutableList.of();
    }

    public final void onTrackCountFound(int i) {
        this.WakelockPlusApiCompanioncodec2 = true;
        FlutterError();
    }

    public final void onSeekMapFound(MediaParser.SeekMap seekMap) {
        SeekMap seekMapAdapter;
        if (this.WakelockPlusApiCodec && this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = seekMap;
            return;
        }
        this.Messages_gKt = seekMap;
        long durationMicros = seekMap.getDurationMicros();
        ExtractorOutput extractorOutput = this.IsEnabledMessage;
        if (this.ToggleMessageCompanion) {
            if (durationMicros == -2147483648L) {
                durationMicros = C.TIME_UNSET;
            }
            seekMapAdapter = new SeekMap.Unseekable(durationMicros);
        } else {
            seekMapAdapter = new SeekMapAdapter(seekMap);
        }
        extractorOutput.IsEnabledMessageCompanion(seekMapAdapter);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTrackDataFound(int r18, android.media.MediaParser.TrackData r19) {
        /*
            Method dump skipped, instruction units count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30.onTrackDataFound(int, android.media.MediaParser$TrackData):void");
    }

    public final void onSampleDataFound(int i, MediaParser$InputReader mediaParser$InputReader) throws IOException {
        FlutterError(i);
        this.ICustomTabsCallbackDefault.ColorUtilsCompanion = mediaParser$InputReader;
        TrackOutput trackOutputIsEnabledMessage = this.ICustomTabsCallback_Parcel.get(i);
        if (trackOutputIsEnabledMessage == null) {
            trackOutputIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(i, -1);
            this.ICustomTabsCallback_Parcel.set(i, trackOutputIsEnabledMessage);
        }
        trackOutputIsEnabledMessage.ColorUtils(this.ICustomTabsCallbackDefault, (int) mediaParser$InputReader.getLength(), true);
    }

    public final void onSampleCompleted(int i, long j, int i2, int i3, int i4, MediaCodec.CryptoInfo cryptoInfo) {
        long j2 = this.WakelockPlusApi;
        if (j2 == C.TIME_UNSET || j < j2) {
            TimestampAdjuster timestampAdjuster = this.ToggleMessage;
            if (timestampAdjuster != null) {
                j = timestampAdjuster.IsEnabledMessage(j);
            }
            ((TrackOutput) Assertions.FlutterError(this.ICustomTabsCallback_Parcel.get(i))).ColorUtilsCompanion(j, i2, i3, i4, ColorUtils(i, cryptoInfo));
        }
    }

    private void FlutterError(int i) {
        for (int size = this.ICustomTabsCallback_Parcel.size(); size <= i; size++) {
            this.ICustomTabsCallback_Parcel.add(null);
            this.ArtificialStackFrames.add(null);
            this.ICustomTabsCallback.add(null);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.add(null);
        }
    }

    private TrackOutput.CryptoData ColorUtils(int i, MediaCodec.CryptoInfo cryptoInfo) {
        int i2;
        int i3;
        if (cryptoInfo == null) {
            return null;
        }
        if (this.ICustomTabsCallback.get(i) == cryptoInfo) {
            return (TrackOutput.CryptoData) Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i));
        }
        try {
            Matcher matcher = WakelockPlusApiCompanionExternalSyntheticLambda0.matcher(cryptoInfo.toString());
            matcher.find();
            i2 = Integer.parseInt((String) Util.ColorUtilsCompanion(matcher.group(1)));
            i3 = Integer.parseInt((String) Util.ColorUtilsCompanion(matcher.group(2)));
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder("Unexpected error while parsing CryptoInfo: ");
            sb.append(cryptoInfo);
            Log.ColorUtilsCompanion("OConsumerAdapterV30", sb.toString(), e);
            i2 = 0;
            i3 = 0;
        }
        TrackOutput.CryptoData cryptoData = new TrackOutput.CryptoData(cryptoInfo.mode, cryptoInfo.key, i2, i3);
        this.ICustomTabsCallback.set(i, cryptoInfo);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.set(i, cryptoData);
        return cryptoData;
    }

    private void FlutterError() {
        if (!this.WakelockPlusApiCompanioncodec2 || this.ICustomTabsService) {
            return;
        }
        int size = this.ICustomTabsCallback_Parcel.size();
        for (int i = 0; i < size; i++) {
            if (this.ICustomTabsCallback_Parcel.get(i) == null) {
                return;
            }
        }
        this.IsEnabledMessage.ColorUtilsCompanion();
        this.ICustomTabsService = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String ColorUtils(java.lang.String r2) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30.ColorUtils(java.lang.String):java.lang.String");
    }

    static final class SeekMapAdapter implements SeekMap {
        private final MediaParser.SeekMap FlutterError;

        public SeekMapAdapter(MediaParser.SeekMap seekMap) {
            this.FlutterError = seekMap;
        }

        @Override // androidx.media3.extractor.SeekMap
        public final boolean ColorUtilsCompanion() {
            return this.FlutterError.isSeekable();
        }

        @Override // androidx.media3.extractor.SeekMap
        public final long FlutterError() {
            long durationMicros = this.FlutterError.getDurationMicros();
            return durationMicros == -2147483648L ? C.TIME_UNSET : durationMicros;
        }

        @Override // androidx.media3.extractor.SeekMap
        public final SeekMap.SeekPoints ColorUtils(long j) {
            Pair seekPoints = this.FlutterError.getSeekPoints(j);
            if (seekPoints.first == seekPoints.second) {
                MediaParser.SeekPoint seekPointNv_ = ImageViewUtils$$ExternalSyntheticApiModelOutline0.nv_(seekPoints.first);
                return new SeekMap.SeekPoints(new SeekPoint(seekPointNv_.timeMicros, seekPointNv_.position));
            }
            MediaParser.SeekPoint seekPointNv_2 = ImageViewUtils$$ExternalSyntheticApiModelOutline0.nv_(seekPoints.first);
            SeekPoint seekPoint = new SeekPoint(seekPointNv_2.timeMicros, seekPointNv_2.position);
            MediaParser.SeekPoint seekPointNv_3 = ImageViewUtils$$ExternalSyntheticApiModelOutline0.nv_(seekPoints.second);
            return new SeekMap.SeekPoints(seekPoint, new SeekPoint(seekPointNv_3.timeMicros, seekPointNv_3.position));
        }
    }

    static final class DataReaderAdapter implements DataReader {
        public MediaParser$InputReader ColorUtilsCompanion;

        private DataReaderAdapter() {
        }

        /* synthetic */ DataReaderAdapter(byte b) {
            this();
        }

        @Override // androidx.media3.common.DataReader
        public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
            return ImageViewUtils$$ExternalSyntheticApiModelOutline0.nt_(Util.ColorUtilsCompanion(this.ColorUtilsCompanion)).read(bArr, i, i2);
        }
    }
}
