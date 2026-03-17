package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f"}, d2 = {"Landroidx/compose/runtime/PrioritySet;", "", "", "", "p0", "<init>", "(Ljava/util/List;)V", "", "ColorUtils", "(I)V", "ColorUtilsCompanion", "()I", "Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PrioritySet {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final List<Integer> IsEnabledMessage;

    private PrioritySet(List<Integer> list) {
        this.IsEnabledMessage = list;
    }

    public /* synthetic */ PrioritySet(ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : arrayList);
    }

    public final void ColorUtils(int p0) {
        if (!this.IsEnabledMessage.isEmpty()) {
            if (this.IsEnabledMessage.get(0).intValue() == p0) {
                return;
            }
            if (this.IsEnabledMessage.get(r0.size() - 1).intValue() == p0) {
                return;
            }
        }
        int size = this.IsEnabledMessage.size();
        this.IsEnabledMessage.add(Integer.valueOf(p0));
        while (size > 0) {
            int i = ((size + 1) >>> 1) - 1;
            int iIntValue = this.IsEnabledMessage.get(i).intValue();
            if (p0 <= iIntValue) {
                break;
            }
            this.IsEnabledMessage.set(size, Integer.valueOf(iIntValue));
            size = i;
        }
        this.IsEnabledMessage.set(size, Integer.valueOf(p0));
    }

    public final int ColorUtilsCompanion() {
        int iIntValue;
        if (this.IsEnabledMessage.size() > 0) {
            int iIntValue2 = this.IsEnabledMessage.get(0).intValue();
            while ((!this.IsEnabledMessage.isEmpty()) && this.IsEnabledMessage.get(0).intValue() == iIntValue2) {
                List<Integer> list = this.IsEnabledMessage;
                list.set(0, (Integer) CollectionsKt.last((List) list));
                this.IsEnabledMessage.remove(r2.size() - 1);
                int size = this.IsEnabledMessage.size();
                int size2 = this.IsEnabledMessage.size();
                int i = 0;
                while (i < (size2 >>> 1)) {
                    int iIntValue3 = this.IsEnabledMessage.get(i).intValue();
                    int i2 = (i + 1) * 2;
                    int i3 = i2 - 1;
                    int iIntValue4 = this.IsEnabledMessage.get(i3).intValue();
                    if (i2 >= size || (iIntValue = this.IsEnabledMessage.get(i2).intValue()) <= iIntValue4) {
                        if (iIntValue4 > iIntValue3) {
                            this.IsEnabledMessage.set(i, Integer.valueOf(iIntValue4));
                            this.IsEnabledMessage.set(i3, Integer.valueOf(iIntValue3));
                            i = i3;
                        }
                    } else if (iIntValue > iIntValue3) {
                        this.IsEnabledMessage.set(i, Integer.valueOf(iIntValue));
                        this.IsEnabledMessage.set(i2, Integer.valueOf(iIntValue3));
                        i = i2;
                    }
                }
            }
            return iIntValue2;
        }
        ComposerKt.IsEnabledMessage("Set is empty".toString());
        throw new KotlinNothingValueException();
    }

    public PrioritySet() {
        this(null, 1, null);
    }
}
