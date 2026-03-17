package androidx.recyclerview.widget;

import androidx.core.util.Pools;
import androidx.recyclerview.widget.OpReorderer;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class AdapterHelper implements OpReorderer.Callback {
    Runnable ColorUtils;
    int ColorUtilsCompanion;
    final boolean FlutterError;
    final Callback IsEnabledMessage;
    final OpReorderer IsEnabledMessageCompanion;
    final ArrayList<UpdateOp> ToggleMessage;
    private Pools.Pool<UpdateOp> WakelockPlusApi;
    final ArrayList<UpdateOp> WakelockPlusApiCompanion;

    interface Callback {
        void ColorUtils(int i, int i2);

        void ColorUtilsCompanion(int i, int i2);

        void ColorUtilsCompanion(UpdateOp updateOp);

        RecyclerView.ViewHolder FlutterError(int i);

        void FlutterError(int i, int i2);

        void FlutterError(UpdateOp updateOp);

        void IsEnabledMessage(int i, int i2);

        void IsEnabledMessage(int i, int i2, Object obj);
    }

    AdapterHelper(Callback callback) {
        this(callback, (byte) 0);
    }

    private AdapterHelper(Callback callback, byte b) {
        this.WakelockPlusApi = new Pools.SimplePool(30);
        this.WakelockPlusApiCompanion = new ArrayList<>();
        this.ToggleMessage = new ArrayList<>();
        this.ColorUtilsCompanion = 0;
        this.IsEnabledMessage = callback;
        this.FlutterError = false;
        this.IsEnabledMessageCompanion = new OpReorderer(this);
    }

    final void FlutterError() {
        int size = this.ToggleMessage.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessage.ColorUtilsCompanion(this.ToggleMessage.get(i));
        }
        IsEnabledMessage(this.ToggleMessage);
        this.ColorUtilsCompanion = 0;
    }

    private void ColorUtilsCompanion(UpdateOp updateOp) {
        int i;
        if (updateOp.ColorUtilsCompanion == 1 || updateOp.ColorUtilsCompanion == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iColorUtilsCompanion = ColorUtilsCompanion(updateOp.FlutterError, updateOp.ColorUtilsCompanion);
        int i2 = updateOp.FlutterError;
        int i3 = updateOp.ColorUtilsCompanion;
        if (i3 == 2) {
            i = 0;
        } else {
            if (i3 != 4) {
                StringBuilder sb = new StringBuilder("op should be remove or update.");
                sb.append(updateOp);
                throw new IllegalArgumentException(sb.toString());
            }
            i = 1;
        }
        int i4 = 1;
        for (int i5 = 1; i5 < updateOp.ColorUtils; i5++) {
            int iColorUtilsCompanion2 = ColorUtilsCompanion(updateOp.FlutterError + (i * i5), updateOp.ColorUtilsCompanion);
            int i6 = updateOp.ColorUtilsCompanion;
            if (i6 == 2 ? iColorUtilsCompanion2 != iColorUtilsCompanion : !(i6 == 4 && iColorUtilsCompanion2 == iColorUtilsCompanion + 1)) {
                UpdateOp updateOpFlutterError = FlutterError(updateOp.ColorUtilsCompanion, iColorUtilsCompanion, i4, updateOp.IsEnabledMessageCompanion);
                IsEnabledMessage(updateOpFlutterError, i2);
                if (!this.FlutterError) {
                    updateOpFlutterError.IsEnabledMessageCompanion = null;
                    this.WakelockPlusApi.release(updateOpFlutterError);
                }
                if (updateOp.ColorUtilsCompanion == 4) {
                    i2 += i4;
                }
                i4 = 1;
                iColorUtilsCompanion = iColorUtilsCompanion2;
            } else {
                i4++;
            }
        }
        Object obj = updateOp.IsEnabledMessageCompanion;
        if (!this.FlutterError) {
            updateOp.IsEnabledMessageCompanion = null;
            this.WakelockPlusApi.release(updateOp);
        }
        if (i4 > 0) {
            UpdateOp updateOpFlutterError2 = FlutterError(updateOp.ColorUtilsCompanion, iColorUtilsCompanion, i4, obj);
            IsEnabledMessage(updateOpFlutterError2, i2);
            if (this.FlutterError) {
                return;
            }
            updateOpFlutterError2.IsEnabledMessageCompanion = null;
            this.WakelockPlusApi.release(updateOpFlutterError2);
        }
    }

    private void IsEnabledMessage(UpdateOp updateOp, int i) {
        this.IsEnabledMessage.FlutterError(updateOp);
        int i2 = updateOp.ColorUtilsCompanion;
        if (i2 == 2) {
            this.IsEnabledMessage.IsEnabledMessage(i, updateOp.ColorUtils);
        } else {
            if (i2 == 4) {
                this.IsEnabledMessage.IsEnabledMessage(i, updateOp.ColorUtils, updateOp.IsEnabledMessageCompanion);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    private int ColorUtilsCompanion(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.ToggleMessage.size() - 1; size >= 0; size--) {
            UpdateOp updateOp = this.ToggleMessage.get(size);
            if (updateOp.ColorUtilsCompanion == 8) {
                if (updateOp.FlutterError < updateOp.ColorUtils) {
                    i3 = updateOp.FlutterError;
                    i4 = updateOp.ColorUtils;
                } else {
                    i3 = updateOp.ColorUtils;
                    i4 = updateOp.FlutterError;
                }
                if (i >= i3 && i <= i4) {
                    if (i3 == updateOp.FlutterError) {
                        if (i2 == 1) {
                            updateOp.ColorUtils++;
                        } else if (i2 == 2) {
                            updateOp.ColorUtils--;
                        }
                        i++;
                    } else {
                        if (i2 == 1) {
                            updateOp.FlutterError++;
                        } else if (i2 == 2) {
                            updateOp.FlutterError--;
                        }
                        i--;
                    }
                } else if (i < updateOp.FlutterError) {
                    if (i2 == 1) {
                        updateOp.FlutterError++;
                        updateOp.ColorUtils++;
                    } else if (i2 == 2) {
                        updateOp.FlutterError--;
                        updateOp.ColorUtils--;
                    }
                }
            } else if (updateOp.FlutterError <= i) {
                if (updateOp.ColorUtilsCompanion == 1) {
                    i -= updateOp.ColorUtils;
                } else if (updateOp.ColorUtilsCompanion == 2) {
                    i += updateOp.ColorUtils;
                }
            } else if (i2 == 1) {
                updateOp.FlutterError++;
            } else if (i2 == 2) {
                updateOp.FlutterError--;
            }
        }
        for (int size2 = this.ToggleMessage.size() - 1; size2 >= 0; size2--) {
            UpdateOp updateOp2 = this.ToggleMessage.get(size2);
            if (updateOp2.ColorUtilsCompanion == 8) {
                if (updateOp2.ColorUtils == updateOp2.FlutterError || updateOp2.ColorUtils < 0) {
                    this.ToggleMessage.remove(size2);
                    if (!this.FlutterError) {
                        updateOp2.IsEnabledMessageCompanion = null;
                        this.WakelockPlusApi.release(updateOp2);
                    }
                }
            } else if (updateOp2.ColorUtils <= 0) {
                this.ToggleMessage.remove(size2);
                if (!this.FlutterError) {
                    updateOp2.IsEnabledMessageCompanion = null;
                    this.WakelockPlusApi.release(updateOp2);
                }
            }
        }
        return i;
    }

    private boolean ColorUtilsCompanion(int i) {
        int size = this.ToggleMessage.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = this.ToggleMessage.get(i2);
            if (updateOp.ColorUtilsCompanion == 8) {
                if (ColorUtils(updateOp.ColorUtils, i2 + 1) == i) {
                    return true;
                }
            } else if (updateOp.ColorUtilsCompanion == 1) {
                int i3 = updateOp.FlutterError;
                int i4 = updateOp.ColorUtils;
                for (int i5 = updateOp.FlutterError; i5 < i3 + i4; i5++) {
                    if (ColorUtils(i5, i2 + 1) == i) {
                        return true;
                    }
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void IsEnabledMessage(UpdateOp updateOp) {
        this.ToggleMessage.add(updateOp);
        int i = updateOp.ColorUtilsCompanion;
        if (i == 1) {
            this.IsEnabledMessage.ColorUtilsCompanion(updateOp.FlutterError, updateOp.ColorUtils);
            return;
        }
        if (i == 2) {
            this.IsEnabledMessage.ColorUtils(updateOp.FlutterError, updateOp.ColorUtils);
            return;
        }
        if (i == 4) {
            this.IsEnabledMessage.IsEnabledMessage(updateOp.FlutterError, updateOp.ColorUtils, updateOp.IsEnabledMessageCompanion);
        } else if (i == 8) {
            this.IsEnabledMessage.FlutterError(updateOp.FlutterError, updateOp.ColorUtils);
        } else {
            StringBuilder sb = new StringBuilder("Unknown update op type for ");
            sb.append(updateOp);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    final int ColorUtils(int i, int i2) {
        int size = this.ToggleMessage.size();
        while (i2 < size) {
            UpdateOp updateOp = this.ToggleMessage.get(i2);
            if (updateOp.ColorUtilsCompanion == 8) {
                if (updateOp.FlutterError == i) {
                    i = updateOp.ColorUtils;
                } else {
                    if (updateOp.FlutterError < i) {
                        i--;
                    }
                    if (updateOp.ColorUtils <= i) {
                        i++;
                    }
                }
            } else if (updateOp.FlutterError > i) {
                continue;
            } else if (updateOp.ColorUtilsCompanion == 2) {
                if (i < updateOp.FlutterError + updateOp.ColorUtils) {
                    return -1;
                }
                i -= updateOp.ColorUtils;
            } else if (updateOp.ColorUtilsCompanion == 1) {
                i += updateOp.ColorUtils;
            }
            i2++;
        }
        return i;
    }

    final void IsEnabledMessageCompanion() {
        FlutterError();
        int size = this.WakelockPlusApiCompanion.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = this.WakelockPlusApiCompanion.get(i);
            int i2 = updateOp.ColorUtilsCompanion;
            if (i2 == 1) {
                this.IsEnabledMessage.ColorUtilsCompanion(updateOp);
                this.IsEnabledMessage.ColorUtilsCompanion(updateOp.FlutterError, updateOp.ColorUtils);
            } else if (i2 == 2) {
                this.IsEnabledMessage.ColorUtilsCompanion(updateOp);
                this.IsEnabledMessage.IsEnabledMessage(updateOp.FlutterError, updateOp.ColorUtils);
            } else if (i2 == 4) {
                this.IsEnabledMessage.ColorUtilsCompanion(updateOp);
                this.IsEnabledMessage.IsEnabledMessage(updateOp.FlutterError, updateOp.ColorUtils, updateOp.IsEnabledMessageCompanion);
            } else if (i2 == 8) {
                this.IsEnabledMessage.ColorUtilsCompanion(updateOp);
                this.IsEnabledMessage.FlutterError(updateOp.FlutterError, updateOp.ColorUtils);
            }
            Runnable runnable = this.ColorUtils;
            if (runnable != null) {
                runnable.run();
            }
        }
        IsEnabledMessage(this.WakelockPlusApiCompanion);
        this.ColorUtilsCompanion = 0;
    }

    static final class UpdateOp {
        int ColorUtils;
        int ColorUtilsCompanion;
        int FlutterError;
        Object IsEnabledMessageCompanion;

        UpdateOp(int i, int i2, int i3, Object obj) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = i2;
            this.ColorUtils = i3;
            this.IsEnabledMessageCompanion = obj;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.ColorUtilsCompanion;
            sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : ProductAction.ACTION_ADD);
            sb.append(",s:");
            sb.append(this.FlutterError);
            sb.append("c:");
            sb.append(this.ColorUtils);
            sb.append(",p:");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append("]");
            return sb.toString();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateOp)) {
                return false;
            }
            UpdateOp updateOp = (UpdateOp) obj;
            int i = this.ColorUtilsCompanion;
            if (i != updateOp.ColorUtilsCompanion) {
                return false;
            }
            if (i == 8 && Math.abs(this.ColorUtils - this.FlutterError) == 1 && this.ColorUtils == updateOp.FlutterError && this.FlutterError == updateOp.ColorUtils) {
                return true;
            }
            if (this.ColorUtils != updateOp.ColorUtils || this.FlutterError != updateOp.FlutterError) {
                return false;
            }
            Object obj2 = this.IsEnabledMessageCompanion;
            if (obj2 != null) {
                if (!obj2.equals(updateOp.IsEnabledMessageCompanion)) {
                    return false;
                }
            } else if (updateOp.IsEnabledMessageCompanion != null) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((this.ColorUtilsCompanion * 31) + this.FlutterError) * 31) + this.ColorUtils;
        }
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public final UpdateOp FlutterError(int i, int i2, int i3, Object obj) {
        UpdateOp updateOpAcquire = this.WakelockPlusApi.acquire();
        if (updateOpAcquire == null) {
            return new UpdateOp(i, i2, i3, obj);
        }
        updateOpAcquire.ColorUtilsCompanion = i;
        updateOpAcquire.FlutterError = i2;
        updateOpAcquire.ColorUtils = i3;
        updateOpAcquire.IsEnabledMessageCompanion = obj;
        return updateOpAcquire;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public final void FlutterError(UpdateOp updateOp) {
        if (this.FlutterError) {
            return;
        }
        updateOp.IsEnabledMessageCompanion = null;
        this.WakelockPlusApi.release(updateOp);
    }

    final void IsEnabledMessage(List<UpdateOp> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = list.get(i);
            if (!this.FlutterError) {
                updateOp.IsEnabledMessageCompanion = null;
                this.WakelockPlusApi.release(updateOp);
            }
        }
        list.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void ColorUtilsCompanion() {
        /*
            Method dump skipped, instruction units count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AdapterHelper.ColorUtilsCompanion():void");
    }
}
