package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0010J\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\u000e8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R*\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u001a8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u000f\u0010\u001dR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u001e"}, d2 = {"Landroidx/compose/runtime/GroupSourceInformation;", "", "", "p0", "", "p1", "<init>", "(ILjava/lang/String;)V", "Landroidx/compose/runtime/SlotWriter;", "p2", "", "ColorUtils", "(Landroidx/compose/runtime/SlotWriter;II)V", "Landroidx/compose/runtime/Anchor;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/Anchor;)Z", "ColorUtilsCompanion", "()Landroidx/compose/runtime/GroupSourceInformation;", "FlutterError", "Landroidx/compose/runtime/SlotTable;", "(Landroidx/compose/runtime/SlotTable;I)V", "IsEnabledMessage", "(Landroidx/compose/runtime/SlotWriter;I)V", "Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;", "I", "()I", "Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GroupSourceInformation {
    ArrayList<Object> ColorUtils;
    public String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError = 0;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean IsEnabledMessage;

    public GroupSourceInformation(int i, String str) {
        this.ColorUtilsCompanion = str;
    }

    public final void IsEnabledMessage(SlotWriter p0, int p1) {
        GroupSourceInformation groupSourceInformationColorUtilsCompanion = ColorUtilsCompanion();
        Anchor anchorIsEnabledMessage = p0.IsEnabledMessage(p1);
        ArrayList<Object> arrayList = groupSourceInformationColorUtilsCompanion.ColorUtils;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        groupSourceInformationColorUtilsCompanion.ColorUtils = arrayList;
        arrayList.add(anchorIsEnabledMessage);
    }

    public final void IsEnabledMessageCompanion(SlotTable p0, int p1) {
        GroupSourceInformation groupSourceInformationColorUtilsCompanion = ColorUtilsCompanion();
        Anchor anchorIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion(p1);
        ArrayList<Object> arrayList = groupSourceInformationColorUtilsCompanion.ColorUtils;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        groupSourceInformationColorUtilsCompanion.ColorUtils = arrayList;
        arrayList.add(anchorIsEnabledMessageCompanion);
    }

    public final void ColorUtils(SlotWriter p0, int p1, int p2) {
        ArrayList<Object> arrayList = this.ColorUtils;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.ColorUtils = arrayList;
        }
        int i = 0;
        if (p1 >= 0) {
            Anchor anchorIsEnabledMessage = (p1 < 0 || p1 >= (p0.ToggleMessageCompanion.length / 5) - p0.ToggleMessage) ? null : SlotTableKt.IsEnabledMessage(p0.ColorUtils, p1, (p0.ToggleMessageCompanion.length / 5) - p0.ToggleMessage);
            if (anchorIsEnabledMessage != null) {
                int size = arrayList.size();
                while (true) {
                    if (i >= size) {
                        i = -1;
                        break;
                    }
                    Object obj = arrayList.get(i);
                    if (Intrinsics.areEqual(obj, anchorIsEnabledMessage) || ((obj instanceof GroupSourceInformation) && ((GroupSourceInformation) obj).IsEnabledMessageCompanion(anchorIsEnabledMessage))) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        arrayList.add(i, p0.IsEnabledMessage(p2));
    }

    private final boolean IsEnabledMessageCompanion(Anchor p0) {
        ArrayList<Object> arrayList = this.ColorUtils;
        if (arrayList == null) {
            return false;
        }
        ArrayList<Object> arrayList2 = arrayList;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList2.get(i);
            if (Intrinsics.areEqual(obj, p0) || ((obj instanceof GroupSourceInformation) && ((GroupSourceInformation) obj).IsEnabledMessageCompanion(p0))) {
                return true;
            }
        }
        return false;
    }

    public final boolean FlutterError(Anchor p0) {
        ArrayList<Object> arrayList = this.ColorUtils;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof Anchor) {
                    if (Intrinsics.areEqual(obj, p0)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof GroupSourceInformation) && !((GroupSourceInformation) obj).FlutterError(p0)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.ColorUtils = null;
                return false;
            }
        }
        return true;
    }

    private GroupSourceInformation ColorUtilsCompanion() {
        Object obj;
        GroupSourceInformation groupSourceInformationColorUtilsCompanion;
        ArrayList<Object> arrayList = this.ColorUtils;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                obj = arrayList.get(size);
                if ((obj instanceof GroupSourceInformation) && !((GroupSourceInformation) obj).IsEnabledMessage) {
                    break;
                }
            }
            obj = null;
        } else {
            obj = null;
        }
        GroupSourceInformation groupSourceInformation = obj instanceof GroupSourceInformation ? (GroupSourceInformation) obj : null;
        return (groupSourceInformation == null || (groupSourceInformationColorUtilsCompanion = groupSourceInformation.ColorUtilsCompanion()) == null) ? this : groupSourceInformationColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }
}
