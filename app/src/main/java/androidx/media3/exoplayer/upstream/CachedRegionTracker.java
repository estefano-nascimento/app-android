package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheSpan;
import androidx.media3.extractor.ChunkIndex;
import java.util.Arrays;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
public final class CachedRegionTracker implements Cache.Listener {
    private final TreeSet<Region> ColorUtilsCompanion;
    private final ChunkIndex IsEnabledMessage;

    @Override // androidx.media3.datasource.cache.Cache.Listener
    public final void ColorUtils(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    public final void ColorUtils(CacheSpan cacheSpan) {
        synchronized (this) {
            Region region = new Region(cacheSpan.ToggleMessageCompanion, cacheSpan.ToggleMessageCompanion + cacheSpan.IsEnabledMessage);
            Region regionFloor = this.ColorUtilsCompanion.floor(region);
            if (regionFloor == null) {
                Log.FlutterError("CachedRegionTracker", "Removed a span we were not aware of");
                return;
            }
            this.ColorUtilsCompanion.remove(regionFloor);
            if (regionFloor.FlutterError < region.FlutterError) {
                Region region2 = new Region(regionFloor.FlutterError, region.FlutterError);
                int iBinarySearch = Arrays.binarySearch(this.IsEnabledMessage.IsEnabledMessage, region2.ColorUtils);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 2;
                }
                region2.ColorUtilsCompanion = iBinarySearch;
                this.ColorUtilsCompanion.add(region2);
            }
            if (regionFloor.ColorUtils > region.ColorUtils) {
                Region region3 = new Region(region.ColorUtils + 1, regionFloor.ColorUtils);
                region3.ColorUtilsCompanion = regionFloor.ColorUtilsCompanion;
                this.ColorUtilsCompanion.add(region3);
            }
        }
    }

    static class Region implements Comparable<Region> {
        public long ColorUtils;
        public int ColorUtilsCompanion;
        public long FlutterError;

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(Region region) {
            return Util.ColorUtils(this.FlutterError, region.FlutterError);
        }

        public Region(long j, long j2) {
            this.FlutterError = j;
            this.ColorUtils = j2;
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    public final void IsEnabledMessage(Cache cache, CacheSpan cacheSpan) {
        synchronized (this) {
            Region region = new Region(cacheSpan.ToggleMessageCompanion, cacheSpan.ToggleMessageCompanion + cacheSpan.IsEnabledMessage);
            Region regionFloor = this.ColorUtilsCompanion.floor(region);
            Region regionCeiling = this.ColorUtilsCompanion.ceiling(region);
            boolean z = regionFloor != null && regionFloor.ColorUtils == region.FlutterError;
            if (regionCeiling != null && region.ColorUtils == regionCeiling.FlutterError) {
                if (z) {
                    regionFloor.ColorUtils = regionCeiling.ColorUtils;
                    regionFloor.ColorUtilsCompanion = regionCeiling.ColorUtilsCompanion;
                } else {
                    region.ColorUtils = regionCeiling.ColorUtils;
                    region.ColorUtilsCompanion = regionCeiling.ColorUtilsCompanion;
                    this.ColorUtilsCompanion.add(region);
                }
                this.ColorUtilsCompanion.remove(regionCeiling);
            } else if (z) {
                regionFloor.ColorUtils = region.ColorUtils;
                int i = regionFloor.ColorUtilsCompanion;
                while (i < this.IsEnabledMessage.ColorUtils - 1) {
                    int i2 = i + 1;
                    if (this.IsEnabledMessage.IsEnabledMessage[i2] > regionFloor.ColorUtils) {
                        break;
                    } else {
                        i = i2;
                    }
                }
                regionFloor.ColorUtilsCompanion = i;
            } else {
                int iBinarySearch = Arrays.binarySearch(this.IsEnabledMessage.IsEnabledMessage, region.ColorUtils);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 2;
                }
                region.ColorUtilsCompanion = iBinarySearch;
                this.ColorUtilsCompanion.add(region);
            }
        }
    }
}
