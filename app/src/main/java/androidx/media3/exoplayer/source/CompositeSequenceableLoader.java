package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.LoadingInfo;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class CompositeSequenceableLoader implements SequenceableLoader {
    private final ImmutableList<SequenceableLoaderWithTrackTypes> IsEnabledMessage;
    private long IsEnabledMessageCompanion;

    public CompositeSequenceableLoader(List<? extends SequenceableLoader> list, List<List<Integer>> list2) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Assertions.ColorUtilsCompanion(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            builder.add(new SequenceableLoaderWithTrackTypes(list.get(i), list2.get(i)));
        }
        this.IsEnabledMessage = builder.build();
        this.IsEnabledMessageCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            SequenceableLoaderWithTrackTypes sequenceableLoaderWithTrackTypes = this.IsEnabledMessage.get(i);
            long jColorUtils = sequenceableLoaderWithTrackTypes.ColorUtilsCompanion.ColorUtils();
            if ((sequenceableLoaderWithTrackTypes.IsEnabledMessageCompanion.contains(1) || sequenceableLoaderWithTrackTypes.IsEnabledMessageCompanion.contains(2) || sequenceableLoaderWithTrackTypes.IsEnabledMessageCompanion.contains(4)) && jColorUtils != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jColorUtils);
            }
            if (jColorUtils != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jColorUtils);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.IsEnabledMessageCompanion = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.IsEnabledMessageCompanion;
        return j != C.TIME_UNSET ? j : jMin2;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            long jIsEnabledMessage = this.IsEnabledMessage.get(i).ColorUtilsCompanion.IsEnabledMessage();
            if (jIsEnabledMessage != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jIsEnabledMessage);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            this.IsEnabledMessage.get(i).ColorUtilsCompanion.IsEnabledMessageCompanion(j);
        }
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        boolean zFlutterError;
        boolean z = false;
        do {
            long jIsEnabledMessage = IsEnabledMessage();
            if (jIsEnabledMessage == Long.MIN_VALUE) {
                break;
            }
            zFlutterError = false;
            for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
                long jIsEnabledMessage2 = this.IsEnabledMessage.get(i).ColorUtilsCompanion.IsEnabledMessage();
                boolean z2 = jIsEnabledMessage2 != Long.MIN_VALUE && jIsEnabledMessage2 <= loadingInfo.ColorUtilsCompanion;
                if (jIsEnabledMessage2 == jIsEnabledMessage || z2) {
                    zFlutterError |= this.IsEnabledMessage.get(i).ColorUtilsCompanion.FlutterError(loadingInfo);
                }
            }
            z |= zFlutterError;
        } while (zFlutterError);
        return z;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            if (this.IsEnabledMessage.get(i).ColorUtilsCompanion.A_()) {
                return true;
            }
        }
        return false;
    }

    static final class SequenceableLoaderWithTrackTypes implements SequenceableLoader {
        final SequenceableLoader ColorUtilsCompanion;
        final ImmutableList<Integer> IsEnabledMessageCompanion;

        public SequenceableLoaderWithTrackTypes(SequenceableLoader sequenceableLoader, List<Integer> list) {
            this.ColorUtilsCompanion = sequenceableLoader;
            this.IsEnabledMessageCompanion = ImmutableList.copyOf((Collection) list);
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public final long ColorUtils() {
            return this.ColorUtilsCompanion.ColorUtils();
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public final long IsEnabledMessage() {
            return this.ColorUtilsCompanion.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public final boolean FlutterError(LoadingInfo loadingInfo) {
            return this.ColorUtilsCompanion.FlutterError(loadingInfo);
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public final boolean A_() {
            return this.ColorUtilsCompanion.A_();
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public final void IsEnabledMessageCompanion(long j) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(j);
        }
    }
}
