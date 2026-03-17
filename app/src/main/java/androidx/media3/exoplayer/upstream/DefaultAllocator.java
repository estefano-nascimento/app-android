package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.upstream.Allocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultAllocator implements Allocator {
    private Allocation[] ColorUtils;
    private int ColorUtilsCompanion;
    private int FlutterError;
    private final int IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    private int ToggleMessageCompanion;
    private final byte[] WakelockPlusApiCompanion;

    public DefaultAllocator() {
        this(true, C.DEFAULT_BUFFER_SEGMENT_SIZE);
    }

    private DefaultAllocator(boolean z, int i) {
        Assertions.ColorUtilsCompanion(true);
        Assertions.ColorUtilsCompanion(true);
        this.IsEnabledMessageCompanion = true;
        this.IsEnabledMessage = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        this.ColorUtilsCompanion = 0;
        this.ColorUtils = new Allocation[100];
        this.WakelockPlusApiCompanion = null;
    }

    public final void IsEnabledMessage(int i) {
        synchronized (this) {
            boolean z = i < this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = i;
            if (z) {
                IsEnabledMessage();
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public final Allocation FlutterError() {
        Allocation allocation;
        synchronized (this) {
            this.FlutterError++;
            int i = this.ColorUtilsCompanion;
            if (i > 0) {
                Allocation[] allocationArr = this.ColorUtils;
                int i2 = i - 1;
                this.ColorUtilsCompanion = i2;
                allocation = (Allocation) Assertions.FlutterError(allocationArr[i2]);
                this.ColorUtils[this.ColorUtilsCompanion] = null;
            } else {
                allocation = new Allocation(new byte[this.IsEnabledMessage], 0);
                int i3 = this.FlutterError;
                Allocation[] allocationArr2 = this.ColorUtils;
                if (i3 > allocationArr2.length) {
                    this.ColorUtils = (Allocation[]) Arrays.copyOf(allocationArr2, allocationArr2.length * 2);
                }
            }
        }
        return allocation;
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public final void IsEnabledMessage(Allocation allocation) {
        synchronized (this) {
            Allocation[] allocationArr = this.ColorUtils;
            int i = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = i + 1;
            allocationArr[i] = allocation;
            this.FlutterError--;
            notifyAll();
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public final void FlutterError(Allocator.AllocationNode allocationNode) {
        synchronized (this) {
            while (allocationNode != null) {
                Allocation[] allocationArr = this.ColorUtils;
                int i = this.ColorUtilsCompanion;
                this.ColorUtilsCompanion = i + 1;
                allocationArr[i] = allocationNode.IsEnabledMessageCompanion();
                this.FlutterError--;
                allocationNode = allocationNode.ColorUtils();
            }
            notifyAll();
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public final void IsEnabledMessage() {
        synchronized (this) {
            int i = 0;
            int iMax = Math.max(0, Util.FlutterError(this.ToggleMessageCompanion, this.IsEnabledMessage) - this.FlutterError);
            int i2 = this.ColorUtilsCompanion;
            if (iMax >= i2) {
                return;
            }
            if (this.WakelockPlusApiCompanion != null) {
                loop0: while (true) {
                    i2--;
                    while (i <= i2) {
                        Allocation allocation = (Allocation) Assertions.FlutterError(this.ColorUtils[i]);
                        if (allocation.ColorUtils != this.WakelockPlusApiCompanion) {
                            Allocation allocation2 = (Allocation) Assertions.FlutterError(this.ColorUtils[i2]);
                            if (allocation2.ColorUtils != this.WakelockPlusApiCompanion) {
                                break;
                            }
                            Allocation[] allocationArr = this.ColorUtils;
                            allocationArr[i] = allocation2;
                            allocationArr[i2] = allocation;
                            i2--;
                        }
                        i++;
                    }
                }
                iMax = Math.max(iMax, i);
                if (iMax >= this.ColorUtilsCompanion) {
                    return;
                }
            }
            Arrays.fill(this.ColorUtils, iMax, this.ColorUtilsCompanion, (Object) null);
            this.ColorUtilsCompanion = iMax;
        }
    }

    public final int IsEnabledMessageCompanion() {
        int i;
        int i2;
        synchronized (this) {
            i = this.FlutterError;
            i2 = this.IsEnabledMessage;
        }
        return i * i2;
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }
}
