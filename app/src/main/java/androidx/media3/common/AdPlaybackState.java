package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public final class AdPlaybackState {
    public static final AdGroup FlutterError;
    public static final AdPlaybackState IsEnabledMessage = new AdPlaybackState(null, new AdGroup[0], 0, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, 0);
    private static final String Messages_gKt;
    private static final String WakelockPlusApi;
    private static final String WakelockPlusApiCodec;
    private static final String WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final AdGroup[] ColorUtils;
    public final int ColorUtilsCompanion;
    public final long IsEnabledMessageCompanion;
    public final Object ToggleMessage;
    public final long ToggleMessageCompanion;
    public final int WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdState {
    }

    public static final class AdGroup {
        public final long[] ColorUtilsCompanion;
        public final int FlutterError;
        public final boolean IsEnabledMessage;
        public final long IsEnabledMessageCompanion;
        public final long Messages_gKt;
        public final int ToggleMessage;
        public final int[] ToggleMessageCompanion;

        @Deprecated
        public final Uri[] WakelockPlusApi;
        public final MediaItem[] WakelockPlusApiCompanion;
        private static final String ICustomTabsCallback = Util.WakelockPlusApi(0);
        private static final String WakelockPlusApiCodec = Util.WakelockPlusApi(1);
        private static final String ICustomTabsCallbackDefault = Util.WakelockPlusApi(2);
        private static final String _CREATION = Util.WakelockPlusApi(3);
        private static final String WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.WakelockPlusApi(4);
        private static final String WakelockPlusApiCompanionExternalSyntheticLambda0 = Util.WakelockPlusApi(5);
        private static final String ArtificialStackFrames = Util.WakelockPlusApi(6);
        private static final String WakelockPlusApiCompanioncodec2 = Util.WakelockPlusApi(7);
        static final String ColorUtils = Util.WakelockPlusApi(8);

        public AdGroup() {
            this(0L, -1, -1, new int[0], new MediaItem[0], new long[0], 0L, false);
        }

        AdGroup(long j, int i, int i2, int[] iArr, MediaItem[] mediaItemArr, long[] jArr, long j2, boolean z) {
            int i3 = 0;
            Assertions.ColorUtilsCompanion(iArr.length == mediaItemArr.length);
            this.Messages_gKt = j;
            this.FlutterError = i;
            this.ToggleMessage = i2;
            this.ToggleMessageCompanion = iArr;
            this.WakelockPlusApiCompanion = mediaItemArr;
            this.ColorUtilsCompanion = jArr;
            this.IsEnabledMessageCompanion = j2;
            this.IsEnabledMessage = z;
            this.WakelockPlusApi = new Uri[mediaItemArr.length];
            while (true) {
                Uri[] uriArr = this.WakelockPlusApi;
                if (i3 >= uriArr.length) {
                    return;
                }
                MediaItem mediaItem = mediaItemArr[i3];
                uriArr[i3] = mediaItem == null ? null : ((MediaItem.LocalConfiguration) Assertions.FlutterError(mediaItem.IsEnabledMessage)).ToggleMessage;
                i3++;
            }
        }

        public final int ColorUtils(int i) {
            int i2;
            int i3 = i + 1;
            while (true) {
                int[] iArr = this.ToggleMessageCompanion;
                if (i3 >= iArr.length || this.IsEnabledMessage || (i2 = iArr[i3]) == 0 || i2 == 1) {
                    break;
                }
                i3++;
            }
            return i3;
        }

        public final boolean IsEnabledMessage() {
            if (this.FlutterError == -1) {
                return true;
            }
            for (int i = 0; i < this.FlutterError; i++) {
                int i2 = this.ToggleMessageCompanion[i];
                if (i2 == 0 || i2 == 1) {
                    return true;
                }
            }
            return false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            AdGroup adGroup = (AdGroup) obj;
            return this.Messages_gKt == adGroup.Messages_gKt && this.FlutterError == adGroup.FlutterError && this.ToggleMessage == adGroup.ToggleMessage && Arrays.equals(this.WakelockPlusApiCompanion, adGroup.WakelockPlusApiCompanion) && Arrays.equals(this.ToggleMessageCompanion, adGroup.ToggleMessageCompanion) && Arrays.equals(this.ColorUtilsCompanion, adGroup.ColorUtilsCompanion) && this.IsEnabledMessageCompanion == adGroup.IsEnabledMessageCompanion && this.IsEnabledMessage == adGroup.IsEnabledMessage;
        }

        public final int hashCode() {
            int i = this.FlutterError;
            int i2 = this.ToggleMessage;
            long j = this.Messages_gKt;
            int i3 = (int) (j ^ (j >>> 32));
            int iHashCode = Arrays.hashCode(this.WakelockPlusApiCompanion);
            int iHashCode2 = Arrays.hashCode(this.ToggleMessageCompanion);
            int iHashCode3 = Arrays.hashCode(this.ColorUtilsCompanion);
            long j2 = this.IsEnabledMessageCompanion;
            return (((((((((((((i * 31) + i2) * 31) + i3) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.IsEnabledMessage ? 1 : 0);
        }

        static int[] ColorUtils(int[] iArr, int i) {
            int length = iArr.length;
            int iMax = Math.max(0, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        static long[] ColorUtilsCompanion(long[] jArr, int i) {
            int length = jArr.length;
            int iMax = Math.max(i, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET);
            return jArrCopyOf;
        }

        public static AdGroup ColorUtilsCompanion(Bundle bundle) {
            MediaItem[] mediaItemArr;
            long j = bundle.getLong(ICustomTabsCallback);
            int i = bundle.getInt(WakelockPlusApiCodec);
            int i2 = bundle.getInt(WakelockPlusApiCompanioncodec2);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(ICustomTabsCallbackDefault);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(ColorUtils);
            int[] intArray = bundle.getIntArray(_CREATION);
            long[] longArray = bundle.getLongArray(WakelockPlusApiCompanionExternalSyntheticLambda1);
            long j2 = bundle.getLong(WakelockPlusApiCompanionExternalSyntheticLambda0);
            boolean z = bundle.getBoolean(ArtificialStackFrames);
            if (intArray == null) {
                intArray = new int[0];
            }
            if (parcelableArrayList2 != null) {
                mediaItemArr = new MediaItem[parcelableArrayList2.size()];
                for (int i3 = 0; i3 < parcelableArrayList2.size(); i3++) {
                    Bundle bundle2 = (Bundle) parcelableArrayList2.get(i3);
                    mediaItemArr[i3] = bundle2 == null ? null : MediaItem.ColorUtilsCompanion(bundle2);
                }
            } else if (parcelableArrayList != null) {
                MediaItem[] mediaItemArr2 = new MediaItem[parcelableArrayList.size()];
                for (int i4 = 0; i4 < parcelableArrayList.size(); i4++) {
                    Uri uri = (Uri) parcelableArrayList.get(i4);
                    mediaItemArr2[i4] = uri == null ? null : MediaItem.FlutterError(uri);
                }
                mediaItemArr = mediaItemArr2;
            } else {
                mediaItemArr = new MediaItem[0];
            }
            return new AdGroup(j, i, i2, intArray, mediaItemArr, longArray == null ? new long[0] : longArray, j2, z);
        }

        static /* synthetic */ boolean IsEnabledMessage(AdGroup adGroup) {
            return adGroup.IsEnabledMessage && adGroup.Messages_gKt == Long.MIN_VALUE && adGroup.FlutterError == -1;
        }
    }

    static {
        AdGroup adGroup = new AdGroup();
        FlutterError = new AdGroup(adGroup.Messages_gKt, 0, adGroup.ToggleMessage, AdGroup.ColorUtils(adGroup.ToggleMessageCompanion, 0), (MediaItem[]) Arrays.copyOf(adGroup.WakelockPlusApiCompanion, 0), AdGroup.ColorUtilsCompanion(adGroup.ColorUtilsCompanion, 0), adGroup.IsEnabledMessageCompanion, adGroup.IsEnabledMessage);
        Messages_gKt = Util.WakelockPlusApi(1);
        WakelockPlusApi = Util.WakelockPlusApi(2);
        WakelockPlusApiCompanionExternalSyntheticLambda0 = Util.WakelockPlusApi(3);
        WakelockPlusApiCodec = Util.WakelockPlusApi(4);
    }

    private AdPlaybackState(Object obj, AdGroup[] adGroupArr, long j, long j2, int i) {
        this.ToggleMessage = obj;
        this.IsEnabledMessageCompanion = j;
        this.ToggleMessageCompanion = j2;
        this.ColorUtilsCompanion = adGroupArr.length + i;
        this.ColorUtils = adGroupArr;
        this.WakelockPlusApiCompanion = i;
    }

    public final AdPlaybackState IsEnabledMessageCompanion(long[][] jArr) {
        Assertions.FlutterError(this.WakelockPlusApiCompanion == 0);
        AdGroup[] adGroupArr = this.ColorUtils;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.IsEnabledMessage(adGroupArr, adGroupArr.length);
        for (int i = 0; i < this.ColorUtilsCompanion; i++) {
            AdGroup adGroup = adGroupArr2[i];
            long[] jArrCopyOf = jArr[i];
            int length = jArrCopyOf.length;
            MediaItem[] mediaItemArr = adGroup.WakelockPlusApiCompanion;
            if (length < mediaItemArr.length) {
                jArrCopyOf = AdGroup.ColorUtilsCompanion(jArrCopyOf, mediaItemArr.length);
            } else if (adGroup.FlutterError != -1 && jArrCopyOf.length > mediaItemArr.length) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, mediaItemArr.length);
            }
            adGroupArr2[i] = new AdGroup(adGroup.Messages_gKt, adGroup.FlutterError, adGroup.ToggleMessage, adGroup.ToggleMessageCompanion, adGroup.WakelockPlusApiCompanion, jArrCopyOf, adGroup.IsEnabledMessageCompanion, adGroup.IsEnabledMessage);
        }
        return new AdPlaybackState(this.ToggleMessage, adGroupArr2, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion);
    }

    public final boolean IsEnabledMessage(int i) {
        if (i == this.ColorUtilsCompanion - 1) {
            int i2 = this.WakelockPlusApiCompanion;
            if (AdGroup.IsEnabledMessage(i < i2 ? FlutterError : this.ColorUtils[i - i2])) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AdPlaybackState adPlaybackState = (AdPlaybackState) obj;
        return Util.IsEnabledMessageCompanion(this.ToggleMessage, adPlaybackState.ToggleMessage) && this.ColorUtilsCompanion == adPlaybackState.ColorUtilsCompanion && this.IsEnabledMessageCompanion == adPlaybackState.IsEnabledMessageCompanion && this.ToggleMessageCompanion == adPlaybackState.ToggleMessageCompanion && this.WakelockPlusApiCompanion == adPlaybackState.WakelockPlusApiCompanion && Arrays.equals(this.ColorUtils, adPlaybackState.ColorUtils);
    }

    public final int hashCode() {
        int i = this.ColorUtilsCompanion;
        Object obj = this.ToggleMessage;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        int i2 = (int) this.IsEnabledMessageCompanion;
        return (((((((((i * 31) + iHashCode) * 31) + i2) * 31) + ((int) this.ToggleMessageCompanion)) * 31) + this.WakelockPlusApiCompanion) * 31) + Arrays.hashCode(this.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=");
        sb.append(this.ToggleMessage);
        sb.append(", adResumePositionUs=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", adGroups=[");
        for (int i = 0; i < this.ColorUtils.length; i++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.ColorUtils[i].Messages_gKt);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < this.ColorUtils[i].ToggleMessageCompanion.length; i2++) {
                sb.append("ad(state=");
                int i3 = this.ColorUtils[i].ToggleMessageCompanion[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append(Matrix.MATRIX_TYPE_RANDOM_REGULAR);
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 == 4) {
                    sb.append('!');
                } else {
                    sb.append('?');
                }
                sb.append(", durationUs=");
                sb.append(this.ColorUtils[i].ColorUtilsCompanion[i2]);
                sb.append(')');
                if (i2 < this.ColorUtils[i].ToggleMessageCompanion.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < this.ColorUtils.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }

    public static AdPlaybackState ColorUtils(Bundle bundle) {
        AdGroup[] adGroupArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Messages_gKt);
        if (parcelableArrayList == null) {
            adGroupArr = new AdGroup[0];
        } else {
            AdGroup[] adGroupArr2 = new AdGroup[parcelableArrayList.size()];
            for (int i = 0; i < parcelableArrayList.size(); i++) {
                adGroupArr2[i] = AdGroup.ColorUtilsCompanion((Bundle) parcelableArrayList.get(i));
            }
            adGroupArr = adGroupArr2;
        }
        String str = WakelockPlusApi;
        AdPlaybackState adPlaybackState = IsEnabledMessage;
        return new AdPlaybackState(null, adGroupArr, bundle.getLong(str, adPlaybackState.IsEnabledMessageCompanion), bundle.getLong(WakelockPlusApiCompanionExternalSyntheticLambda0, adPlaybackState.ToggleMessageCompanion), bundle.getInt(WakelockPlusApiCodec, adPlaybackState.WakelockPlusApiCompanion));
    }
}
