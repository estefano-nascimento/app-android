package androidx.media3.exoplayer.dash;

import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.dash.manifest.BaseUrl;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseUrlExclusionList {
    final Map<String, Long> ColorUtils;
    private final Random ColorUtilsCompanion;
    final Map<Integer, Long> IsEnabledMessage;
    final Map<List<Pair<String, Integer>>, BaseUrl> IsEnabledMessageCompanion;

    public BaseUrlExclusionList() {
        this(new Random());
    }

    private BaseUrlExclusionList(Random random) {
        this.IsEnabledMessageCompanion = new HashMap();
        this.ColorUtilsCompanion = random;
        this.ColorUtils = new HashMap();
        this.IsEnabledMessage = new HashMap();
    }

    public final BaseUrl ColorUtilsCompanion(List<BaseUrl> list) {
        List<BaseUrl> listColorUtils = ColorUtils(list);
        if (listColorUtils.size() < 2) {
            return (BaseUrl) Iterables.getFirst(listColorUtils, null);
        }
        Collections.sort(listColorUtils, new Comparator() { // from class: androidx.media3.exoplayer.dash.BaseUrlExclusionList$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return BaseUrlExclusionList.FlutterError((BaseUrl) obj, (BaseUrl) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = listColorUtils.get(0).IsEnabledMessage;
        int i3 = 0;
        while (true) {
            if (i3 >= listColorUtils.size()) {
                break;
            }
            BaseUrl baseUrl = listColorUtils.get(i3);
            if (i2 != baseUrl.IsEnabledMessage) {
                if (arrayList.size() == 1) {
                    return listColorUtils.get(0);
                }
            } else {
                arrayList.add(new Pair(baseUrl.IsEnabledMessageCompanion, Integer.valueOf(baseUrl.ColorUtils)));
                i3++;
            }
        }
        BaseUrl baseUrl2 = this.IsEnabledMessageCompanion.get(arrayList);
        if (baseUrl2 == null) {
            List<BaseUrl> listSubList = listColorUtils.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < listSubList.size(); i5++) {
                i4 += listSubList.get(i5).ColorUtils;
            }
            int iNextInt = this.ColorUtilsCompanion.nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < listSubList.size()) {
                    BaseUrl baseUrl3 = listSubList.get(i);
                    i6 += baseUrl3.ColorUtils;
                    if (iNextInt < i6) {
                        baseUrl2 = baseUrl3;
                        break;
                    }
                    i++;
                } else {
                    baseUrl2 = (BaseUrl) Iterables.getLast(listSubList);
                    break;
                }
            }
            this.IsEnabledMessageCompanion.put(arrayList, baseUrl2);
        }
        return baseUrl2;
    }

    public final int IsEnabledMessage(List<BaseUrl> list) {
        HashSet hashSet = new HashSet();
        List<BaseUrl> listColorUtils = ColorUtils(list);
        for (int i = 0; i < listColorUtils.size(); i++) {
            hashSet.add(Integer.valueOf(listColorUtils.get(i).IsEnabledMessage));
        }
        return hashSet.size();
    }

    public static int FlutterError(List<BaseUrl> list) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            hashSet.add(Integer.valueOf(list.get(i).IsEnabledMessage));
        }
        return hashSet.size();
    }

    private List<BaseUrl> ColorUtils(List<BaseUrl> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        IsEnabledMessage(jElapsedRealtime, this.ColorUtils);
        IsEnabledMessage(jElapsedRealtime, this.IsEnabledMessage);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            BaseUrl baseUrl = list.get(i);
            if (!this.ColorUtils.containsKey(baseUrl.IsEnabledMessageCompanion) && !this.IsEnabledMessage.containsKey(Integer.valueOf(baseUrl.IsEnabledMessage))) {
                arrayList.add(baseUrl);
            }
        }
        return arrayList;
    }

    static <T> void IsEnabledMessageCompanion(T t, long j, Map<T, Long> map) {
        if (map.containsKey(t)) {
            j = Math.max(j, ((Long) Util.ColorUtilsCompanion(map.get(t))).longValue());
        }
        map.put(t, Long.valueOf(j));
    }

    private static <T> void IsEnabledMessage(long j, Map<T, Long> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<T, Long> entry : map.entrySet()) {
            if (entry.getValue().longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            map.remove(arrayList.get(i));
        }
    }

    public static /* synthetic */ int FlutterError(BaseUrl baseUrl, BaseUrl baseUrl2) {
        int iCompare = Integer.compare(baseUrl.IsEnabledMessage, baseUrl2.IsEnabledMessage);
        return iCompare == 0 ? baseUrl.IsEnabledMessageCompanion.compareTo(baseUrl2.IsEnabledMessageCompanion) : iCompare;
    }
}
