package androidx.media3.extractor.flv;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.DiscardingTrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class ScriptTagPayloadReader extends TagPayloadReader {
    long[] ColorUtils;
    long ColorUtilsCompanion;
    long[] IsEnabledMessageCompanion;

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected final boolean FlutterError(ParsableByteArray parsableByteArray) {
        return true;
    }

    public ScriptTagPayloadReader() {
        super(new DiscardingTrackOutput());
        this.ColorUtilsCompanion = C.TIME_UNSET;
        this.ColorUtils = new long[0];
        this.IsEnabledMessageCompanion = new long[0];
    }

    private static HashMap<String, Object> IsEnabledMessageCompanion(ParsableByteArray parsableByteArray) {
        int i_BOUNDARY = parsableByteArray._BOUNDARY();
        HashMap<String, Object> map = new HashMap<>(i_BOUNDARY);
        for (int i = 0; i < i_BOUNDARY; i++) {
            int i_CREATION = parsableByteArray._CREATION();
            int i2 = parsableByteArray.ColorUtils;
            parsableByteArray.IsEnabledMessageCompanion(i_CREATION);
            String str = new String(parsableByteArray.IsEnabledMessage, i2, i_CREATION);
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i3 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i3 + 1;
            Object objColorUtils = ColorUtils(parsableByteArray, bArr[i3] & 255);
            if (objColorUtils != null) {
                map.put(str, objColorUtils);
            }
        }
        return map;
    }

    private static Object ColorUtils(ParsableByteArray parsableByteArray, int i) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(parsableByteArray.WakelockPlusApi()));
        }
        if (i == 1) {
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i2 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i2 + 1;
            return Boolean.valueOf((bArr[i2] & 255) == 1);
        }
        if (i == 2) {
            int i_CREATION = parsableByteArray._CREATION();
            int i3 = parsableByteArray.ColorUtils;
            parsableByteArray.IsEnabledMessageCompanion(i_CREATION);
            return new String(parsableByteArray.IsEnabledMessage, i3, i_CREATION);
        }
        if (i != 3) {
            if (i == 8) {
                return IsEnabledMessageCompanion(parsableByteArray);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(parsableByteArray.WakelockPlusApi()));
                parsableByteArray.IsEnabledMessageCompanion(2);
                return date;
            }
            int i_BOUNDARY = parsableByteArray._BOUNDARY();
            ArrayList arrayList = new ArrayList(i_BOUNDARY);
            for (int i4 = 0; i4 < i_BOUNDARY; i4++) {
                byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                int i5 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i5 + 1;
                Object objColorUtils = ColorUtils(parsableByteArray, bArr2[i5] & 255);
                if (objColorUtils != null) {
                    arrayList.add(objColorUtils);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            int i_CREATION2 = parsableByteArray._CREATION();
            int i6 = parsableByteArray.ColorUtils;
            parsableByteArray.IsEnabledMessageCompanion(i_CREATION2);
            String str = new String(parsableByteArray.IsEnabledMessage, i6, i_CREATION2);
            byte[] bArr3 = parsableByteArray.IsEnabledMessage;
            int i7 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i7 + 1;
            int i8 = bArr3[i7] & 255;
            if (i8 == 9) {
                return map;
            }
            Object objColorUtils2 = ColorUtils(parsableByteArray, i8);
            if (objColorUtils2 != null) {
                map.put(str, objColorUtils2);
            }
        }
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected final boolean IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, long j) {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        if ((bArr[i] & 255) != 2) {
            return false;
        }
        int i_CREATION = parsableByteArray._CREATION();
        int i2 = parsableByteArray.ColorUtils;
        parsableByteArray.IsEnabledMessageCompanion(i_CREATION);
        if (!"onMetaData".equals(new String(parsableByteArray.IsEnabledMessage, i2, i_CREATION)) || parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils == 0) {
            return false;
        }
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i3 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i3 + 1;
        if ((bArr2[i3] & 255) != 8) {
            return false;
        }
        HashMap<String, Object> mapIsEnabledMessageCompanion = IsEnabledMessageCompanion(parsableByteArray);
        Object obj = mapIsEnabledMessageCompanion.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                this.ColorUtilsCompanion = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapIsEnabledMessageCompanion.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.ColorUtils = new long[size];
                this.IsEnabledMessageCompanion = new long[size];
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj5 = list.get(i4);
                    Object obj6 = list2.get(i4);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.ColorUtils = new long[0];
                        this.IsEnabledMessageCompanion = new long[0];
                        break;
                    }
                    this.ColorUtils[i4] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.IsEnabledMessageCompanion[i4] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }
}
