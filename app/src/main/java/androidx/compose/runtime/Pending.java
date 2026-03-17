package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\fJ\u001d\u0010\t\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u0011J\u0015\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\fR\u0016\u0010\u000b\u001a\u00020\u00058\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\u0012R0\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0013j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u000b\u0010\u0019RW\u0010\u000e\u001a>\u0012\u0004\u0012\u00020\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u001bj\b\u0012\u0004\u0012\u00020\u0003`\u001c0\u0013j\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u001bj\b\u0012\u0004\u0012\u00020\u0003`\u001c`\u00158GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\t\u0010\u001eR\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b\u001a\u0010 R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018"}, d2 = {"Landroidx/compose/runtime/Pending;", "", "", "Landroidx/compose/runtime/KeyInfo;", "p0", "", "p1", "<init>", "(Ljava/util/List;I)V", "ColorUtilsCompanion", "(ILjava/lang/Object;)Landroidx/compose/runtime/KeyInfo;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/KeyInfo;)I", "", "IsEnabledMessage", "(II)V", "", "(II)Z", "I", "Ljava/util/HashMap;", "Landroidx/compose/runtime/GroupInfo;", "Lkotlin/collections/IsEnabledMessage;", "FlutterError", "Ljava/util/HashMap;", "Ljava/util/List;", "()Ljava/util/List;", "ColorUtils", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/IsEnabledMessageCompanion;", "Lkotlin/Lazy;", "()Ljava/util/HashMap;", "ToggleMessage", "()I", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class Pending {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;
    final HashMap<Integer, GroupInfo> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final List<KeyInfo> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<KeyInfo> ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    public Pending(List<KeyInfo> list, int i) {
        this.ColorUtils = list;
        this.ColorUtilsCompanion = i;
        if (i < 0) {
            throw new IllegalArgumentException("Invalid start index".toString());
        }
        this.ToggleMessageCompanion = new ArrayList();
        HashMap<Integer, GroupInfo> map = new HashMap<>();
        int size = list.size();
        int isEnabledMessage = 0;
        for (int i2 = 0; i2 < size; i2++) {
            KeyInfo keyInfo = this.ColorUtils.get(i2);
            map.put(Integer.valueOf(keyInfo.getColorUtils()), new GroupInfo(i2, isEnabledMessage, keyInfo.getIsEnabledMessage()));
            isEnabledMessage += keyInfo.getIsEnabledMessage();
        }
        this.FlutterError = map;
        this.IsEnabledMessage = LazyKt.lazy(new Function0<HashMap<Object, LinkedHashSet<KeyInfo>>>() { // from class: androidx.compose.runtime.Pending$keyMap$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final HashMap<Object, LinkedHashSet<KeyInfo>> invoke() {
                HashMap<Object, LinkedHashSet<KeyInfo>> map2 = new HashMap<>();
                Pending pending = this.IsEnabledMessageCompanion;
                int size2 = pending.IsEnabledMessageCompanion().size();
                for (int i3 = 0; i3 < size2; i3++) {
                    KeyInfo keyInfo2 = pending.IsEnabledMessageCompanion().get(i3);
                    Object joinedKey = keyInfo2.getIsEnabledMessageCompanion() != null ? new JoinedKey(Integer.valueOf(keyInfo2.getColorUtilsCompanion()), keyInfo2.getIsEnabledMessageCompanion()) : Integer.valueOf(keyInfo2.getColorUtilsCompanion());
                    HashMap<Object, LinkedHashSet<KeyInfo>> map3 = map2;
                    LinkedHashSet<KeyInfo> linkedHashSet = map3.get(joinedKey);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet<>();
                        map3.put(joinedKey, linkedHashSet);
                    }
                    linkedHashSet.add(keyInfo2);
                }
                return map2;
            }

            {
                super(0);
            }
        });
    }

    public final HashMap<Object, LinkedHashSet<KeyInfo>> ColorUtilsCompanion() {
        return (HashMap) this.IsEnabledMessage.getValue();
    }

    public final KeyInfo ColorUtilsCompanion(int p0, Object p1) {
        return (KeyInfo) ComposerKt.FlutterError(ColorUtilsCompanion(), p1 != null ? new JoinedKey(Integer.valueOf(p0), p1) : Integer.valueOf(p0));
    }

    public final void IsEnabledMessage(int p0, int p1) {
        if (p0 > p1) {
            for (GroupInfo groupInfo : this.FlutterError.values()) {
                int i = groupInfo.IsEnabledMessage;
                if (i == p0) {
                    groupInfo.IsEnabledMessage = p1;
                } else if (p1 <= i && i < p0) {
                    groupInfo.IsEnabledMessage = i + 1;
                }
            }
            return;
        }
        if (p1 > p0) {
            for (GroupInfo groupInfo2 : this.FlutterError.values()) {
                int i2 = groupInfo2.IsEnabledMessage;
                if (i2 == p0) {
                    groupInfo2.IsEnabledMessage = p1;
                } else if (p0 + 1 <= i2 && i2 < p1) {
                    groupInfo2.IsEnabledMessage = i2 - 1;
                }
            }
        }
    }

    public final boolean ColorUtilsCompanion(int p0, int p1) {
        int i;
        GroupInfo groupInfo = this.FlutterError.get(Integer.valueOf(p0));
        if (groupInfo == null) {
            return false;
        }
        int i2 = groupInfo.ColorUtils;
        int i3 = p1 - groupInfo.ColorUtilsCompanion;
        groupInfo.ColorUtilsCompanion = p1;
        if (i3 == 0) {
            return true;
        }
        for (GroupInfo groupInfo2 : this.FlutterError.values()) {
            if (groupInfo2.ColorUtils >= i2 && !Intrinsics.areEqual(groupInfo2, groupInfo) && (i = groupInfo2.ColorUtils + i3) >= 0) {
                groupInfo2.ColorUtils = i;
            }
        }
        return true;
    }

    public final int ColorUtilsCompanion(KeyInfo p0) {
        GroupInfo groupInfo = this.FlutterError.get(Integer.valueOf(p0.getColorUtils()));
        if (groupInfo != null) {
            return groupInfo.IsEnabledMessage;
        }
        return -1;
    }

    public final int IsEnabledMessageCompanion(KeyInfo p0) {
        GroupInfo groupInfo = this.FlutterError.get(Integer.valueOf(p0.getColorUtils()));
        if (groupInfo != null) {
            return groupInfo.ColorUtils;
        }
        return -1;
    }

    public final int IsEnabledMessage(KeyInfo p0) {
        GroupInfo groupInfo = this.FlutterError.get(Integer.valueOf(p0.getColorUtils()));
        if (groupInfo == null) {
            return p0.getIsEnabledMessage();
        }
        return groupInfo.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final List<KeyInfo> IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }
}
