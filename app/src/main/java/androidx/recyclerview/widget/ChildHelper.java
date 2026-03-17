package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ChildHelper {
    final Callback ColorUtilsCompanion;
    final Bucket IsEnabledMessage = new Bucket();
    final List<View> FlutterError = new ArrayList();

    interface Callback {
        void ColorUtils(int i);

        void ColorUtils(View view);

        RecyclerView.ViewHolder ColorUtilsCompanion(View view);

        int FlutterError(View view);

        void FlutterError();

        void FlutterError(View view, int i);

        void FlutterError(View view, int i, ViewGroup.LayoutParams layoutParams);

        void IsEnabledMessage(int i);

        void IsEnabledMessage(View view);

        int IsEnabledMessageCompanion();

        View IsEnabledMessageCompanion(int i);
    }

    ChildHelper(Callback callback) {
        this.ColorUtilsCompanion = callback;
    }

    final void ColorUtils(View view, int i, boolean z) {
        int iIsEnabledMessage;
        if (i < 0) {
            iIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        } else {
            iIsEnabledMessage = IsEnabledMessage(i);
        }
        this.IsEnabledMessage.FlutterError(iIsEnabledMessage, z);
        if (z) {
            this.FlutterError.add(view);
            this.ColorUtilsCompanion.IsEnabledMessage(view);
        }
        this.ColorUtilsCompanion.FlutterError(view, iIsEnabledMessage);
    }

    final int IsEnabledMessage(int i) {
        if (i < 0) {
            return -1;
        }
        int iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i2 = i;
        while (i2 < iIsEnabledMessageCompanion) {
            int iIsEnabledMessage = i - (i2 - this.IsEnabledMessage.IsEnabledMessage(i2));
            if (iIsEnabledMessage == 0) {
                while (this.IsEnabledMessage.IsEnabledMessageCompanion(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iIsEnabledMessage;
        }
        return -1;
    }

    final void ColorUtils(int i) {
        int iIsEnabledMessage = IsEnabledMessage(i);
        View viewIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(iIsEnabledMessage);
        if (viewIsEnabledMessageCompanion == null) {
            return;
        }
        if (this.IsEnabledMessage.ColorUtilsCompanion(iIsEnabledMessage) && this.FlutterError.remove(viewIsEnabledMessageCompanion)) {
            this.ColorUtilsCompanion.ColorUtils(viewIsEnabledMessageCompanion);
        }
        this.ColorUtilsCompanion.IsEnabledMessage(iIsEnabledMessage);
    }

    final void IsEnabledMessageCompanion(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iIsEnabledMessage;
        if (i < 0) {
            iIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        } else {
            iIsEnabledMessage = IsEnabledMessage(i);
        }
        this.IsEnabledMessage.FlutterError(iIsEnabledMessage, z);
        if (z) {
            this.FlutterError.add(view);
            this.ColorUtilsCompanion.IsEnabledMessage(view);
        }
        this.ColorUtilsCompanion.FlutterError(view, iIsEnabledMessage, layoutParams);
    }

    final int ColorUtils(View view) {
        int iFlutterError = this.ColorUtilsCompanion.FlutterError(view);
        if (iFlutterError == -1 || this.IsEnabledMessage.IsEnabledMessageCompanion(iFlutterError)) {
            return -1;
        }
        return iFlutterError - this.IsEnabledMessage.IsEnabledMessage(iFlutterError);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessage.toString());
        sb.append(", hidden list:");
        sb.append(this.FlutterError.size());
        return sb.toString();
    }

    static class Bucket {
        long FlutterError = 0;
        Bucket IsEnabledMessage;

        Bucket() {
        }

        final void ColorUtils(int i) {
            Bucket bucket = this;
            while (i >= 64) {
                if (bucket.IsEnabledMessage == null) {
                    bucket.IsEnabledMessage = new Bucket();
                }
                bucket = bucket.IsEnabledMessage;
                i -= 64;
            }
            bucket.FlutterError |= 1 << i;
        }

        final void FlutterError(int i) {
            Bucket bucket = this;
            while (i >= 64) {
                bucket = bucket.IsEnabledMessage;
                if (bucket == null) {
                    return;
                } else {
                    i -= 64;
                }
            }
            bucket.FlutterError &= ~(1 << i);
        }

        final boolean IsEnabledMessageCompanion(int i) {
            Bucket bucket = this;
            while (i >= 64) {
                if (bucket.IsEnabledMessage == null) {
                    bucket.IsEnabledMessage = new Bucket();
                }
                bucket = bucket.IsEnabledMessage;
                i -= 64;
            }
            return (bucket.FlutterError & (1 << i)) != 0;
        }

        final void FlutterError(int i, boolean z) {
            Bucket bucket = this;
            while (true) {
                if (i >= 64) {
                    if (bucket.IsEnabledMessage == null) {
                        bucket.IsEnabledMessage = new Bucket();
                    }
                    bucket = bucket.IsEnabledMessage;
                    i -= 64;
                } else {
                    long j = bucket.FlutterError;
                    boolean z2 = (Long.MIN_VALUE & j) != 0;
                    long j2 = (1 << i) - 1;
                    bucket.FlutterError = (j & j2) | (((~j2) & j) << 1);
                    if (z) {
                        bucket.ColorUtils(i);
                    } else {
                        bucket.FlutterError(i);
                    }
                    if (!z2 && bucket.IsEnabledMessage == null) {
                        return;
                    }
                    if (bucket.IsEnabledMessage == null) {
                        bucket.IsEnabledMessage = new Bucket();
                    }
                    bucket = bucket.IsEnabledMessage;
                    z = z2;
                    i = 0;
                }
            }
        }

        final boolean ColorUtilsCompanion(int i) {
            Bucket bucket = this;
            while (i >= 64) {
                if (bucket.IsEnabledMessage == null) {
                    bucket.IsEnabledMessage = new Bucket();
                }
                bucket = bucket.IsEnabledMessage;
                i -= 64;
            }
            long j = 1 << i;
            long j2 = bucket.FlutterError;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            bucket.FlutterError = j3;
            long j4 = j - 1;
            bucket.FlutterError = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            Bucket bucket2 = bucket.IsEnabledMessage;
            if (bucket2 != null) {
                if (bucket2.IsEnabledMessageCompanion(0)) {
                    bucket.ColorUtils(63);
                }
                bucket.IsEnabledMessage.ColorUtilsCompanion(0);
            }
            return z;
        }

        final int IsEnabledMessage(int i) {
            Bucket bucket = this.IsEnabledMessage;
            if (bucket == null) {
                if (i >= 64) {
                    return Long.bitCount(this.FlutterError);
                }
                return Long.bitCount(this.FlutterError & ((1 << i) - 1));
            }
            if (i < 64) {
                return Long.bitCount(this.FlutterError & ((1 << i) - 1));
            }
            return bucket.IsEnabledMessage(i - 64) + Long.bitCount(this.FlutterError);
        }

        public String toString() {
            if (this.IsEnabledMessage == null) {
                return Long.toBinaryString(this.FlutterError);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.IsEnabledMessage.toString());
            sb.append("xx");
            sb.append(Long.toBinaryString(this.FlutterError));
            return sb.toString();
        }
    }
}
